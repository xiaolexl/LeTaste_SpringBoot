package com.itxiaole.letaste.controller;

import com.itxiaole.letaste.annotation.RequireRole;
import com.itxiaole.letaste.context.BaseContext;
import com.itxiaole.letaste.pojo.Dish;
import com.itxiaole.letaste.pojo.Result;
import com.itxiaole.letaste.service.DishService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("api/dish")
public class DishController {

    @Autowired
    private DishService dishService;

    @GetMapping("/list")
    public Result<List<Dish>> list(){
        log.info("用户id:{} 查询所有菜品",BaseContext.getCurrentId());
        List<Dish> list = dishService.list();
        return Result.success(list);
    }

    @GetMapping("/list2")
    public Result<List<Dish>> list2(){
        log.info("用户id:{} 倒叙查询所有菜品",BaseContext.getCurrentId());
        List<Dish> list = dishService.list2();
        return Result.success(list);
    }

    @PostMapping("/add")
    @RequireRole("admin") // 只有管理员可以添加菜品
    public Result add(@RequestBody Dish dish){
        log.info("用户id:{}, 角色:{} 添加菜品:{}", BaseContext.getCurrentId(), BaseContext.getCurrentRole(), dish);
        dishService.add(dish);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    @RequireRole("admin") // 只有管理员可以删除菜品
    public Result delete(@PathVariable Long id){
        log.info("用户id:{}, 角色:{} 删除菜品:{}", BaseContext.getCurrentId(), BaseContext.getCurrentRole(), id);
        dishService.delete(id);
        return Result.success();
    }

}
