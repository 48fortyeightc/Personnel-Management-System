package com.example.pms.controller;

import com.example.pms.entity.FileRecord;
import com.example.pms.service.FileRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/files")
@RequiredArgsConstructor
public class FileController {

    private final FileRecordService fileRecordService;

    @Value("${file.upload-dir:uploads}")
    private String uploadDir;

    @GetMapping
    public List<FileRecord> list() {
        return fileRecordService.list();
    }

    @PostMapping("/upload")
    public FileRecord upload(@RequestParam("file") MultipartFile file,
                             @RequestParam(value = "uploader", defaultValue = "system") String uploader) throws IOException {
        Files.createDirectories(Paths.get(uploadDir));
        String storedName = UUID.randomUUID() + "-" + file.getOriginalFilename();
        Path target = Paths.get(uploadDir, storedName);
        file.transferTo(target);
        String url = "/files/" + storedName;
        FileRecord record = new FileRecord();
        record.setFileName(file.getOriginalFilename());
        record.setStoredPath(target.toString());
        record.setUrl(url);
        record.setUploader(uploader);
        record.setSize(file.getSize());
        record.setCreatedAt(LocalDateTime.now());
        fileRecordService.save(record);
        return record;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) throws IOException {
        FileRecord record = fileRecordService.getById(id);
        if (record != null) {
            fileRecordService.removeById(id);
            if (record.getStoredPath() != null) {
                Path path = Paths.get(record.getStoredPath());
                if (Files.exists(path)) {
                    Files.delete(path);
                }
            }
        }
    }
}
