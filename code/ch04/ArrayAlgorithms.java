import java.util.Arrays;

/**
 * 第四章 常见数组算法：求和、平均值、最大最小值、查找、反转、冒泡排序
 * 编译：javac ArrayAlgorithms.java
 * 运行：java ArrayAlgorithms
 */
public class ArrayAlgorithms {
    public static void main(String[] args) {
        int[] scores = {88, 95, 72, 100, 66};

        // 1. 求和与平均值：整数相除会丢小数，要先把其中一个转成 double
        int sum = 0;
        for (int s : scores) {
            sum += s;
        }
        double avg = (double) sum / scores.length;
        System.out.println("总分：" + sum + "，平均分：" + avg);

        // 2. 最大值、最小值：先假设第一个元素就是最大/最小，再逐个比较（"擂台法"）
        int max = scores[0];
        int min = scores[0];
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > max) {
                max = scores[i];
            }
            if (scores[i] < min) {
                min = scores[i];
            }
        }
        System.out.println("最高分：" + max + "，最低分：" + min);

        // 3. 线性查找：找到返回下标，找不到返回 -1
        int target = 72;
        int index = -1;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] == target) {
                index = i;
                break;
            }
        }
        System.out.println("查找 " + target + "，下标：" + index);

        // 4. 反转数组：首尾交换，只需要循环一半
        int[] arr = {1, 2, 3, 4, 5};
        for (int i = 0; i < arr.length / 2; i++) {
            int tmp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = tmp;
        }
        System.out.println("反转后：" + Arrays.toString(arr));    // [5, 4, 3, 2, 1]

        // 5. 冒泡排序：相邻元素两两比较，大的往后"冒"，每一轮把当前最大的放到末尾
        int[] nums = {5, 2, 9, 1, 7};
        for (int round = 0; round < nums.length - 1; round++) {
            for (int j = 0; j < nums.length - 1 - round; j++) {
                if (nums[j] > nums[j + 1]) {
                    int tmp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = tmp;
                }
            }
            System.out.println("第 " + (round + 1) + " 轮后：" + Arrays.toString(nums));
        }
    }
}
