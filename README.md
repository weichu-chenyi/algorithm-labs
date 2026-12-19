# Java 算法实验与竞赛模板

通过递归和显式栈的对照实验观察调用过程，用哈夫曼树、稀疏多项式练习数据结构，或按使用条件查找竞赛模板。全部代码仅依赖 JDK 标准库。

| 入口 | 内容 | 使用方式 |
|---|---|---|
| [数据结构与排序](examples/) | 一元稀疏多项式、哈夫曼树、斐波那契数列、快速排序、进制转换 | 直接运行示例或输入一组数据 |
| [递归与显式栈](stack/) | 阶乘、中序遍历、树高、全排列、归并排序、快速排序 | 比较递归和迭代实现的结果 |
| [完整模板索引](full/README.md) | 87 个独立 Java 模板，包含可运行示例 | 点击编号查看源文件，按题面修改输入输出 |
| [精简模板索引](lite/README.md) | 29 个算法及一个输入输出工具 | 提取所需函数到自己的主类 |

两套模板各自编号，可能使用不同的区间约定。请查看对应索引和函数签名，分别编译，避免重名。

## 从哈夫曼树开始

使用 JDK 17 或更高版本，以下 PowerShell 命令从仓库根目录运行。

```powershell
New-Item -ItemType Directory -Force build/examples | Out-Null
$files = (Get-ChildItem -Path examples -Filter *.java -Recurse).FullName
javac --release 17 -encoding UTF-8 -d build/examples $files
'4 1 2 3 4' | java -cp build/examples HuffmanTree
```

首个整数为叶子数，随后是各叶子的非负整数权值。上例首行输出带权路径长度 `19`，接下来按输入顺序逐行输出编码。

## 试验与验证

```powershell
Get-Content examples/polynomial-input.txt | java -cp build/examples SparsePolynomial
java -cp build/examples SparsePolynomialTest
java -cp build/examples FibonacciDemo 6
java -cp build/examples QuickSortDemo
'13' | java -cp build/examples tools.Main
```

- 多项式程序用单链表保存非零项，利用 `BigDecimal` 处理系数。重复指数会合并。样例中 A 与 B 相加得到 `4x^3`，测试程序包含 1,000 组随机差分测试。
- 斐波那契演示同时执行朴素递归和记忆化递归，宜选较小的非负整数。进制转换示例只接受非负整数，上例输出 `1101`。
- [显式栈示例](stack/) 可单独编译。部分示例专门构造深度很大的递归并捕获 `StackOverflowError`，同时演示显式栈的处理结果。快速排序示例还包含最坏情况测试，运行时间会较长。

```powershell
New-Item -ItemType Directory -Force build/stack | Out-Null
javac --release 17 -encoding UTF-8 -d build/stack stack/InorderTraversal.java
java -cp build/stack InorderTraversal
```

## 编译模板并运行测试

```powershell
foreach ($group in 'full','lite') {
    New-Item -ItemType Directory -Force "build/$group" | Out-Null
    $files = (Get-ChildItem -Path $group -Filter *.java -Recurse).FullName
    javac --release 17 -encoding UTF-8 -d "build/$group" $files
    if ($LASTEXITCODE -ne 0) { throw "编译失败 $group" }
}
java -cp build/full G04
java -ea -cp build/full BoundaryTests
java -ea -cp build/full RandomTests
java -ea -cp build/full StressTests
java -ea -cp build/lite FunctionalTests
java -ea -cp build/lite RandomTests
java -ea -cp build/lite StressTests
java -ea -cp build/lite ApiEnhancementTests
```

`G04` 是 Dijkstra 最短路示例，预期输出 `[0, 3, 1]`。测试程序按编号打印统计，断言失败会抛出异常。应用到其他题目时，仍需检查权值范围、整数溢出、下标起点和递归深度。
