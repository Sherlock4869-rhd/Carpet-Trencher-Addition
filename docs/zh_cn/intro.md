# 功能介绍

---

## 规则

**提示：可以使用 `Ctrl+F` 快速查找自己想要的规则**

### 水墙防紫水晶(`waterWallAmethystProtection`)

&emsp;阻止紫水晶芽长入满格的水中

&emsp;- 类型: `boolean`

&emsp;- 默认值: `false`

&emsp;- 分类: `CTA`, `FEATURE`

---

### 水墙防蓝冰(`waterWallBlueIceProtection`)

&emsp;阻止水碰到蓝冰生成脆冰

&emsp;- 类型: `boolean`

&emsp;- 默认值: `false`

&emsp;- 分类: `CTA`, `FEATURE`

---

### 水墙防岩浆 (`waterWallLavaProtection`)

&emsp;防止岩浆在上方一格或两格内有含水楼梯且下表面为完整面时生成圆石或黑曜石

&emsp;- 类型: `boolean`

&emsp;- 默认值: `false`

&emsp;- 分类: `CTA`, `FEATURE`

---

### 保护铁砧墙 (`anvilWallProtection`)

&emsp;防止铁砧墙下落

&emsp;- 类型: `boolean`

&emsp;- 默认值: `false`

&emsp;- 分类: `CTA`, `FEATURE`

---

### 爆炸射线初始强度 (`explosionRayInit`)

&emsp;固定设置爆炸射线初始强度倍率。取值范围 0 到 50（原版为 0.7 到 1.3 之间的随机值），设为其他值则使用原版随机行为

&emsp;- 类型: `double`

&emsp;- 默认值: `-1.0`

&emsp;- 分类: `CTA`, `FEATURE`, `TNT`

---

### 优化爆炸推进实体 (`optimizeTntPushEntity`)

&emsp;优化爆炸对大量重叠TNT以及风弹的计算

&emsp;- 类型: `boolean`

&emsp;- 默认值: `false`

&emsp;- 分类: `CTA`, `TNT`, `OPTIMIZATION`

---

### 优化爆炸生成掉落物 (`optimizeExplosionItems`)

&emsp;优化爆炸时生成大量掉落物时的合并计算

&emsp;- 类型: `boolean`

&emsp;- 默认值: `false`

&emsp;- 分类: `CTA`, `TNT`, `OPTIMIZATION`

---

### 防止极端初始动量TNT生成 (`preventExtremeTntMomentum`)

&emsp;防止TNT生成时初始动量为能够使其卡入方块碰撞箱的值

&emsp;- 类型: `boolean`

&emsp;- 默认值: `false`

&emsp;- 分类: `CTA`, `FEATURE`, `TNT`

---

### 设置TNT初速度x分量 (`tntInitialXVelocity`)

&emsp;设置TNT的x方向初速度，取值在-0.02到0.02之间，设为-1即为原版默认情况

&emsp;- 类型: `double`

&emsp;- 默认值: `-1.0`

&emsp;- 分类: `CTA`, `FEATURE`, `TNT`

---

## 信息显示

使用 `/cta track <实体>` 来追踪实体，实体的位置速度等信息将显示在屏幕左侧，采用原版指令的实体选择器，如追踪所有实体中的TNT的指令为 `/cta track @e[type=minecraft:tnt]`。

使用`/cta track list`查看追踪实体列表；

使用`/cta track clear`清空追踪列表；

使用`/cta track remove <实体序号>`来移除指定某个实体（序号为实体在列表中的序数，会在HUD中显示）。