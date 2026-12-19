import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;

/** 实验一：使用带头结点的单链表实现一元稀疏多项式。 */
public final class SparsePolynomial {
    public static final class Polynomial {
        private static final class Node {
            BigDecimal coefficient;
            final int exponent;
            Node next;

            Node(BigDecimal coefficient, int exponent) {
                this.coefficient = coefficient;
                this.exponent = exponent;
            }
        }

        // 头结点不表示实际项；数据结点按指数严格降序排列。
        private final Node head = new Node(BigDecimal.ZERO, -1);

        /** 插入一项，自动排序、合并同类项并删除零系数项。 */
        public void addTerm(BigDecimal coefficient, int exponent) {
            if (coefficient == null || exponent < 0) {
                throw new IllegalArgumentException("系数不能为空，指数必须非负。");
            }
            coefficient = coefficient.stripTrailingZeros();
            if (coefficient.signum() == 0) {
                return;
            }
            Node previous = head;
            while (previous.next != null && previous.next.exponent > exponent) {
                previous = previous.next;
            }
            Node current = previous.next;
            if (current != null && current.exponent == exponent) {
                BigDecimal sum = current.coefficient.add(coefficient).stripTrailingZeros();
                if (sum.signum() == 0) {
                    previous.next = current.next;
                } else {
                    current.coefficient = sum;
                }
            } else {
                Node inserted = new Node(coefficient, exponent);
                inserted.next = current;
                previous.next = inserted;
            }
        }

        /** 销毁全部数据结点的可达引用，保留头结点以便再次建立。 */
        public void destroy() {
            head.next = null;
        }

        public Polynomial add(Polynomial other) {
            return merge(other, false);
        }

        public Polynomial subtract(Polynomial other) {
            return merge(other, true);
        }

        /** 双指针归并，结果使用独立结点，不修改两个操作数。 */
        private Polynomial merge(Polynomial other, boolean subtract) {
            if (other == null) {
                throw new IllegalArgumentException("操作数不能为空。");
            }
            Polynomial result = new Polynomial();
            Node left = head.next;
            Node right = other.head.next;
            Node tail = result.head;
            while (left != null || right != null) {
                BigDecimal coefficient;
                int exponent;
                if (right == null || (left != null && left.exponent > right.exponent)) {
                    coefficient = left.coefficient;
                    exponent = left.exponent;
                    left = left.next;
                } else if (left == null || right.exponent > left.exponent) {
                    coefficient = subtract ? right.coefficient.negate() : right.coefficient;
                    exponent = right.exponent;
                    right = right.next;
                } else {
                    coefficient = subtract ? left.coefficient.subtract(right.coefficient)
                                           : left.coefficient.add(right.coefficient);
                    exponent = left.exponent;
                    left = left.next;
                    right = right.next;
                }
                coefficient = coefficient.stripTrailingZeros();
                if (coefficient.signum() != 0) {
                    tail.next = new Node(coefficient, exponent);
                    tail = tail.next;
                }
            }
            return result;
        }

        /** 规范输出：零多项式为 0，省略非常数项的系数 1。 */
        @Override
        public String toString() {
            StringBuilder text = new StringBuilder();
            for (Node current = head.next; current != null; current = current.next) {
                boolean negative = current.coefficient.signum() < 0;
                if (text.length() == 0) {
                    if (negative) {
                        text.append('-');
                    }
                } else {
                    text.append(negative ? " - " : " + ");
                }
                BigDecimal absolute = current.coefficient.abs();
                if (current.exponent == 0 || absolute.compareTo(BigDecimal.ONE) != 0) {
                    text.append(absolute.toPlainString());
                }
                if (current.exponent > 0) {
                    text.append('x');
                    if (current.exponent > 1) {
                        text.append('^').append(current.exponent);
                    }
                }
            }
            return text.length() == 0 ? "0" : text.toString();
        }
    }

    private static final BufferedReader INPUT = new BufferedReader(
            new InputStreamReader(System.in, StandardCharsets.UTF_8));
    private static final PrintWriter OUTPUT = new PrintWriter(
            new java.io.OutputStreamWriter(System.out, StandardCharsets.UTF_8), true);

    /** 读入范围内的整数；非法输入会提示重新输入，EOF 用 null 表示。 */
    private static Integer readInteger(String prompt, int maximum) throws IOException {
        while (true) {
            OUTPUT.print(prompt);
            OUTPUT.flush();
            String line = INPUT.readLine();
            if (line == null) {
                return null;
            }
            try {
                int value = Integer.parseInt(line.trim());
                if (value >= 0 && value <= maximum) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
                // 统一在下方报告非法输入。
            }
            OUTPUT.println("输入无效，请输入 0 到 " + maximum + " 之间的整数。");
        }
    }

    /** 在临时链表中建立，全部读入成功后才替换原多项式。 */
    private static Polynomial readPolynomial(String name) throws IOException {
        Integer count = readInteger("请输入 " + name + " 的输入项数（0-10000）：", 10000);
        if (count == null) {
            return null;
        }
        Polynomial temporary = new Polynomial();
        OUTPUT.println("每行输入：系数 指数。例如：3.5 2；指数必须是非负整数。");
        for (int i = 0; i < count; ) {
            OUTPUT.print("第 " + (i + 1) + " 项：");
            OUTPUT.flush();
            String line = INPUT.readLine();
            if (line == null) {
                return null;
            }
            String[] fields = line.trim().split("\\s+");
            try {
                if (fields.length != 2) {
                    throw new IllegalArgumentException();
                }
                BigDecimal coefficient = new BigDecimal(fields[0]).stripTrailingZeros();
                int exponent = Integer.parseInt(fields[1]);
                // 限制终端输入的数值长度，避免极端科学计数法产生巨量输出。
                if (coefficient.precision() > 100 || coefficient.scale() < -100
                        || coefficient.scale() > 100 || exponent < 0) {
                    throw new IllegalArgumentException();
                }
                temporary.addTerm(coefficient, exponent);
                i++;
            } catch (IllegalArgumentException invalid) {
                OUTPUT.println("输入无效：需要合法十进制系数和 0-2147483647 的整数指数。");
                OUTPUT.println("系数最多 100 位有效数字，规范化后的 scale 须在 -100 到 100 之间。");
            }
        }
        return temporary;
    }

    public static void main(String[] args) {
        Polynomial a = new Polynomial();
        Polynomial b = new Polynomial();
        OUTPUT.println("一元稀疏多项式的运算（单链表 / Java）");
        boolean running = true;
        try {
            while (running) {
                OUTPUT.println("\n1.建立 A  2.建立 B  3.输出 A、B");
                OUTPUT.println("4.A+B     5.A-B     6.销毁 A  7.销毁 B  0.退出");
                Integer choice = readInteger("请选择：", 7);
                if (choice == null) {
                    break;
                }
                switch (choice) {
                    case 1:
                    case 2:
                        Polynomial value = readPolynomial(choice == 1 ? "A" : "B");
                        if (value == null) {
                            OUTPUT.println("输入结束，未完成的建立操作已取消。");
                            running = false;
                        } else if (choice == 1) {
                            a.destroy();
                            a = value;
                            OUTPUT.println("A = " + a);
                        } else {
                            b.destroy();
                            b = value;
                            OUTPUT.println("B = " + b);
                        }
                        break;
                    case 3:
                        OUTPUT.println("A = " + a);
                        OUTPUT.println("B = " + b);
                        break;
                    case 4:
                        OUTPUT.println("A + B = " + a.add(b));
                        break;
                    case 5:
                        OUTPUT.println("A - B = " + a.subtract(b));
                        break;
                    case 6:
                        a.destroy();
                        OUTPUT.println("A 已销毁，A = 0。");
                        break;
                    case 7:
                        b.destroy();
                        OUTPUT.println("B 已销毁，B = 0。");
                        break;
                    case 0:
                        running = false;
                        break;
                    default:
                        throw new IllegalStateException("非法菜单状态。");
                }
            }
        } catch (IOException error) {
            OUTPUT.println("读取输入失败：" + error.getMessage());
        } finally {
            a.destroy();
            b.destroy();
            OUTPUT.println("程序已退出。");
        }
    }
}
