# 独立模板

编号只在本目录内有效。点击编号可查看 Java 源码。

| 编号 | 算法 | 时间复杂度 | 使用条件 |
|---|---|---|---|
| [J01](templates/java/J01.java) | Main 与 FastScanner | O(输入字节数) | 输入为 ASCII 空白分隔的合法整数；空输入正常结束；数字范围在 long 内。 |
| [J02](templates/java/J02.java) | BufferedReader 与分块输出 | O(字符数) | 按 token 读取；空行忽略；UTF-8 文本。 |
| [J03](templates/java/J03.java) | 集合、排序、比较器与记录类 | 排序 O(n log n)，堆操作 O(log n)，树操作 O(log n)，哈希期望 O(1) | 原生 int[] 升序；对象比较使用 compare；记录类字段不可变。 |
| [J04](templates/java/J04.java) | 数值类型、位运算与溢出 | 基本运算 O(1)，BigInteger 依位数而定 | int 为 32 位，long 为 64 位；移位距离会按 31/63 掩码。 |
| [A01](templates/java/A01.java) | 排序与去重 | O(n log n) | 允许修改输入数组；输出新的有序唯一数组。 |
| [A02](templates/java/A02.java) | 一维前缀和 | 预处理 O(n)，查询 O(1) | 静态数组；所有前缀与区间和都在 long 范围内；查询 [l,r)。 |
| [A03](templates/java/A03.java) | 一维差分 | 每次 O(1)，还原 O(n) | 在零数组上批量给 [l,r) 加 v；0≤l≤r≤n；累计量在 long 内。 |
| [A04](templates/java/A04.java) | 二维前缀和 | 预处理 O(nm)，查询 O(1) | 矩形 long[][]；可以零行；查询 [x1,x2)×[y1,y2)。 |
| [A05](templates/java/A05.java) | 二维差分 | 更新 O(1)，还原 O(nm) | 零矩阵；半开矩形；d 分配为 [n+1][m+1]。 |
| [A06](templates/java/A06.java) | 双指针求有序两数和 | O(n) | 升序 int[]；要求两个不同位置；目标为 long。 |
| [A07](templates/java/A07.java) | 滑动窗口：和至少为目标的最短长度 | O(n) | 所有元素非负，target>0，元素总和在 long 内；无解返回 0。 |
| [A08](templates/java/A08.java) | lowerBound 与 upperBound | O(log n) | 升序数组，可以空数组、重复值；返回位置范围 [0,n]。 |
| [A09](templates/java/A09.java) | 二分答案：连续分段最小化最大和 | O(n log(sum-max+1)) | 非空非负 int[]，k≥1，允许至多 k 个非空连续段，总和在 long 内。 |
| [A10](templates/java/A10.java) | 区间合并 | O(n log n) | 区间为闭区间 [l,r]，l≤r；相接端点视为相交；函数对外层数组排序。 |
| [A11](templates/java/A11.java) | 离散化 | O(n log n) | 只保留大小关系；输入允许重复与负数；返回每个原值的 0-based 秩。 |
| [A12](templates/java/A12.java) | 位掩码与子集枚举 | O(2^k)，k=mask 中 1 的数目；所有集合的所有子集 O(3^n) | int 非负掩码（0～30 位）；指数算法仅适合小位数；含空子集。 |
| [S01](templates/java/S01.java) | DFS 与迭代 DFS | O(n+m) | 顶点 0..n-1；邻接数组；从单源出发；DFS 不保证最短路。 |
| [S02](templates/java/S02.java) | 网格 BFS、多源 BFS 与 Flood Fill | O(行数×列数) | 矩形 int[][]，0 可走、1 障碍，四邻接；源点是可走格；可以零行。 |
| [S03](templates/java/S03.java) | 排列、组合、子集与回溯去重 | 排列 O(n·n!)，子集/组合最坏 O(n·2^n) | 小规模 int[]；排序副本；相同数值视为不可区分；组合长度 k≥0。 |
| [S04](templates/java/S04.java) | 记忆化搜索：最长递增网格路径 | O(nm) | 严格递增四邻接转移；矩形 int[][]；递归深度可能为 nm，只用于深度可控输入。 |
| [S05](templates/java/S05.java) | 双向 BFS | 最坏 O(n+m)，均匀搜索树常由 b^d 降至约 b^(d/2) | 无权无向图；给出两端；不适用于按原边从两端搜索的有向图。 |
| [R01](templates/java/R01.java) | 区间调度 | O(n log n) | 半开区间 [start,end)，start<end；不重叠允许前段 end=后段 start。 |
| [R02](templates/java/R02.java) | 区间覆盖 | O(n log n) | 闭区间；目标 [left,right] 且 left≤right；left=right 约定无需区间；无解返回 -1。 |
| [R03](templates/java/R03.java) | 排序贪心：最小总等待时间 | O(n log n) | 单机器、全部任务从时刻 0 可用、处理时长非负；返回每个任务开始前等待时间之和。 |
| [R04](templates/java/R04.java) | 反悔贪心：截止期内最多任务 | O(n log n) | 任务 [duration,deadline]，duration>0，deadline≥0；全部从时刻 0 可用。 |
| [R05](templates/java/R05.java) | Huffman 最优合并 | O(n log n) | 非负权；每次合并两堆代价为和；所有中间值及总代价在 long 内。 |
| [R06](templates/java/R06.java) | 单调队列：窗口最大值 | O(n) | 1≤k≤n；队列保存下标；返回所有长度 k 的窗口最大值。 |
| [R07](templates/java/R07.java) | 单调栈：下一个严格更大元素 | O(n) | 返回每个元素右侧第一个严格更大元素的下标，无则 -1。 |
| [D01](templates/java/D01.java) | 线性 DP：不相邻元素最大和 | O(n) | 可以不选任何元素；负值允许；总和在 long 内。 |
| [D02](templates/java/D02.java) | 最大子段和：Kadane | O(n) | 要求非空子数组，输入非空；元素及中间和在 long 内。 |
| [D03](templates/java/D03.java) | 0/1 背包 | O(nC) | 每件至多一次，重量为正 int，价值 long；容量≥0；允许不装满、允许不选。 |
| [D04](templates/java/D04.java) | 完全背包 | O(nC) | 每种无限件，重量严格为正；容量≥0；允许不装满；价值及结果在 long 内。 |
| [D05](templates/java/D05.java) | 多重背包：二进制拆分 | O(C·Σlog(min(count,C/w)+1)) | 重量>0，每种件数≥0，容量≥0；允许不装满；价值乘件数及答案在 long 内。 |
| [D06](templates/java/D06.java) | LIS：二次 DP 与二分优化 | 二次 O(n²)，快速 O(n log n) | 严格递增子序列；相等值不能延长；空数组答案 0。 |
| [D07](templates/java/D07.java) | 最长公共子序列 LCS | O(nm) | 两个字符串按 UTF-16 char 比较；不是公共子串。 |
| [D08](templates/java/D08.java) | 编辑距离 | O(nm) | 插入、删除、替换代价均为 1；字符按 UTF-16 char。 |
| [D09](templates/java/D09.java) | 网格 DP：障碍路径计数 | O(nm) | 0 可走、1 障碍；只能向右或向下；正模数≤Long.MAX_VALUE/2。 |
| [D10](templates/java/D10.java) | 区间 DP：相邻石子最小合并代价 | O(n³) | 非负 long[]；每次只能合并相邻两堆，代价为合并总量；和及总代价小于 INF=Long.MAX_VALUE/4。 |
| [D11](templates/java/D11.java) | 树形 DP：最大权独立集 | O(n) | 无向连通树，0-based；允许空集合；权值可负；n=0 返回0。 |
| [D12](templates/java/D12.java) | 状态压缩 DP：小规模旅行商回路 | O(2^n·n²) | 1≤n≤18，完整有向非负距离矩阵；所有路径和小于 INF；从0出发访问每点一次回0。 |
| [D13](templates/java/D13.java) | DAG DP：路径计数 | O(n+m) | 有向无环图，可有平行边（视为不同路径）；source 指定；1≤mod≤Long.MAX_VALUE/2。 |
| [D14](templates/java/D14.java) | 最长回文子序列 | O(n²) | 按 UTF-16 char 比较；可跳过字符；空串为0。 |
| [D15](templates/java/D15.java) | 数位 DP：不含数字4的整数计数 | O(位数×10) | 0≤n≤Long.MAX_VALUE；统计 [0,n]，含0；n<0 返回0便于区间相减。 |
| [G01](templates/java/G01.java) | 原生数组邻接表 | 建图 O(n+m)，遍历 O(n+m) | 顶点 0..n-1；预先给出有向弧容量；无向边应计两条弧。 |
| [G02](templates/java/G02.java) | BFS 与多源无权最短路 | O(n+m) | 有向或无向无权图；顶点 0-based；sources 可空可重复；不可达返回 -1。 |
| [G03](templates/java/G03.java) | 0-1 BFS | O(n+m) | 有向弧 [u,v,w]，w 只能0或1；节点0-based；不可达 Integer.MAX_VALUE。 |
| [G04](templates/java/G04.java) | 堆优化 Dijkstra | O(n+m log(m+1))，简单图常写 O((n+m) log n) | 有向弧 [u,v,w]；权重非负且所有有限最短路 < INF=Long.MAX_VALUE/4；节点0-based。 |
| [G05](templates/java/G05.java) | Floyd-Warshall | O(n³) | 有向弧，可负权；本模板输出距离要求不存在负环；INF=Long.MAX_VALUE/4；n·max\|w\|<INF/2；每轮饱和相加防检测时越界。 |
| [G06](templates/java/G06.java) | Bellman-Ford 与源点可达负环 | O(nm+n²)，含每轮 clone；提前停止可更快 | 有向弧允许负权；n≥1；n·max\|w\|<INF/2；INF=Long.MAX_VALUE/4。 |
| [G07](templates/java/G07.java) | 并查集 | 均摊 O(α(n)) 每次操作 | 仅支持合并与连通性，不支持删边、拆分；0-based。 |
| [G08](templates/java/G08.java) | Kruskal 最小生成树/森林 | O(m log m+n) | 无向边每条仅输入一次；可负权、平行边、自环；n≥0；总权在 long 内。 |
| [G09](templates/java/G09.java) | Prim：稠密图最小生成树 | O(n²) | 对称权矩阵表示无向图；无边为 INF=Long.MAX_VALUE/4；负权允许；总权在 long 内。 |
| [G10](templates/java/G10.java) | Kahn 拓扑排序 | O(n+m) | 有向图，允许平行边；若有环返回长度小于 n 的部分顺序。 |
| [G11](templates/java/G11.java) | 二分图判定 | O(n+m) | 无向图；支持非连通图；自环必定失败。 |
| [G12](templates/java/G12.java) | DAG 单源最长路径 | O(n+m) | 有向无环图，允许负权；n≥1；任意路径权和绝对值 < INF=Long.MAX_VALUE/4。 |
| [G13](templates/java/G13.java) | 无权树的直径 | O(n) | 无向连通无环图，所有边长度1；n=0 返回0；长度按边数。 |
| [G14](templates/java/G14.java) | 二分图最大匹配：增广路 | O(L·m+L·R) | 左部0..L-1，右部0..R-1，g 仅列左到右邻点；递归深度≤L，限深度可控输入。 |
| [G15](templates/java/G15.java) | Tarjan 强连通分量：迭代版 | O(n+m) | 有向图；顶点0-based；允许自环、平行边、非连通。 |
| [G16](templates/java/G16.java) | LCA 倍增 | 预处理 O(n log n)，查询 O(log n) | 无向连通树、给定根；非空；up[k][v] 为向上2^k步祖先，根的祖先为根。 |
| [G17](templates/java/G17.java) | 有向欧拉路径：Hierholzer | O(n+m) | 有向多重图；n≥1；每条边恰好走一次；空边集返回 [0]；无解返回空数组。 |
| [T01](templates/java/T01.java) | KMP 前缀函数 pi | O(n) | 按 UTF-16 char 比较；pi[i] 是 s[0..i] 的最长真前后缀长度；空串返回空数组。 |
| [T02](templates/java/T02.java) | KMP 全部匹配位置 | O(n+m+匹配数) | 返回所有匹配起点，0-based，含重叠；空模式约定匹配 0..text.length 的所有边界。 |
| [T03](templates/java/T03.java) | Z 函数 | O(n) | z[i] 为从 i 起后缀与整串的最长公共前缀长度；统一 z[0]=0。 |
| [T04](templates/java/T04.java) | Trie：小写字母前缀树 | 单次 O(串长) | 字符只含 a..z；容量≥1+插入字符串总长度；根为0，0 子指针表示不存在；允许空串与重复词。 |
| [T05](templates/java/T05.java) | 双模字符串哈希 | 构建 O(n)，查询 O(1) | UTF-16 char；子串 [l,r)；固定两个模数和基数；哈希相等仍可能碰撞。 |
| [T06](templates/java/T06.java) | 中心扩展最长回文子串 | O(n²) | 连续子串；UTF-16 char；空串返回空串；同长保留先发现者。 |
| [T07](templates/java/T07.java) | Manacher：奇偶半径 | O(n) | 连续子串；UTF-16 char；空串返回空串；不使用分隔符。 |
| [M01](templates/java/M01.java) | GCD 与 LCM | O(log max(\|a\|,\|b\|)) | long 输入不能是 Long.MIN_VALUE；gcd 非负；lcm 超过 long 时抛 ArithmeticException；lcm(0,x)=0。 |
| [M02](templates/java/M02.java) | 快速幂、模运算与不溢出的模乘 | pow O(log exp·log mod)，mul O(log mod) | 1≤mod≤Long.MAX_VALUE；指数≥0；模乘允许任意 long 因子；0^0 按1处理再模。 |
| [M03](templates/java/M03.java) | 埃氏筛与线性筛 | 埃氏 O(n log log n)，线性 O(n) | 0≤n≤50000000（还需按内存限制估算）；筛 [2,n]；n+1 必须可分配。 |
| [M04](templates/java/M04.java) | 试除质因数分解 | O(sqrt(n)) 最坏 | 1≤n，建议 n≤10^12；n=1 返回空映射；返回有序质因子→指数。 |
| [M05](templates/java/M05.java) | 约数枚举 | O(sqrt(n)+d log d) | n≥1，建议 n≤10^12；升序输出正约数。 |
| [M06](templates/java/M06.java) | 组合数：Pascal 三角形 | O(n²) | n≥0；正模数≤Long.MAX_VALUE/2，模数可合数；返回0..n整张表。 |
| [M07](templates/java/M07.java) | 扩展欧几里得：精确系数 | O(log min(\|a\|,\|b\|)) 轮大整数运算（零输入单独终止） | a、b 为任意 BigInteger；返回 g≥0 及 a*x+b*y=g；(0,0)返回(0,1,0)。 |
| [M08](templates/java/M08.java) | 模逆元 | 扩欧 O(log mod) 轮大整数运算 | mod>1；逆元存在当且仅当 gcd(a,mod)=1；否则抛 ArithmeticException；支持合数模数。 |
| [M09](templates/java/M09.java) | 广义中国剩余定理 | 每约束一次 gcd/逆元，复杂度依大整数位数增长 | 余数任意、所有模数为正 BigInteger；不要求两两互质；无解返回 null；空约束返回 x=0 mod1。 |
| [M10](templates/java/M10.java) | 矩阵快速幂 | O(d³ log exp) | 方阵、指数≥0；1≤mod≤1000000007，以保证 a*b+已有余数不溢出 long；输入先归一化。 |
| [M11](templates/java/M11.java) | 进制转换 | 依位数和 JDK 转换算法而定；非 O(1) | 进制2..36；合法带符号整数文本；使用 BigInteger 避免溢出；输出字母为小写。 |
| [M12](templates/java/M12.java) | 常用求和公式：精确整数 | 固定次数大整数运算，成本依 n 的位数 | n≥0；结果使用 BigInteger；k=0..n 中的公式范围需明确。 |
| [M13](templates/java/M13.java) | BigInteger 实战 | 加减约 O(位数)，乘除依位数及 JDK 算法 | 任意精确整数；除数非0；mod 要求模数为正；pow 的指数为非负 int。 |
| [Q01](templates/java/Q01.java) | 树状数组：点加区间和 | 每次 O(log n)，构建示例 O(n log n) | 外部下标1..n；prefix(r)=1..r之和，允许r=0；range(l,r)使用闭区间；累计和在 long 内。 |
| [Q02](templates/java/Q02.java) | 双树状数组：区间加与区间和 | 每次 O(log n) | 1-based 闭区间 [l,r]；零初始数组；n≥0；包括delta×index在内的中间值均在long内。 |
| [Q03](templates/java/Q03.java) | 普通线段树：点赋值区间和 | 构建 O(n)，操作 O(log n) | 0-based；区间 [l,r)；空数组允许，空区间和为0；所有和在 long 内。 |
| [Q04](templates/java/Q04.java) | Lazy Segment Tree：区间加区间和 | 构建 O(n)，每操作 O(log n) | 0-based，[l,r)；零或给定初值；空区间允许；区间和、delta×长度及标记累计均在long内。 |
| [Q05](templates/java/Q05.java) | Sparse Table：静态区间最小值 | 预处理 O(n log n)，查询 O(1) | 静态 int[]；非空查询 [l,r)；min/max/gcd 等幂等操作可用重叠两块。 |
| [Q06](templates/java/Q06.java) | 带权并查集：差分约束等式 | 均摊 O(α(n)) | 关系是 value[b]-value[a]=delta；只支持等式；所有差值、中间加减在 long 内；0-based。 |
| [Q07](templates/java/Q07.java) | 扫描线基础：一维覆盖长度 | O(n log n) | 连续坐标半开区间 [l,r)，l≤r；坐标差与总长度在 long 内；空区间忽略。 |
