package com.starryacat.tlmmoreconfig;

import com.github.tartaricacid.touhoulittlemaid.api.entity.IBroomControl;
import com.github.tartaricacid.touhoulittlemaid.entity.favorability.FavorabilityManager;
import com.github.tartaricacid.touhoulittlemaid.entity.item.EntityBroom;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public final class CostedBroomControl implements IBroomControl {
    private final EntityBroom broom;
    private final FlightCostTimer timer = new FlightCostTimer();
    private long lastProcessedGameTime = Long.MIN_VALUE;
    private boolean blocked;

    public CostedBroomControl(EntityBroom broom) {
        this.broom = broom;
    }

    @Override
    public int getPriority() {
        return 1;
    }

    @Override
    public boolean inControl(Player player, EntityMaid maid) {
        if (broom.level().isClientSide) {
            return false;
        }

        if (!FlightCostConfig.ENABLED.get() || broom.onGround()) {
            timer.reset();
            blocked = false;
            lastProcessedGameTime = Long.MIN_VALUE;
            return false;
        }

        long gameTime = broom.level().getGameTime();
        if (gameTime != lastProcessedGameTime) {
            lastProcessedGameTime = gameTime;
            if (timer.advance(FlightCostConfig.INTERVAL_TICKS.get())) {
                boolean wasBlocked = blocked;
                blocked = !charge(player, maid);
                if (blocked && !wasBlocked) {
                    player.displayClientMessage(Component.translatable("message.tlm_more_config.flight_cost.insufficient"), true);
                } else if (!blocked && wasBlocked) {
                    player.displayClientMessage(Component.translatable("message.tlm_more_config.flight_cost.resumed"), true);
                }
            }
        }

        return blocked;
    }

    @Override
    public void travel(Player player, EntityMaid maid) {
        broom.setDeltaMovement(Vec3.ZERO);
    }

    @Override
    public void tickRot(Player player, EntityMaid maid) {
        broom.setRot(player.getYRot(), player.getXRot());
    }

    private boolean charge(Player player, EntityMaid maid) {
        FlightCostMode mode = FlightCostConfig.MODE.get();
        int amount = FlightCostConfig.AMOUNT.get();
        int hunger = player.getFoodData().getFoodLevel();
        int favorability = maid.getFavorability();
        int experienceLevels = player.experienceLevel;

        if (!FlightCostPolicy.canPay(mode, amount, hunger, favorability, experienceLevels)) {
            return false;
        }

        switch (mode) {
            case HUNGER -> {
                var foodData = player.getFoodData();
                int newFoodLevel = foodData.getFoodLevel() - amount;
                foodData.setFoodLevel(newFoodLevel);
                foodData.setSaturation(Math.min(foodData.getSaturationLevel(), newFoodLevel));
            }
            case FAVORABILITY -> {
                FavorabilityManager manager = maid.getFavorabilityManager();
                manager.reduceWithoutLevel(amount);
            }
            case EXPERIENCE_LEVEL -> player.giveExperienceLevels(-amount);
        }
        return true;
    }
}
