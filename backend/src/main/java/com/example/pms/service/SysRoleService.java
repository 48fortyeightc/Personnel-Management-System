package com.example.pms.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.pms.entity.SysRole;
import com.example.pms.mapper.SysRoleMapper;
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
public class SysRoleService extends ServiceImpl<SysRoleMapper, SysRole> {

    public List<SysRole> importFromCsv(MultipartFile file) throws IOException {
        List<SysRole> roles = new ArrayList<>();
        try (InputStream is = file.getInputStream();
             BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            Iterable<CSVRecord> records = CSVFormat.DEFAULT
                    .withFirstRecordAsHeader()
                    .parse(reader);
            for (CSVRecord record : records) {
                SysRole role = new SysRole();
                role.setName(record.get("name"));
                role.setCode(record.get("code"));
                role.setDescription(record.get("description"));
                roles.add(role);
            }
        }
        saveBatch(roles);
        return roles;
    }

    public void exportToCsv(OutputStream outputStream) throws IOException {
        List<SysRole> roles = list();
        try (CSVPrinter printer = new CSVPrinter(new OutputStreamWriter(outputStream, StandardCharsets.UTF_8),
                CSVFormat.DEFAULT.withHeader("name", "code", "description"))) {
            for (SysRole role : roles) {
                printer.printRecord(role.getName(), role.getCode(), role.getDescription());
            }
        }
    }
}
