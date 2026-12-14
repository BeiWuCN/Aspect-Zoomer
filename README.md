![Aspect Zoomer](show.png)

# Aspect Zoomer

Thaumaturge 1.21.1 NeoForge 附属，复刻自 [Thaumcraft Aspect Annotations](https://github.com/Aedial/Thaumcraft-Aspect-Annotations)。在容器槽位和屏幕底部快捷栏中为物品叠加第一个要素的图标，不显示数量，也不受要素知识解锁状态影响。

覆盖安瓿、源质罐子/虚空罐子和魔力水晶碎片；读取方式为 Thaumaturge 的 `EssentiaCapabilities.CONTAINER` 物品能力，因此使用同一能力提供要素的附属物品也会显示。

## 配置

`config/aspect_zoomer-client.toml`

游戏内可在模组列表选中 Aspect Zoomer 后点「配置」直接修改；也可以直接编辑上面的
配置文件，保存后约 1 秒内自动生效，不需要重启游戏。

| 项 | 默认 | 说明 |
| --- | --- | --- |
| `enabled` | `true` | 是否启用模组的槽位要素图标叠加；`false` 时完全不显示 |
| `scale` | `0.5` | 图标相对 16x16 槽位的缩放，范围 `0.0625 ~ 1.0` |
| `alpha` | `1.0` | 图标透明度，范围 `0.0 ~ 1.0` |
| `position` | `TOP_RIGHT` | `TOP_LEFT` / `TOP_RIGHT` / `BOTTOM_LEFT` / `BOTTOM_RIGHT` / `CENTER` |

## 构建

```sh
./gradlew build
```

产物在 `build/libs/aspect_zoomer-0.1.1.jar`，运行需要 Thaumaturge 1.1.1+。
