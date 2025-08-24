package com.tduck.cloud.api.web.controller;

import cn.hutool.core.util.StrUtil;
import cn.hutool.core.util.URLUtil;
import com.tduck.cloud.common.util.Result;
import lombok.AllArgsConstructor;
//import me.chanjar.weixin.common.bean.WxJsapiSignature;
//import me.chanjar.weixin.common.bean.WxOAuth2UserInfo;
//import me.chanjar.weixin.common.bean.oauth2.WxOAuth2AccessToken;
//import me.chanjar.weixin.common.error.WxErrorException;
//import me.chanjar.weixin.mp.api.WxMpService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.security.PermitAll;
import javax.validation.constraints.NotBlank;

/**
 * @description : 微信公众号网页
 **/
@AllArgsConstructor
@RestController
@RequestMapping("/wx/jsapi/")
public class WxJsApiController {
//    private final WxMpService wxService;


    /**
     * 用户授权url
     *
     * @return hcah
     */
    @GetMapping("/authorization/url")
    @PermitAll
    public Result getAuthorizationUrl(@RequestParam @NotBlank String url) {

        return Result.success();
    }


    /**
     * 根据code获取用户信息
     *
     * @param code
     * @return
     */
    @GetMapping("/authorization/user/info")
    @PermitAll
    public Result greetUser(@RequestParam @NotBlank String code) {

        return Result.success();
    }


    /**
     * 获取jsapi签名
     *
     * @param url 1
     * @return
     */
    @GetMapping("/signature")
    @PermitAll
    public Result getSignature(@RequestParam String url){
        return Result.success();
    }


}
