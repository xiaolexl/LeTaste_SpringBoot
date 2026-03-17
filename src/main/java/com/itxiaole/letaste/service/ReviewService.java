package com.itxiaole.letaste.service;

import com.itxiaole.letaste.pojo.Review;
import com.itxiaole.letaste.pojo.vo.ReviewVO;

import java.util.List;

public interface ReviewService {
    void add(Review review);
    List<ReviewVO> list(Long dishId);
    void delete(Long id);
    void like(Review review);
}
