import java.util.Arrays;

/**
 * 第四章 复制数组与 Arrays 工具类
 * 编译：javac ArraysDemo.java
 * 运行：java ArraysDemo
 */
public class ArraysDemo {
    public static void main(String[] args) {
        int[] src = {10, 20, 30, 40, 50};

        // 1. Arrays.copyOf：复制并指定新长度。新长度更大时，多出的位置补默认值；更小时截断
        int[] copy1 = Arrays.copyOf(src, src.length);
        int[] bigger = Arrays.copyOf(src, 8);
        int[] smaller = Arrays.copyOf(src, 3);
        System.out.println("copyOf 同长度：" + Arrays.toString(copy1));
        System.out.println("copyOf 变长：" + Arrays.toString(bigger));
        System.out.println("copyOf 截断：" + Arrays.toString(smaller));

        // 2. Arrays.copyOfRange：复制指定范围，包含起点、不包含终点
        int[] part = Arrays.copyOfRange(src, 1, 4);
        System.out.println("copyOfRange(1, 4)：" + Arrays.toString(part));   // [20, 30, 40]

        // 3. System.arraycopy：把 src 的一段复制到目标数组的指定位置
        int[] dest = new int[7];
        System.arraycopy(src, 0, dest, 2, 5);        // 从 src[0] 开始，复制 5 个，放到 dest[2] 起
        System.out.println("arraycopy：" + Arrays.toString(dest));        // [0, 0, 10, 20, 30, 40, 50]

        // 4. clone：复制整个数组，修改副本不影响原数组
        int[] cloned = src.clone();
        cloned[0] = -1;
        System.out.println("clone 后修改副本：src = " + Arrays.toString(src) + "，cloned = " + Arrays.toString(cloned));

        // 5. 所谓"扩容"：数组长度不可变，只能新建更大的数组再复制，变量改为指向新数组
        int[] data = {1, 2, 3};
        data = Arrays.copyOf(data, data.length * 2);
        data[3] = 4;
        System.out.println("扩容后：" + Arrays.toString(data));    // [1, 2, 3, 4, 0, 0]

        // 6. Arrays.sort：升序排序，直接修改原数组
        int[] nums = {5, 2, 9, 1, 7};
        Arrays.sort(nums);
        System.out.println("sort：" + Arrays.toString(nums));    // [1, 2, 5, 7, 9]

        // 7. Arrays.binarySearch：二分查找，前提是数组已经排好序
        System.out.println("binarySearch(7)：" + Arrays.binarySearch(nums, 7));    // 3
        System.out.println("binarySearch(6)：" + Arrays.binarySearch(nums, 6));    // 找不到，返回 -(插入点) - 1

        // 8. Arrays.fill：把所有元素设为同一个值
        int[] filled = new int[4];
        Arrays.fill(filled, 8);
        System.out.println("fill：" + Arrays.toString(filled));      // [8, 8, 8, 8]

        // 9. 字符串数组排序：按字典序（逐个字符比较编码）
        String[] fruits = {"banana", "apple", "cherry"};
        Arrays.sort(fruits);
        System.out.println("字符串排序：" + Arrays.toString(fruits));   // [apple, banana, cherry]
    }
}
