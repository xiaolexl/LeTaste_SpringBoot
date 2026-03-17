package com.itxiaole.letaste.service;

import com.itxiaole.letaste.pojo.Dish;

import java.util.List;

public interface DishService {
    List<Dish> list();
    void add(Dish dish);
    void delete(Long id);
    List<Dish> list2();
}
