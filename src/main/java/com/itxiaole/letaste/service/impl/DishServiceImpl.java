package com.itxiaole.letaste.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.itxiaole.letaste.mapper.DishMapper;
import com.itxiaole.letaste.mapper.ReviewMapper;
import com.itxiaole.letaste.pojo.Dish;
import com.itxiaole.letaste.pojo.Review;
import com.itxiaole.letaste.service.DishService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class DishServiceImpl implements DishService {

    @Autowired
    private DishMapper dishMapper;

    @Autowired
    private ReviewMapper reviewMapper;

    @Override
    public List<Dish> list() {
        LambdaQueryWrapper<Dish> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByDesc(Dish::getScore); // 按评分降序排序
        List<Dish> dishes = dishMapper.selectList(wrapper);
        return dishes;
    }

    @Override
    public List<Dish> list2() {
        LambdaQueryWrapper<Dish> wrapper = new LambdaQueryWrapper<>();
        wrapper.orderByAsc(Dish::getScore); // 按评分升序排序
        List<Dish> dishes = dishMapper.selectList(wrapper);
        return dishes;
    }

    @Override
    public void add(Dish dish) {
        dish.setCreateTime(LocalDateTime.now());
        dish.setUpdateTime(LocalDateTime.now());
        dishMapper.insert(dish);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        //删除菜品评论
        reviewMapper.delete(new LambdaQueryWrapper<Review>().eq(Review::getDishId, id));
        //删除菜品
        dishMapper.deleteById(id);
    }
}
