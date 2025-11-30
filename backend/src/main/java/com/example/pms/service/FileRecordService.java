package com.example.pms.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.pms.entity.FileRecord;
import com.example.pms.mapper.FileRecordMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class FileRecordService extends ServiceImpl<FileRecordMapper, FileRecord> {

    public FileRecord createRecord(String fileName, String storedPath, String url, String uploader, long size) {
        FileRecord record = new FileRecord();
        record.setFileName(fileName);
        record.setStoredPath(storedPath);
        record.setUrl(url);
        record.setUploader(uploader);
        record.setSize(size);
        record.setCreatedAt(LocalDateTime.now());
        save(record);
        return record;
    }
}
