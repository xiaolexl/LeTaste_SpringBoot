package com.itxiaole.letaste.pojo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @TableId(type = IdType.AUTO)
    private Long id;                // 用户ID（改为Long类型，对应bigint）
    private String username;        // 用户名
    private String password;        // 密码
    private String email;        // 电子邮箱
    private String studentId;       // 学号/工号
    private String role;            // 角色：user/admin（使用String，也可用枚举）
    private String avatar;          // 头像URL
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime; // 创建时间
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime; // 更新时间
}