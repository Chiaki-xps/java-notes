/**
 * 第二章 运算符示例
 * 编译：javac Operators.java
 * 运行：java Operators
 */
public class Operators {
    public static void main(String[] args) {
        int a = 10;
        int b = 3;

        // 算术运算符
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));         // 整数相除，结果 3
        System.out.println("a % b = " + (a % b));         // 取余数，结果 1

        // 自增 / 自减
        int i = 1;
        System.out.println("i++ 返回： " + (i++));        // 先使用，后加 1
        System.out.println("i 现在是：" + i);             // 2

        int j = 1;
        System.out.println("++j 返回： " + (++j));        // 先加 1，后使用
        System.out.println("j 现在是：" + j);             // 2

        // 关系运算符：结果一定是 boolean
        System.out.println("a > b : " + (a > b));
        System.out.println("a == b: " + (a == b));
        System.out.println("a != b: " + (a != b));

        // 逻辑运算符：&& 短路与，|| 短路或
        boolean ok = (a > 5) && (b > 5);
        System.out.println("a > 5 && b > 5 : " + ok);
        System.out.println("a > 5 || b > 5 : " + ((a > 5) || (b > 5)));

        // 三元运算符：条件 ? 表达式1 : 表达式2
        int max = a > b ? a : b;
        System.out.println("a 和 b 的最大值：" + max);

        // 复合赋值
        int c = 10;
        c += 5;   // 等价于 c = c + 5;
        System.out.println("c += 5 之后：" + c);
    }
}
