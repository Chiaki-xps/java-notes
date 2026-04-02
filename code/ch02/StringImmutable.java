/**
 * 第二章 String 不可变、常量池与 StringBuilder 示例
 * 编译：javac StringImmutable.java
 * 运行：java StringImmutable
 */
public class StringImmutable {
    public static void main(String[] args) {
        // 1. 不可变：toUpperCase、replace 都是返回新字符串，原字符串不变
        String s = "hello";
        String upper = s.toUpperCase();
        String replaced = s.replace("l", "L");
        System.out.println("s = " + s);                          // hello
        System.out.println("upper = " + upper);                  // HELLO
        System.out.println("replaced = " + replaced);            // heLLo

        // 2. 调用方法但不接收返回值，等于什么都没做
        s.toUpperCase();
        System.out.println("丢掉返回值后 s = " + s);               // hello
        s = s.toUpperCase();                                     // 用变量接收，s 改为指向新字符串
        System.out.println("接收返回值后 s = " + s);               // HELLO

        // 3. 变量改的是"指向"，旧字符串原封不动
        String a = "hello";
        String old = a;
        a = a + " world";                                        // 拼接产生新字符串，a 改为指向它
        System.out.println("a = " + a);                          // hello world
        System.out.println("old = " + old);                      // hello
        System.out.println("a == old：" + (a == old));           // false，已经是两个不同的对象

        // 4. 想"改"某个字符，只能拼出新字符串：把首字母变大写
        String word = "java";
        String capitalized = word.substring(0, 1).toUpperCase() + word.substring(1);
        System.out.println("首字母大写：" + capitalized + "，原字符串：" + word);

        // 5. 常量池：相同内容的字面量复用同一个对象；new 强制创建新对象
        String p = "hello";
        String q = "hello";
        String r = new String("hello");
        System.out.println("p == q：" + (p == q));               // true
        System.out.println("p == r：" + (p == r));               // false
        System.out.println("p.equals(r)：" + p.equals(r));       // true，equals 比较内容

        // 6. 运行时拼接得到的是新对象，同样不能用 == 比较内容
        String x = "hel";
        String y = x + "lo";
        System.out.println("y == \"hello\"：" + (y == "hello"));          // false
        System.out.println("y.equals(\"hello\")：" + y.equals("hello"));  // true

        // 7. 把常量写在前面更安全：变量为 null 时不会抛出空指针异常
        String input = null;
        System.out.println("\"yes\".equals(input)：" + "yes".equals(input));   // false
        // System.out.println(input.equals("yes"));    // 去掉注释会抛出 NullPointerException

        // 8. final 锁住的是变量（不能再指向别的字符串），不是字符串内容
        final String fixed = "abc";
        // fixed = "xyz";                   // 去掉注释会编译报错：无法为最终变量fixed分配值
        System.out.println("fixed = " + fixed);

        // 9. 频繁修改用 StringBuilder：它的内容可以直接修改，不会每次都创建新对象
        StringBuilder sb = new StringBuilder();
        StringBuilder same = sb.append("a");                     // append 返回的就是 sb 自己
        System.out.println("append 返回同一个对象：" + (sb == same));   // true
        for (int i = 1; i <= 5; i++) {
            sb.append(i).append(",");
        }
        sb.append("end");
        String result = sb.toString();                           // 最后转成 String
        System.out.println("StringBuilder 结果：" + result);       // a1,2,3,4,5,end
    }
}
