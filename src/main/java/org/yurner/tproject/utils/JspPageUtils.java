package org.yurner.tproject.utils;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * JSP工具类
 */
public class JspPageUtils {
    /**
     * 跳转方法,去指定页面
     */
    public static void gotoPage(HttpServletRequest request,
                                     HttpServletResponse response,
                                     String msg,
                                     String url) throws ServletException, IOException {
        request.setAttribute("msg", msg);
        request.getRequestDispatcher(url).forward(request, response);
    }
}
