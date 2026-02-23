package main;

import java.io.*;

public class FileUtils {
    private final BufferedReader br;
    private  final BufferedWriter bw;
    public FileUtils(String filepath, String charset, boolean append) throws FileNotFoundException, UnsupportedEncodingException {
        br = new BufferedReader(new InputStreamReader(new FileInputStream(filepath), charset));
        bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(filepath, append), charset));
    }

    public String read() throws IOException {
        String line;
        StringBuilder sb = new StringBuilder();
        while ((line = br.readLine()) != null) {
            sb.append(line);
            sb.append("\n");
        }
        return sb.toString();
    }
    public void write(String data) throws IOException {
        bw.write(data, 0, data.length());
        bw.flush();
    }
    public void close() throws IOException {
        br.close();
        bw.close();
    }
}
