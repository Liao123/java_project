package org.example.spring_project.entity;

/**
 * 对应数据库 app_db 里的 status 表（字段：id, name, age, height）
 */
public class Status {

    private Integer id;
    private String name;
    private String age;
    private String height;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getHeight() {
        return height;
    }

    public void setHeight(String height) {
        this.height = height;
    }
}
