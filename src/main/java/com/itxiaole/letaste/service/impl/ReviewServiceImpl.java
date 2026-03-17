package com.itxiaole.letaste.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.itxiaole.letaste.context.BaseContext;
import com.itxiaole.letaste.exception.BusinessException;
import com.itxiaole.letaste.mapper.DishMapper;
import com.itxiaole.letaste.mapper.ReviewMapper;
import com.itxiaole.letaste.mapper.UserMapper;
import com.itxiaole.letaste.pojo.Dish;
import com.itxiaole.letaste.pojo.Review;
import com.itxiaole.letaste.pojo.User;
import com.itxiaole.letaste.pojo.vo.ReviewVO;
import com.itxiaole.letaste.service.ReviewService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Slf4j
public class ReviewServiceImpl implements ReviewService {

    @Autowired
    private ReviewMapper reviewMapper;
    @Autowired
    private DishMapper dishMapper;
    @Autowired
    private UserMapper userMapper;

    @Override
    public void add(Review review) {
        Long dishId = review.getDishId();
        if (dishMapper.selectById(dishId) == null) {
            log.warn("菜品不存在：{}", dishId);
            throw new RuntimeException("菜品不存在");
        }
        review.setCreateTime(LocalDateTime.now());
        review.setUpdateTime(LocalDateTime.now());
        reviewMapper.insert(review);
        // 更新菜品评分
        check(dishId);

    }

    @Override
    public List<ReviewVO> list(Long dishId) {
        List<Review> list = reviewMapper.selectList(new LambdaQueryWrapper<Review>().eq(Review::getDishId, dishId));
        List<ReviewVO> listVO = new ArrayList<>();
        for (Review r : list){
            ReviewVO reviewVO = new ReviewVO();
            BeanUtils.copyProperties(r, reviewVO);
            User user = userMapper.selectById(r.getUserId());
            reviewVO.setUsername(user.getUsername());
            listVO.add(reviewVO);
        }
        return listVO;
    }

    @Override
    public void delete(Long id) {
        Review review = reviewMapper.selectById(id);
        if(review == null){
            log.warn("评论不存在：{}", id);
            throw new BusinessException("评论不存在");
        }
        if(!BaseContext.getCurrentId().equals(review.getUserId())){
            log.warn("用户无权限删除该评论：{}", id);
            throw new BusinessException("用户无权限删除该评论");
        }
        reviewMapper.deleteById(id);
        // 更新菜品评分
        check(review.getDishId());

    }

    @Override
    public void like(Review review) {
        review = reviewMapper.selectById(review.getId());
        review.setLikeCount(review.getLikeCount() + 1);
        review.setUpdateTime(LocalDateTime.now());
        reviewMapper.updateById(review);
    }

    public void check(Long dishId){
        Integer count = 0;
        Integer rating = 0;
        List<Review> list = reviewMapper.selectList(new LambdaQueryWrapper<Review>().eq(Review::getDishId, dishId));
        for (Review r : list){
            count++;
            rating += r.getRating();
        }
        Dish dish = new Dish();
        dish.setId(dishId);
        dish.setScore(BigDecimal.valueOf(rating / (double) count));
        dishMapper.updateById(dish);
    }
}
