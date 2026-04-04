import java.util.Arrays;

/**
 * 第四章 常见陷阱示例（都能编译运行，请对照笔记观察输出）
 * 编译：javac ArrayTraps.java
 * 运行：java ArrayTraps
 */
public class ArrayTraps {
    public static void main(String[] args) {
        // 陷阱一：增强 for 里的循环变量只是元素的副本，改它不会改数组
        int[] nums = {1, 2, 3};
        for (int n : nums) {
            n = n * 2;
        }
        System.out.println("陷阱一：nums = " + Arrays.toString(nums) + "，并没有翻倍");
        for (int i = 0; i < nums.length; i++) {          // 想真正修改元素，要用下标
            nums[i] = nums[i] * 2;
        }
        System.out.println("        用下标修改后：" + Arrays.toString(nums));

        // 陷阱二：Arrays.sort 直接修改原数组，排序后原来的顺序就丢了
        int[] scores = {88, 95, 60, 75};
        int[] backup = Arrays.copyOf(scores, scores.length);   // 需要保留原顺序，就先复制
        Arrays.sort(scores);
        System.out.println("陷阱二：排序后 scores = " + Arrays.toString(scores));
        System.out.println("        先复制的 backup = " + Arrays.toString(backup));

        // 陷阱三：binarySearch 要求数组已排序，对未排序的数组结果不可靠
        int[] unsorted = {5, 2, 9, 1, 7};
        System.out.println("陷阱三：未排序时 binarySearch(7) = " + Arrays.binarySearch(unsorted, 7));   // -3，其实 7 在下标 4
        Arrays.sort(unsorted);
        System.out.println("        排序后再查：" + Arrays.binarySearch(unsorted, 7));                  // 3
    }
}
