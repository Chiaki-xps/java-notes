import java.util.Arrays;

/**
 * 第四章 数组是引用类型：赋值共享、== 比较地址、null、final 数组
 * 编译：javac ArrayReference.java
 * 运行：java ArrayReference
 */
public class ArrayReference {
    public static void main(String[] args) {
        // 1. 基本类型：赋值是复制一份值，两个变量互不影响
        int x = 10;
        int y = x;
        y = 99;
        System.out.println("x = " + x + ", y = " + y);                // x = 10, y = 99

        // 2. 数组：赋值复制的是"地址"，两个变量指向同一个数组
        int[] a = {1, 2, 3};
        int[] b = a;
        b[0] = 100;                                                    // 通过 b 修改
        System.out.println("a = " + Arrays.toString(a));              // a 也变了：[100, 2, 3]
        System.out.println("b = " + Arrays.toString(b));
        System.out.println("a == b：" + (a == b));                     // true，指向同一个数组

        // 3. 内容相同的两个数组，== 也是 false，因为它们是两个不同的数组对象
        int[] c = {1, 2, 3};
        int[] d = {1, 2, 3};
        System.out.println("c == d：" + (c == d));                     // false，比较的是地址
        System.out.println("Arrays.equals(c, d)：" + Arrays.equals(c, d));   // true，比较的是内容

        // 4. "修改数组内容"和"让变量指向另一个数组"是两回事
        int[] e = {1, 2, 3};
        int[] f = e;
        f = new int[]{7, 8, 9};                                        // f 改为指向新数组，e 不受影响
        System.out.println("e = " + Arrays.toString(e));              // [1, 2, 3]
        System.out.println("f = " + Arrays.toString(f));              // [7, 8, 9]

        // 5. null：变量不指向任何数组
        int[] g = null;
        System.out.println("g == null：" + (g == null));              // true
        // System.out.println(g.length);   // 去掉注释会抛出 NullPointerException

        // 6. final 数组：地址不能变（不能重新指向），但数组里的元素可以改
        final int[] fixed = {1, 2, 3};
        fixed[0] = 100;                                                // 允许：改的是数组内容
        System.out.println("final 数组改元素：" + Arrays.toString(fixed));
        // fixed = new int[]{4, 5, 6};   // 去掉注释会编译报错：无法为最终变量fixed分配值
    }
}
