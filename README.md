# easy-java-tools
一个简单易用的Java工具类库，封装了常用的命令执行和文件操作，计划在将来添加更多的工具类库。

## 特点
简化IO操作，不需要手动创建输入输出流。

## 快速开始
命令执行：
```java
CommandExecutor ce = new CommandExecutor("whoami");
ce.exec();
System.out.println(ce.getResult());
ce.close();
```

文件读写：
```java
FileUtils file = new FileUtils("example.txt", "UTF-8", true);
file.write("你好世界");
System.out.println(file.read());
file.close();
```
