/**
 * 第二章 多行字符串：JDK 8 不支持文本块（三个双引号），用 \n 加拼接等写法代替
 * 编译：javac MultiLineString.java
 * 运行：java MultiLineString
 */
public class MultiLineString {
    public static void main(String[] args) {
        // 1. \n 转义加 + 拼接：源码里分行写，输出时在 \n 处换行
        String poem = "床前明月光，\n"
                + "疑是地上霜。\n"
                + "举头望明月，\n"
                + "低头思故乡。";
        System.out.println(poem);

        System.out.println("-----");

        // 2. String.join：第一个参数是分隔符，后面依次是各行内容（JDK 8 新增）
        //    分隔符只加在行与行之间，最后一行后面不会多出换行
        String text = String.join("\n", "第一行", "第二行", "第三行");
        System.out.println(text);

        System.out.println("-----");

        // 3. 拼接 SQL 这类长文本：用 StringBuilder 逐行追加，每行自己带上 \n
        StringBuilder sb = new StringBuilder();
        sb.append("select id, name\n");
        sb.append("from student\n");
        sb.append("where age > 18");
        System.out.println(sb.toString());

        System.out.println("-----");

        // 4. 用 + 拼接时，行尾忘记留空格，相邻两行的单词会黏在一起
        String bad = "select id, name"
                + "from student";
        String good = "select id, name "
                + "from student";
        System.out.println("忘记空格：" + bad);                    // select id, namefrom student
        System.out.println("留了空格：" + good);                   // select id, name from student

        System.out.println("-----");

        // 5. 换行符：\n 在 Java 里通用；System.lineSeparator() 返回当前系统的换行符
        //    Windows 是 \r\n（2 个字符），macOS 和 Linux 是 \n（1 个字符）
        System.out.println("当前系统换行符的长度：" + System.lineSeparator().length());
        System.out.printf("printf 里用 %%n 表示当前系统的换行符%n");

        System.out.println("-----");

        // 6. 正文里要出现双引号或反斜杠，需要转义
        System.out.println("他说：\"你好\"\n路径：C:\\Users");
    }
}
