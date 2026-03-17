package com.itxiaole.letaste.controller;

import com.itxiaole.letaste.context.BaseContext;
import com.itxiaole.letaste.pojo.Result;
import com.itxiaole.letaste.pojo.Review;
import com.itxiaole.letaste.pojo.vo.ReviewVO;
import com.itxiaole.letaste.service.ReviewService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("api/review")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @PostMapping("/add")
    public Result add(@RequestBody Review review){
        log.info("用户:{}添加评论:{}", BaseContext.getCurrentId(),review);
        reviewService.add(review);
        return Result.success();
    }

    @GetMapping("/list/{dishId}")
    public Result<List<ReviewVO>> list(@PathVariable Long dishId){
        log.info("用户:{}查询所有评论",BaseContext.getCurrentId());
        List<ReviewVO> list = reviewService.list(dishId);
        return Result.success(list);
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Long id){
        log.info("用户:{}删除评论:{}",BaseContext.getCurrentId(),id);
        reviewService.delete(id);
        return Result.success();
    }

    @PutMapping("/like")
    public Result like(@RequestBody Review review){
        log.info("用户:{}点赞评论:{}",BaseContext.getCurrentId(),review);
        reviewService.like(review);
        return Result.success();
    }

}
