package com.example.pms.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.pms.entity.SysMenu;
import com.example.pms.mapper.SysMenuMapper;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Service
public class SysMenuService extends ServiceImpl<SysMenuMapper, SysMenu> {

    public List<SysMenu> importFromCsv(MultipartFile file) throws IOException {
        List<SysMenu> menus = new ArrayList<>();
        try (InputStream is = file.getInputStream();
             BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            Iterable<CSVRecord> records = CSVFormat.DEFAULT.withFirstRecordAsHeader().parse(reader);
            for (CSVRecord record : records) {
                SysMenu menu = new SysMenu();
                menu.setName(record.get("name"));
                menu.setPath(record.get("path"));
                menu.setIcon(record.get("icon"));
                menu.setParentId(parseLong(record, "parentId"));
                menu.setSortOrder(parseInteger(record, "sortOrder"));
                menus.add(menu);
            }
        }
        saveBatch(menus);
        return menus;
    }

    private Long parseLong(CSVRecord record, String column) {
        String value = record.get(column);
        return value == null || value.isEmpty() ? null : Long.parseLong(value);
    }

    private Integer parseInteger(CSVRecord record, String column) {
        String value = record.get(column);
        return value == null || value.isEmpty() ? null : Integer.parseInt(value);
    }

    public void exportToCsv(OutputStream outputStream) throws IOException {
        List<SysMenu> menus = list();
        try (CSVPrinter printer = new CSVPrinter(new OutputStreamWriter(outputStream, StandardCharsets.UTF_8),
                CSVFormat.DEFAULT.withHeader("name", "path", "icon", "parentId", "sortOrder"))) {
            for (SysMenu menu : menus) {
                printer.printRecord(menu.getName(), menu.getPath(), menu.getIcon(), menu.getParentId(), menu.getSortOrder());
            }
        }
    }
}
