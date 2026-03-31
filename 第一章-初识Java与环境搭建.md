# 第一章 初识 Java 与环境搭建

> 本章目标：理解 Java 是什么、JVM/JRE/JDK 三者的关系，搭好自己的开发环境，并成功运行第一个 Java 程序。

## 1.1 Java 是什么

Java 是 1995 年由 Sun 公司（后被 Oracle 收购）推出的一门面向对象的编程语言。它最大的特点是"一次编写，到处运行"（Write Once, Run Anywhere）：同一份 Java 程序，不需要修改，就能在 Windows、macOS、Linux 等不同系统上运行。

这个特性的背后，靠的是 JVM。

### JVM、JRE、JDK 的关系

初学者最容易混淆这三个名词，用一张表区分：

| 名称 | 全称 | 是什么 | 给谁用 |
|---|---|---|---|
| JVM | Java Virtual Machine | 运行字节码的虚拟机 | 机器 |
| JRE | Java Runtime Environment | JVM + 运行所需的核心类库 | 只运行程序的人 |
| JDK | Java Development Kit | JRE + 开发工具（编译器 javac 等） | 写代码的人 |

三者的包含关系：`JDK ⊃ JRE ⊃ JVM`。

它们是如何协作的？Java 源码（`.java` 文件）不能被操作系统直接执行，需要先用 `javac` 编译成字节码（`.class` 文件），再交给 JVM 去解释或编译执行。字节码是"通用中间格式"，不同平台上的 JVM 各自负责把它翻译成当前系统的机器码，这就实现了跨平台。

```mermaid
flowchart LR
    A["HelloWorld.java"] -->|"javac 编译"| B["HelloWorld.class 字节码"]
    B -->|"类加载"| C["JVM"]
    C --> D["Windows"]
    C --> E["macOS"]
    C --> F["Linux"]
```

几个补充说明：

- JVM 只认字节码，不认 Java 语言。所以 Kotlin、Scala 等语言也能跑在 JVM 上。
- 从 JDK 11 起，Oracle 不再单独提供 JRE 安装包，装 JDK 即可。
- 平时说"装 Java"，指的就是装 JDK。

> 顺带一提：你可能会听到 Java EE 这个词。它是运行在 Java 之上的一套企业级开发规范（Servlet、JPA 等），与本书讲的 Java 语言本身是两回事，现在已更名为 Jakarta EE，后续章节用到时再展开。

## 1.2 搭建开发环境

学习 Java 需要三样东西：JDK、一个版本管理工具、一个 IDE。

### 第一步：安装 SDKMAN

SDKMAN 是 macOS / Linux 下管理 JDK 版本的命令行工具，一条命令即可完成 JDK 的安装与切换，比手动下载压缩包、配置环境变量省心得多。

```bash
curl -s "https://get.sdkman.io" | bash
source ~/.sdkman/bin/sdkman-init.sh
sdk version   # 出现版本号即安装成功
```

> Windows 用户可先启用 WSL（Windows 内置的 Linux 子系统），再按上述步骤操作。

### 第二步：安装 JDK

```bash
sdk list java                # 列出所有可用版本
sdk install java 17.0.x-xxx  # 安装 JDK 17，版本号以列表为准
sdk default java 17.0.x-xxx  # 设为默认版本
java -version                # 输出版本信息即成功
```

今后想安装其他版本（如 21）或切回旧版本，只需 `sdk install` / `sdk use`，多版本互不干扰。

### 第三步：安装 IDE

推荐使用 IntelliJ IDEA（社区版免费）作为开发工具。从官网下载安装后，新建项目时它会自动识别 SDKMAN 安装的 JDK，选择即可开始写代码。

初学阶段不建议用纯文本编辑器手动编译运行，把精力留给语言本身。

### 环境自检

新开一个终端，依次执行：

```bash
sdk version
java -version
```

两条命令都有正常输出，环境就绪。

## 1.3 第一个程序：Hello World

按国际惯例，第一个程序向世界问好。新建文件 `HelloWorld.java`，内容如下：

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

在终端编译并运行：

```bash
javac HelloWorld.java   # 编译，生成 HelloWorld.class
java HelloWorld         # 运行（注意不带 .class 后缀）
```

看到输出 `Hello, World!`，恭喜你，第一个 Java 程序运行成功。

这两条命令分工不同，初学者容易混淆：

| 命令 | 做什么 | 产出 |
|---|---|---|
| `javac HelloWorld.java` | 编译：把源码翻译成字节码 | 同目录生成 `HelloWorld.class` |
| `java HelloWorld` | 运行：JVM 加载类并执行 `main` 方法 | 控制台的运行结果 |

几个容易踩的坑：

- 必须先 `javac` 编译成功，才能 `java` 运行。直接运行未编译的代码会报错 `错误: 找不到或无法加载主类 HelloWorld`。
- `java` 后面跟的是类名，不能写成 `java HelloWorld.class`，也不能写成 `java HelloWorld.java`，同样会报找不到主类。
- 类名区分大小写，`java helloworld` 找不到 `HelloWorld` 类。
- 文件名必须和 `public` 类名完全一致（包括大小写），否则 `javac` 会报错：`类HelloWorld是公共的, 应在名为 HelloWorld.java 的文件中声明`。

### 逐行解读

- `public class HelloWorld`：定义一个公开的类。公开类的类名必须与文件名完全一致（`HelloWorld.java`），这是 Java 的硬性规定，具体见下面的命名规范。
- `public static void main(String[] args)`：程序入口方法，JVM 从这里开始执行。写法基本固定，现阶段照抄即可，含义在后续章节逐步拆解。注意：是**每个类**最多写一个这样的方法，不是整个项目只能有一个；运行时从你用 `java 类名` 指定的那个类的 `main` 开始。哪些部分能改、一个项目能有几个，见下面的"main 方法详解"。
- `System.out.println(...)`：向控制台打印一行文字，是最常用的输出语句。注意每条语句以分号结尾。
- 大括号 `{}`：划定类和方法的边界，Java 用大括号组织代码结构，缩进只是美观，不像 Python 那样有语法意义。

### 文件命名与类命名规范

命名分两类：违反会编译报错的硬性规则，以及不报错但团队都在用的习惯。

硬性规则：

- 一个 `.java` 文件里可以有多个类，但只能有一个 `public` 类，且文件名必须与这个 `public` 类的名字完全一致（含大小写），即 `public class HelloWorld` 对应 `HelloWorld.java`。
- 类名只能由字母、数字、下划线 `_`、美元符 `$` 组成，不能以数字开头，不能包含空格和中文，也不能使用 Java 关键字。
- 类名区分大小写，`HelloWorld` 和 `helloworld` 是两个不同的类。

命名习惯（大驼峰，也叫 PascalCase）：

- 类名每个单词首字母大写，如 `HelloWorld`、`StudentScore`、`UserInfo`。
- 变量名和方法名用小驼峰：首单词全小写，后续单词首字母大写，如 `studentName`、`totalPrice`。
- 常量名全部大写，多个单词用下划线分隔，如 `MAX_SIZE`，第二章会详细讲。
- 文件名跟随类名，自然也是大驼峰，如 `HelloWorld.java`。

为什么要求 `public` 类名与文件名一致？因为 Java 的类加载器是按"类的全名"去定位 `.class` 文件的。类名 `HelloWorld` 对应的字节码文件名就是 `HelloWorld.class`，文件名对不上，`java` 命令就找不到入口类。所以从写第一个程序开始，就养成"文件名 = public 类名"的习惯。

### 一个文件可以写多个类

一个 `.java` 文件里可以有多个类，但只能有一个 `public` 类，且文件名必须与这个 `public` 类一致；其余类不加 `public`，用默认的包访问权限。这里的"只能有一个"只针对单个文件，项目里可以有多个 `public` 类，每个各占一个同名的 `.java` 文件，见下面"main 方法详解"的示例。以 `HelloWorld.java` 同时放主类和辅助类为例：

```java
public class HelloWorld {
    public static void main(String[] args) {
        Helper.sayHi();
    }
}

class Helper {
    static void sayHi() {
        System.out.println("Hi from Helper");
    }
}
```

编译后每个类各生成一个 `.class` 文件：`HelloWorld.class` 和 `Helper.class`。运行 `java HelloWorld` 输出 `Hi from Helper`；直接 `java Helper` 会因为找不到 `main` 方法而报错。

几个细节：

- 如果文件里没有 `public` 类，文件名就不受限制，可以随便起。
- 一个文件编译后有 N 个类，就会生成 N 个 `.class` 文件，不会因为写在同一文件里就合成一个。
- 实际开发中通常还是一个文件只放一个类，方便维护，但这不是语法强制要求。

### main 方法详解

前面说过 `main` 写法固定、照抄即可。这里把两个常见疑问讲清楚：这串写法哪些地方能改？一个项目里是不是只能有一个 `main`？

#### 每个部分的作用

`public static void main(String[] args)` 看着像一串固定咒语，其实每个词都有分工：

| 部分 | 作用 |
|---|---|
| `public` | 公开。JVM 是在类的外面调用 `main` 的，所以必须公开 |
| `static` | 静态。JVM 启动时还没有创建任何对象，静态方法不需要对象就能调用（`static` 的完整含义在学习类和对象时再讲） |
| `void` | 没有返回值。JVM 只负责调用它，不关心返回什么 |
| `main` | 方法名。JVM 固定按这个名字寻找入口 |
| `String[] args` | 接收命令行参数的字符串数组 |

#### 哪些能改

结论：除了参数名 `args`，其余部分都不能改。

下面的改动都在 JDK 8 下实测过。注意报错出现在**运行**（`java` 命令）时，不是编译时：对编译器来说，`main` 只是一个普通的方法名，`javac` 全部放行，只有 JVM 启动程序时才检查入口是否符合要求。

| 改动 | 运行时的报错（以类名 `Demo` 为例） |
|---|---|
| 去掉 `public` | `错误: 在类 Demo 中找不到 main 方法` |
| 去掉 `static` | `错误: main 方法不是类 Demo 中的static` |
| `void` 改成 `int` | `错误: main 方法必须返回类 Demo 中的空类型值` |
| 方法名写成 `Main` | `错误: 在类 Demo 中找不到 main 方法` |
| 参数写成 `String` 或 `int[]`，或者不带参数 | `错误: 在类 Demo 中找不到 main 方法` |

报错信息的后面还会直接提示正确写法 `public static void main(String[] args)`，照着改即可。

下面这些写法和标准写法等价，也能正常运行：

```java
public static void main(String[] xyz)         // 参数名随便取，args 只是习惯
public static void main(String args[])        // 中括号写在变量名后面（C 语言风格）
public static void main(String... args)       // 可变参数写法
public static void main(final String[] args)  // 参数前加 final
static public void main(String[] args)        // public 和 static 顺序对调
```

不过这些写法没有任何好处，只会让别人读着奇怪。实际开发中统一写 `public static void main(String[] args)`。

- `main` 本质上是一个普通的静态方法，只是 JVM 约定从它开始执行。别的代码也可以像调用普通方法一样调用它，比如 `AnotherMain.main(new String[0]);`。
- 同一个类里还可以写参数不同的 `main`，比如 `main(int n)`（这叫方法重载，学到方法时会讲）。它能通过编译，但 JVM 只认 `main(String[] args)`，另一个只能自己手动调用。
- 实际项目里，一个程序通常只有一个启动类写 `main`，其余的类都是被它调用的，不需要入口。

> 提示：你可能在网上见到不带 `public static` 的写法，比如 `void main() { ... }`。这是新版本放宽了入口方法的规定：JDK 21 起以预览特性引入，JDK 25 起成为正式特性，旧写法依然有效。这种新写法在 JDK 8 下运行会报错。本书基于 JDK 8，暂时不用，升级 JDK 后再学不迟。

## 1.4 程序是如何运行的

回头看整个过程，一个 Java 程序从源码到输出经历了四个阶段：

1. 编写：在 `.java` 文件中写源码。
2. 编译：`javac` 把源码编译成字节码（`.class`）。
3. 加载：JVM 的类加载器把字节码读入内存。
4. 执行：JVM 的执行引擎逐条解释执行字节码，遇到反复执行的"热点代码"，再由 JIT 即时编译器编成机器码以提速。

理解这个流程后，本章开头"一次编写，到处运行"的原理就完整了：`.class` 文件是统一格式，不同平台的 JVM 负责最后的翻译。

这也回答了一个实际问题：把写好的程序发给别人运行，对方的电脑上必须装有 JRE（或 JDK），因为字节码需要 JVM 来执行。

## 1.5 本章小结

- Java 是面向对象的跨平台语言，跨平台的核心是 JVM。
- 三者关系：JDK 包含 JRE，JRE 包含 JVM；开发者装 JDK 即可。
- Java入口程序规定的方法必须是静态方法，方法名必须为main，括号内的参数必须是String数组。
- 程序入口是 `public static void main(String[] args)`：除参数名 `args` 外都不能改，改了会在运行时报错；`public` 类名必须与文件名一致（含大小写）。
- 一个 `.java` 文件可以写多个类，但最多一个 `public` 类；项目里可以有多个 `public` 类，每个 `public` 类各占一个同名文件。每个类编译后各生成一个 `.class` 文件。
- 类名用大驼峰（`HelloWorld`），变量名和方法名用小驼峰（`studentName`），常量名全大写加下划线（`MAX_SIZE`）。
- `javac` 负责编译、生成 `.class`；`java` 负责运行、参数是类名且不带后缀，两者顺序不能颠倒。
- 源码经 `javac` 编译为字节码，由 JVM 加载执行。

