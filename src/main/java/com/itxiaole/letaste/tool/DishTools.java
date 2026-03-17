package com.itxiaole.letaste.tool;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.itxiaole.letaste.mapper.DishMapper;
import com.itxiaole.letaste.pojo.Dish;
import com.itxiaole.letaste.pojo.query.DishQuery;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Slf4j
public class DishTools {

    @Autowired
    DishMapper dishMapper;

    @Tool(description = "查询所有菜品信息")
    public List<Dish> queryDish(){
        log.info("AI查询菜品数据");
        LambdaQueryWrapper<Dish> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Dish::getScore);
        List<Dish> dishes = dishMapper.selectList(wrapper);
        return dishes;
    }
}
