import java.io.*;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            ProcessBuilder pb = new ProcessBuilder("java", "-jar", "..\\CalculadoraPMM_jar\\CalculadoraPMM.jar");
            Process p = pb.start();
            InputStream is = p.getInputStream();
            InputStreamReader isr = new InputStreamReader(is);
            BufferedReader br = new BufferedReader(isr);
            String linea;
            linea = br.readLine();
            System.out.println(linea);

            linea = br.readLine();
            System.out.println(linea);


            OutputStream os = p.getOutputStream();
            OutputStreamWriter osw = new OutputStreamWriter(os);
            BufferedWriter bw = new BufferedWriter(osw);

            bw.write(sc.nextLine()+"\n");
            bw.flush();
            linea= br.readLine();
            System.out.println(linea);

            bw.write(sc.nextLine()+"\n");
            bw.flush();
            linea= br.readLine();
            System.out.println(linea);

            bw.write(sc.nextLine()+"\n");
            bw.flush();
            linea= br.readLine();
            System.out.println(linea);

            linea = br.readLine();
            System.out.println(linea);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}