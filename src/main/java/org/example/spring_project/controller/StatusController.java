package org.example.spring_project.controller;

import org.example.spring_project.entity.Status;
import org.example.spring_project.service.StatusService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * status 表增删改查接口。
 */
@RestController
@RequestMapping("/status")
public class StatusController {

    private final StatusService statusService;

    public StatusController(StatusService statusService) {
        this.statusService = statusService;
    }

    /** 查全部：GET /status */
    @GetMapping
    public List<Status> list() {
        return statusService.listAll();
    }

    /** 按 id 查：GET /status/1 */
    @GetMapping("/{id}")
    public ResponseEntity<Status> getById(@PathVariable Integer id) {
        Status status = statusService.getById(id);
        if (status == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(status);
    }

    /** 增：POST /status，请求体 JSON 如 {"name":"张三","age":"18岁","height":"1.7米"} */
    @PostMapping
    public ResponseEntity<Status> add(@RequestBody Status status) {
        Status saved = statusService.add(status);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    /** 改：PUT /status/1，请求体 JSON 含 id、name、age、height */
    @PutMapping("/{id}")
    public ResponseEntity<Status> update(@PathVariable Integer id, @RequestBody Status status) {
        status.setId(id);
        boolean ok = statusService.update(status);
        if (!ok) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(statusService.getById(id));
    }

    /** 删：DELETE /status/1 */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        boolean ok = statusService.deleteById(id);
        if (!ok) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
