package com.example.pms.controller;

import com.example.pms.entity.SysRole;
import com.example.pms.service.SysRoleService;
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
@RequestMapping("/api/roles")
@RequiredArgsConstructor
public class RoleController {

    private final SysRoleService roleService;

    @GetMapping
    public List<SysRole> list() {
        return roleService.list();
    }

    @PostMapping
    public SysRole create(@RequestBody SysRole role) {
        roleService.save(role);
        return role;
    }

    @PutMapping("/{id}")
    public SysRole update(@PathVariable Long id, @RequestBody SysRole role) {
        role.setId(id);
        roleService.updateById(role);
        return role;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        roleService.removeById(id);
    }

    @DeleteMapping
    public void deleteBatch(@RequestParam List<Long> ids) {
        roleService.removeByIds(ids);
    }

    @PostMapping("/import")
    public List<SysRole> importRoles(@RequestParam("file") MultipartFile file) throws IOException {
        return roleService.importFromCsv(file);
    }

    @GetMapping("/export")
    public ResponseEntity<byte[]> exportRoles() throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        roleService.exportToCsv(out);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=roles.csv")
                .contentType(MediaType.parseMediaType("text/csv"))
                .body(out.toByteArray());
    }
}
