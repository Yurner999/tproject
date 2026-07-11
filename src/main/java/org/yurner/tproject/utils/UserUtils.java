package org.yurner.tproject.utils;

import jakarta.servlet.http.HttpServletRequest;
import org.yurner.tproject.entity.UserEntity;

/**
 * 用户工具类
 */
public class UserUtils {
    /**
     * 验证登录信息
     */
    public static UserEntity getLoginUser(HttpServletRequest req) {
        return (UserEntity)req.getSession().getAttribute("userLogin");
    }
}
