package com.itxiaole.letaste.pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 菜品实体类
 * 对应数据库表：dish
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Dish {
    @TableId(type = IdType.AUTO)
    private Long id;                    // 菜品ID，自增主键
    private String name;                 // 菜品名称
    private String description;           // 菜品描述
    private BigDecimal price;             // 价格
    private String image;                 // 菜品图片URL
    /**
     * 状态：0-下架，1-正常
     */
    private Integer status;
    private String canteenName;           // 所属窗口名称
    private String canteenLocation;       // 窗口位置描述
    private BigDecimal score;             // 菜品评分，保留两位小数
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;      // 创建时间，插入时自动填充
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;      // 更新时间，插入和更新时自动填充
}