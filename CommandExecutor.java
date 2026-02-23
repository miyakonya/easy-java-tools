package main;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Collections;

public class CommandExecutor {
    private final ProcessBuilder pb = new ProcessBuilder().redirectErrorStream(true);   // 合并错误输出
    private BufferedReader br;
    private Process process;

    public CommandExecutor(String cmd) {
        Collections.addAll(pb.command(), cmd.split(" "));   // 按空格分割，批量添加
    }
    public void exec() throws IOException {
        process = pb.start();   // 执行命令
        br = new BufferedReader(new InputStreamReader(process.getInputStream()));
    }
    public String getResult() throws IOException {
        String line;
        StringBuilder sb = new StringBuilder();
        while ((line = br.readLine()) != null) {
            sb.append(line).append("\n");
        }
        return sb.toString();
    }
    public int getExitCode() {
        return process.exitValue();
    }
    public void waitFor() throws InterruptedException {
        process.waitFor();
    }
    public void close() throws IOException {
        this.br.close();
    }
}
