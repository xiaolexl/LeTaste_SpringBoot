package com.itxiaole.letaste.pojo.query;

import lombok.Data;
import org.springframework.ai.tool.annotation.ToolParam;

import java.math.BigDecimal;

@Data
public class DishQuery {
    @ToolParam(required = false, description = "菜品描述")
    private String description;
    @ToolParam(required = false, description = "菜品状态,1在售，0不在售")
    private Integer status;
    @ToolParam(required = false, description = "菜品价格")
    private BigDecimal price;
    @ToolParam(required = false, description = "菜品评分、1-5分")
    private BigDecimal score;
    @ToolParam(required = false, description = "所属窗口名称")
    private String canteenName;
    @ToolParam(required = false, description = "窗口位置描述")
    private String canteenLocation;
}
