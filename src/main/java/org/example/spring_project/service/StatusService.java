package org.example.spring_project.service;

import org.example.spring_project.entity.Status;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Service;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

/**
 * 负责 status 表的增删改查：用 JdbcTemplate 执行 SQL。
 */
@Service
public class StatusService {

    private final JdbcTemplate jdbcTemplate;

    public StatusService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /** 查：全部 */
    public List<Status> listAll() {
        String sql = "SELECT id, name, age, height FROM status";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Status.class));
    }

    /** 查：按 id */
    public Status getById(Integer id) {
        String sql = "SELECT id, name, age, height FROM status WHERE id = ?";
        List<Status> list = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Status.class), id);
        return list.isEmpty() ? null : list.get(0);
    }

    /** 增：插入一条，返回带自增 id 的对象 */
    public Status add(Status status) {
        String sql = "INSERT INTO status (name, age, height) VALUES (?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, status.getName());
            ps.setString(2, status.getAge());
            ps.setString(3, status.getHeight());
            return ps;
        }, keyHolder);
        Number key = keyHolder.getKey();
        if (key != null) {
            status.setId(key.intValue());
        }
        return status;
    }

    /** 改：按 id 更新 */
    public boolean update(Status status) {
        if (status.getId() == null) return false;
        String sql = "UPDATE status SET name = ?, age = ?, height = ? WHERE id = ?";
        int rows = jdbcTemplate.update(sql,
                status.getName(), status.getAge(), status.getHeight(), status.getId());
        return rows > 0;
    }

    /** 删：按 id 删除 */
    public boolean deleteById(Integer id) {
        String sql = "DELETE FROM status WHERE id = ?";
        int rows = jdbcTemplate.update(sql, id);
        return rows > 0;
    }
}
