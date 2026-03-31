/**
 * 第二章 类型转换示例
 * 编译：javac TypeConversion.java
 * 运行：java TypeConversion
 */
public class TypeConversion {
    public static void main(String[] args) {
        // 1. 自动类型转换（小范围 -> 大范围），不会丢精度
        int num = 100;
        long big = num;
        double dec = num;
        System.out.println("int -> long  : " + big);
        System.out.println("int -> double: " + dec);

        // 2. 强制类型转换（大范围 -> 小范围），可能丢精度或溢出
        double pi = 3.99;
        int cut = (int) pi;
        System.out.println("double 3.99 -> int: " + cut);   // 小数部分直接截掉，不是四舍五入

        int overflow = 300;
        byte small = (byte) overflow;
        System.out.println("int 300 -> byte: " + small);    // 溢出后变成 44

        // 3. 整数相除：结果还是整数，小数部分被丢弃
        int m = 7;
        int n = 2;
        System.out.println("7 / 2 = " + (m / n));           // 3
        System.out.println("7.0 / 2 = " + (7.0 / 2));       // 3.5

        // 4. 运算时类型会自动提升
        int x = 1;
        double y = 2.5;
        System.out.println("1 + 2.5 = " + (x + y));         // 结果自动变成 double

        // 5. 数字与字符串相加：变成字符串拼接
        System.out.println("1 + 2 = " + 1 + 2);              // 从左到右，"1 + 2 = 1" 再 + 2 → "1 + 2 = 12"
        System.out.println("1 + 2 = " + (1 + 2));            // 先算括号里的 → "1 + 2 = 3"
    }
}
