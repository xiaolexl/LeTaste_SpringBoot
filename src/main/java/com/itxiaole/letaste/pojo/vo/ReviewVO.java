package com.itxiaole.letaste.pojo.vo;

import com.itxiaole.letaste.pojo.Review;
import lombok.AllArgsConstructor;

public class ReviewVO extends Review {
    private String username;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
