/**
 * 第四章 main 方法的参数 String[] args
 * 编译：javac MainArgs.java
 * 运行：java MainArgs hello 123 "java notes"
 */
public class MainArgs {
    public static void main(String[] args) {
        // args 是一个 String 数组，装的是运行程序时在类名后面写的参数
        System.out.println("参数个数：" + args.length);
        for (int i = 0; i < args.length; i++) {
            System.out.println("args[" + i + "] = " + args[i]);
        }

        // 命令行传进来的永远是字符串，哪怕看起来是数字，+ 做的也是拼接，不是加法
        if (args.length >= 2) {
            System.out.println("args[0] + args[1] = " + (args[0] + args[1]));
        }
    }
}
