/**
 * 第二章 变量与基本数据类型示例
 */
public class Variables {
    public static void main(String[] args) {
        // 声明变量：类型 变量名 = 值;
        String studentName = "小明";
        int age = 18;
        double score = 95.5;
        char grade = 'A';
        boolean isPassed = true;

        System.out.println("姓名：" + studentName);
        System.out.println("年龄：" + age);
        System.out.println("成绩：" + score);
        System.out.println("等级：" + grade);
        System.out.println("是否通过：" + isPassed);

        // 变量可以重新赋值，但类型不能改变
        age = 19;
        System.out.println("过了一年，年龄：" + age);

        // 常量：用 final 修饰，赋值后不能再改
        final double PI = 3.14159;
        // PI = 3.14;            // 去掉注释会编译报错：无法为最终变量 PI 分配值
        System.out.println("PI = " + PI);

        // 同一类型可以一行声明多个变量
        int x = 1, y = 2, z = 3;
        System.out.println("x = " + x + ", y = " + y + ", z = " + z);
    }
}
