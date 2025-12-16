package repo;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CsvConnection {
    File file = new File("src/main/resources/Database.csv");
    public void write(String input) {
        try {

            BufferedWriter writer = new BufferedWriter(new FileWriter(file));
            writer.write(" " + input);
            writer.flush();
        } catch (IOException e) {
            System.out.println("Файл не найден");
        }
    }
    public List<String> readAll() {
        List<String> list = new ArrayList<>();
        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            while(reader.read() != -1 ) {
                list.add(reader.readLine());
            }
        } catch (IOException e) {
            System.out.println("Файл не найден");
        }
        return list;
    }
}
