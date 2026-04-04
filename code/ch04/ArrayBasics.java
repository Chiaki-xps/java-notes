import java.util.Arrays;

/**
 * 第四章 数组基础示例：创建、访问、默认值、遍历、打印
 * 编译：javac ArrayBasics.java
 * 运行：java ArrayBasics
 */
public class ArrayBasics {
    public static void main(String[] args) {
        // 1. 动态初始化：只指定长度，元素自动取默认值
        int[] scores = new int[5];
        System.out.println("刚创建的数组：" + Arrays.toString(scores));   // [0, 0, 0, 0, 0]

        // 2. 通过下标赋值与读取，下标从 0 开始，最大下标是 length - 1
        scores[0] = 90;
        scores[1] = 85;
        scores[2] = 72;
        scores[3] = 100;
        scores[4] = 66;
        System.out.println("第一个元素：" + scores[0]);
        System.out.println("最后一个元素：" + scores[scores.length - 1]);
        System.out.println("数组长度：" + scores.length);               // length 是属性，后面不带括号

        // 3. 静态初始化：直接列出所有元素，长度由元素个数决定
        String[] names = {"小明", "小红", "小刚"};                       // 简写
        double[] prices = new double[]{9.9, 19.9, 29.9};               // 完整写法
        System.out.println("names 长度：" + names.length);
        System.out.println("prices 长度：" + prices.length);

        // 4. 不同类型的默认值
        boolean[] flags = new boolean[2];
        double[] decimals = new double[2];
        char[] chars = new char[2];
        String[] words = new String[2];
        System.out.println("boolean 默认值：" + Arrays.toString(flags));     // [false, false]
        System.out.println("double 默认值：" + Arrays.toString(decimals));   // [0.0, 0.0]
        System.out.println("String 默认值：" + Arrays.toString(words));      // [null, null]
        System.out.println("char 默认值的编码：" + (int) chars[0]);           // 0，即 '\u0000'

        // 5. 遍历方式一：普通 for，需要用到下标时使用
        for (int i = 0; i < scores.length; i++) {
            System.out.println("scores[" + i + "] = " + scores[i]);
        }

        // 6. 遍历方式二：增强 for（for-each），只读取元素、不关心下标时更简洁
        int total = 0;
        for (int s : scores) {
            total += s;
        }
        System.out.println("总分：" + total);

        // 7. 直接打印数组得到的是"类型@哈希码"，不是内容；要看内容用 Arrays.toString
        System.out.println("直接打印：" + scores);                         // 类似 [I@2a139a55，具体数字每次运行可能不同
        System.out.println("Arrays.toString：" + Arrays.toString(scores));

        // 8. char 数组是特例：println 直接传入 char[] 会输出字符内容，用 + 拼接字符串时仍是"类型@哈希码"
        char[] letters = {'J', 'a', 'v', 'a'};
        System.out.println(letters);                                      // Java
        System.out.println("拼接：" + letters);                            // 类似 拼接：[C@15db9742
    }
}
