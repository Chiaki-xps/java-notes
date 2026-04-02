/**
 * 第二章 八种基本数据类型示例
 * 编译：javac Types.java
 * 运行：java Types
 */
public class Types {
    public static void main(String[] args) {
        // 整型：byte、short、int、long
        byte a = 100;
        short b = 30000;
        int c = 2000000000;
        long d = 9000000000000L;   // long 字面量要加 L（或 l）

        // 浮点型：float、double
        float e = 3.14F;            // float 字面量要加 F（或 f）
        double f = 3.141592653589793;

        // 字符型：char，用单引号，只能存一个字符
        char g = 'A';
        char h = '中';

        // 布尔型：boolean，只有 true / false 两个值
        boolean i = true;

        System.out.println("byte    : " + a);
        System.out.println("short   : " + b);
        System.out.println("int     : " + c);
        System.out.println("long    : " + d);
        System.out.println("float   : " + e);
        System.out.println("double  : " + f);
        System.out.println("char    : " + g + " / " + h);
        System.out.println("boolean : " + i);

        // 每种类型都有对应的包装类，能拿到它的取值范围
        System.out.println("int 最大值：" + Integer.MAX_VALUE);
        System.out.println("int 最小值：" + Integer.MIN_VALUE);
        System.out.println("byte 范围：" + Byte.MIN_VALUE + " ~ " + Byte.MAX_VALUE);

        // 查看常见的特殊字符（转义）
        System.out.println("换行符演示：第一行\n第二行");
        System.out.println("制表符演示：\t前面是Tab");
    }
}
