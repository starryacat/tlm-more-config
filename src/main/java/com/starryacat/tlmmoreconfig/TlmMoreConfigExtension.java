package com.starryacat.tlmmoreconfig;

import com.github.tartaricacid.touhoulittlemaid.api.ILittleMaid;
import com.github.tartaricacid.touhoulittlemaid.api.LittleMaidExtension;
import com.github.tartaricacid.touhoulittlemaid.entity.item.control.BroomControlManager;

@LittleMaidExtension
public final class TlmMoreConfigExtension implements ILittleMaid {
    @Override
    public void registerBroomControl(BroomControlManager manager) {
        manager.register(CostedBroomControl::new);
    }
}
