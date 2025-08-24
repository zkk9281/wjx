package com.tduck.cloud.account.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @description : 登录用户VO
 **/
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginUserVO {
    /**
     * 头像
     */
    private String avatar;
    /**
     * 性别
     */
    private String name;

    /**
     * token
     */
    private String token;

    private boolean isAdmin;
}
