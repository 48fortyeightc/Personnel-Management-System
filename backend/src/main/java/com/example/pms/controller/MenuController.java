package com.example.pms.controller;

import com.example.pms.entity.SysMenu;
import com.example.pms.service.SysMenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/menus")
@RequiredArgsConstructor
public class MenuController {

    private final SysMenuService menuService;

    @GetMapping
    public List<SysMenu> list() {
        return menuService.list();
    }

    @PostMapping
    public SysMenu create(@RequestBody SysMenu menu) {
        menuService.save(menu);
        return menu;
    }

    @PutMapping("/{id}")
    public SysMenu update(@PathVariable Long id, @RequestBody SysMenu menu) {
        menu.setId(id);
        menuService.updateById(menu);
        return menu;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        menuService.removeById(id);
    }

    @DeleteMapping
    public void deleteBatch(@RequestParam List<Long> ids) {
        menuService.removeByIds(ids);
    }

    @PostMapping("/import")
    public List<SysMenu> importMenus(@RequestParam("file") MultipartFile file) throws IOException {
        return menuService.importFromCsv(file);
    }

    @GetMapping("/export")
    public ResponseEntity<byte[]> exportMenus() throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        menuService.exportToCsv(out);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=menus.csv")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(out.toByteArray());
    }
}
