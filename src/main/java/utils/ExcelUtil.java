package utils;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public final class ExcelUtil {
    private static final Path WORKBOOK_PATH = Paths.get("target", "test-data", "LoginData.xlsx");
    private static final String[][] DEFAULT_INVALID_LOGIN_ROWS = {
            { "TC01", "standard_user", "wrong_password", "Username and password do not match any user in this service" },
            { "TC02", "invalid_user", "secret_sauce", "Username and password do not match any user in this service" }
    };

    private ExcelUtil() {
    }

    public static Object[][] getInvalidLoginData() throws IOException {
        ensureWorkbookExists();
        List<Object[]> rows = new ArrayList<>();
        DataFormatter formatter = new DataFormatter();
        try (InputStream input = Files.newInputStream(WORKBOOK_PATH);
                XSSFWorkbook workbook = new XSSFWorkbook(input)) {
            Sheet sheet = workbook.getSheet("Login");
            if (sheet == null || sheet.getLastRowNum() < 1) {
                throw new IOException("Login sheet is missing or contains no test data: " + WORKBOOK_PATH);
            }
            for (int index = 1; index <= sheet.getLastRowNum(); index++) {
                Row row = sheet.getRow(index);
                if (row == null) {
                    continue;
                }
                rows.add(new Object[] {
                        formatter.formatCellValue(row.getCell(0)),
                        formatter.formatCellValue(row.getCell(1)),
                        formatter.formatCellValue(row.getCell(2)),
                        formatter.formatCellValue(row.getCell(3))
                });
            }
        }
        return rows.toArray(new Object[0][]);
    }

    private static void ensureWorkbookExists() throws IOException {
        if (Files.exists(WORKBOOK_PATH)) {
            return;
        }
        Files.createDirectories(WORKBOOK_PATH.getParent());
        try (XSSFWorkbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Login");
            addRow(sheet, 0, new String[] { "caseId", "username", "password", "expectedError" });
            for (int index = 0; index < DEFAULT_INVALID_LOGIN_ROWS.length; index++) {
                addRow(sheet, index + 1, DEFAULT_INVALID_LOGIN_ROWS[index]);
            }
            try (OutputStream output = Files.newOutputStream(WORKBOOK_PATH)) {
                workbook.write(output);
            }
        }
    }

    private static void addRow(Sheet sheet, int rowIndex, String[] values) {
        Row row = sheet.createRow(rowIndex);
        for (int column = 0; column < values.length; column++) {
            row.createCell(column).setCellValue(values[column]);
        }
    }
}
