import java.util.Arrays;

/**
 * 第四章 二维数组示例：创建、遍历、不规则数组、浅拷贝
 * 编译：javac TwoDimArray.java
 * 运行：java TwoDimArray
 */
public class TwoDimArray {
    public static void main(String[] args) {
        // 1. 静态初始化：3 行 3 列
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        System.out.println("行数：" + matrix.length);                  // 3
        System.out.println("第 0 行的列数：" + matrix[0].length);       // 3
        System.out.println("matrix[1][2] = " + matrix[1][2]);         // 第 1 行第 2 列，值是 6

        // 2. 嵌套 for 遍历：外层遍历每一行，内层遍历这一行的每一列
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }

        // 3. 动态初始化：指定行数和列数，元素取默认值
        int[][] grid = new int[2][3];
        grid[1][2] = 5;
        System.out.println("grid：" + Arrays.deepToString(grid));     // [[0, 0, 0], [0, 0, 5]]

        // 4. 二维数组本质是"数组的数组"：matrix[0] 本身就是一个一维数组
        int[] firstRow = matrix[0];
        System.out.println("第一行：" + Arrays.toString(firstRow));    // [1, 2, 3]

        // 5. 不规则数组：只指定行数，每一行的长度可以各不相同
        int[][] triangle = new int[4][];
        for (int i = 0; i < triangle.length; i++) {
            triangle[i] = new int[i + 1];                // 第 i 行有 i + 1 列
            for (int j = 0; j < triangle[i].length; j++) {
                triangle[i][j] = j + 1;
            }
        }
        System.out.println("不规则数组：" + Arrays.deepToString(triangle));

        // 6. 只指定行数时，每一行默认是 null，要先创建才能使用
        int[][] rows = new int[2][];
        System.out.println("未创建的行：" + rows[0]);                  // null

        // 7. 浅拷贝：clone 只复制了外层数组，每一行（内层数组）仍然是共享的
        int[][] original = {{1, 2}, {3, 4}};
        int[][] shallow = original.clone();
        shallow[0][0] = 999;
        System.out.println("浅拷贝改动后 original = " + Arrays.deepToString(original));   // [[999, 2], [3, 4]]

        // 8. 深拷贝：每一行也要各自复制
        int[][] source = {{1, 2}, {3, 4}};
        int[][] deep = new int[source.length][];
        for (int i = 0; i < source.length; i++) {
            deep[i] = Arrays.copyOf(source[i], source[i].length);
        }
        deep[0][0] = 999;
        System.out.println("深拷贝改动后 source = " + Arrays.deepToString(source));       // [[1, 2], [3, 4]]
        System.out.println("深拷贝改动后 deep   = " + Arrays.deepToString(deep));         // [[999, 2], [3, 4]]
    }
}
