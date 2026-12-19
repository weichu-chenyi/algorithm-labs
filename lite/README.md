# 可嵌入函数

编号只在本目录内有效。点击编号可查看 Java 源码。

[IO01](templates/java/IO01.java) 提供输入输出工具。

| 编号 | 算法 | 时间复杂度 | 使用条件 |
|---|---|---|---|
| [A01](templates/java/A01.java) | 一维前缀和 | 建O(n)，查O(1) | 累加和及区间差均在long内。 |
| [A02](templates/java/A02.java) | 二维前缀和 | 建O(nm)，查O(1) | 矩形数组；和与容斥中间值在long内；零行视为零列。 |
| [A03](templates/java/A03.java) | 一维差分 | 每改O(1)，还原O(n) | 零初始n元素；d分配n+1；l≤r且均在0..n-1；中间值在long内。 |
| [A04](templates/java/A04.java) | 二维差分 | 每改O(1)，还原O(nm) | 零初始n×m矩阵，d分配[n+1][m+1]；闭矩形端点合法；中间值在long内。 |
| [A05](templates/java/A05.java) | 二分查找 | O(log n) | a非降序；允许空数组、重复值；不改a。 |
| [A06](templates/java/A06.java) | 二分答案：最小化最大分段和 | O(n log(sum-max+1)) | a非空、元素非负、k≥1；sum在long内；不改a。 |
| [A07](templates/java/A07.java) | 有序数组双指针 | O(n) | a升序；两个不同位置；target为long；不改a。 |
| [A08](templates/java/A08.java) | 滑动窗口：和至少target的最短段 | O(n) | 所有元素非负、target>0，总和在long内；不改a。 |
| [S01](templates/java/S01.java) | 邻接表DFS与连通块 | O(n+m) | 0-based邻接表；dfs可用于有向可达性；components仅对无向图解释为连通块。 |
| [S02](templates/java/S02.java) | 图BFS与网格最短步数 | 图O(n+m)，网格O(nm) | 图节点0-based、所有边代价相同；网格矩形、0可走、其他值障碍，四邻接；源点有效。 |
| [S03](templates/java/S03.java) | 排列、组合与回溯去重 | 最坏排列O(n·n!)，组合O(n·2^n) | 小n、递归深度n须可控；值可负；k≥0；结果保存在内存。 |
| [S04](templates/java/S04.java) | 剪枝与恢复现场：目标和组合 | 最坏O(n·2^n) | 元素必须严格为正；target≥0；小n且递归深度可控。 |
| [G01](templates/java/G01.java) | 排序贪心：最多不重叠区间 | O(n log n) | 每段[start,end)且start<end；等权，只求段数；端点相接可兼容。 |
| [G02](templates/java/G02.java) | 区间合并 | O(n log n) | 闭区间[l,r]，l≤r；相同端点视为相交。 |
| [G03](templates/java/G03.java) | 最少区间覆盖 | O(n log n) | 输入为闭区间，目标[left,right]且left<right；连续覆盖，不是整数点跳跃覆盖。 |
| [D01](templates/java/D01.java) | 线性DP：不相邻元素最大和 | O(n) | 允许空集合和负值；全部中间和在long内。 |
| [D02](templates/java/D02.java) | 最大子段和：Kadane | O(n) | a非空；允许全负；中间和在long内。 |
| [D03](templates/java/D03.java) | 0/1背包 | O(nC) | 每件至多一次、重量>0、capacity≥0；允许不装满/不选，价值可负；中间值在long内。 |
| [D04](templates/java/D04.java) | 完全背包 | O(nC) | 每种无限件、重量严格>0、capacity≥0；允许不装满/不选；中间值在long内。 |
| [H01](templates/java/H01.java) | 并查集DSU | 每次均摊O(α(n)) | 0-based；只合并不拆分；对象内部状态可变。 |
| [H02](templates/java/H02.java) | 堆优化Dijkstra | O(n+m log(m+1)) | 有向弧{u,v,w}，权非负且<INF；真实有限最短路<INF=Long.MAX_VALUE/4；无向边需输入两条弧。 |
| [H03](templates/java/H03.java) | Kahn拓扑排序 | O(n+m) | 有向邻接表，0-based，允许平行边/非连通图。 |
| [K01](templates/java/K01.java) | KMP与pi前缀函数 | O(n+m+匹配数) | 按UTF-16 char比较；空模式匹配文本所有边界0..n；含重叠匹配。 |
| [M01](templates/java/M01.java) | 单调栈：下一个严格更大元素 | O(n)摊还 | int数组可空、可负；相等不算更大；不改输入。 |
| [M02](templates/java/M02.java) | 单调队列：窗口最大值 | O(n)摊还 | 1≤k≤n；int数组可负；不改输入。 |
| [N01](templates/java/N01.java) | GCD与LCM | O(log max(\|a\|,\|b\|)) | 不能传Long.MIN_VALUE；LCM须可表示为非负long，否则抛ArithmeticException。 |
| [N02](templates/java/N02.java) | 埃氏质数筛 | O(n log log n) | n≥0，n+1可分配；O(n)内存须符合限制。 |
| [N03](templates/java/N03.java) | 整数快速幂与模快速幂 | O(log exp) | 指数≥0；powerExact的必要中间乘积须在long内；modPower限定1≤mod≤3037000499，使归一化乘积安全。 |
| [N04](templates/java/N04.java) | 模加、模减、模乘与负数归一化 | O(1) | normalize/addMod/subtractMod支持任意正long模数；multiplyMod仅支持mod≤3037000499。 |
