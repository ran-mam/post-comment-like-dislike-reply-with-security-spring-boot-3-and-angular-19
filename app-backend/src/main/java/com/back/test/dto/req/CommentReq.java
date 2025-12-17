package com.back.test.dto.req;

import com.back.test.entities.Product;
import com.back.test.entities.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class CommentReq {
    private Long id;
    private String content;
    private Product product;
    private User user;
}
