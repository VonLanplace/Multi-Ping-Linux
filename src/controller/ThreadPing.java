package controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ThreadPing extends Thread {
    String command[];
    String nome;

    public ThreadPing(String nome, String servidor)
    {
        this.nome = nome;
        StringBuffer prompt = new StringBuffer();
        prompt.append("ping -4 -c 10 ");
        prompt.append(servidor);
        command = prompt.toString().split(" ");
    }

    private String os()
    {
        return System.getProperty("os.name").toString();
    }

    @Override
    public void run()
    {
        try {
            String os = os();
            if (!os.contains("Linux")) {
                StringBuffer text = new StringBuffer();
                text.append("Este não é um sistema Linux é um ");
                text.append(os);
                text.append("!");
                System.out.println(text.toString());
                return;
            }
            go();
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }

    private void go() throws IOException
    {
        Process process = Runtime.getRuntime().exec(command);
        InputStreamReader reader = new InputStreamReader(process.getInputStream());
        BufferedReader buffer = new BufferedReader(reader);
        String line = buffer.readLine();
        int count = 1;
        while (line != null) {
            StringBuffer text = new StringBuffer();
            if (line.contains("ms") && !line.contains("%")) {
                text.append(nome);

                if (line.contains("rtt")) {
                    text.append(" => ");
                    String[] linha = line.split("/");
                    text.append("avg ");
                    text.append(linha[4]);
                    text.append(" ms\n");
                } else {
                    String[] linha = line.split(" ");
                    text.append(" ");
                    text.append(count++);
                    text.append("° => ");
                    text.append(linha[7]);
                    text.append(" ms\n");
                }
            }
            System.out.print(text.toString());
            line = buffer.readLine();
        }
        buffer.close();
        reader.close();
        process.destroy();
    }
}
