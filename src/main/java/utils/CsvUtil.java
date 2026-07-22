package utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CsvUtil {

    public static Object[][] getTestData(String filePath) throws IOException {

        List<Object[]> records = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader(src/main/resources/testdata/LoginData.csv));

        String line;

        // Skip the header row
        br.readLine();

        while ((line = br.readLine()) != null) {

            String[] values = line.split(",");

            records.add(values);
        }

        br.close();

        return records.toArray(new Object[0][]);
    }
}