# Touhou Little Maid: More Config

Touhou Little Maid向けの追加設定を開発するNeoForge modです。

メイドを乗せた魔理沙の箒で飛行するとき、設定した周期ごとにコストを消費します。コストは騎乗中のプレイヤーの満腹度、メイドの好感度、またはプレイヤーの経験値レベルから選べます。支払えない場合は箒の移動を一時停止し、支払えるようになると飛行を再開します。

## 開発環境

- Minecraft 1.21.1
- NeoForge 21.1.235
- Java 21
- NeoGradle 7.1.38
- Touhou Little Maid 1.5.4（ローカル開発実行用）

サーバー設定 `tlm_more_config-server.toml` でコストの有効/無効、種類、消費量、間隔（tick）を変更できます。満腹度コストはプレイヤーの満腹度ポイント、好感度コストはメイドの好感度ポイント、経験値コストはプレイヤーのレベル数です。

初期値は有効、経験値レベル1レベル、400 tick（20秒）ごとの消費です。

## 実行

```sh
./gradlew runClient
```

成果物は `build/libs/` に生成されます。

```sh
./gradlew build
```

## 状態

飛行コストの処理はサーバー側で行い、設定はワールドごとのサーバー設定として管理します。

MDK由来のファイルに関するライセンスは [`TEMPLATE_LICENSE.txt`](TEMPLATE_LICENSE.txt) を参照してください。
