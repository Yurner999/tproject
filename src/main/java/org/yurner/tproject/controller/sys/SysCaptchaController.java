package org.yurner.tproject.controller.sys;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.yurner.tproject.utils.CaptchaUtils;

import java.io.IOException;

/**
 * 验证码生成控制器
 */
@WebServlet("/sys/captcha")
public class SysCaptchaController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 设置响应类型
        response.setContentType("image/png");
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);

        // 生成验证码
        String code = CaptchaUtils.generateCode();

        // 将验证码存入session
        HttpSession session = request.getSession();
        session.setAttribute("captcha", code);

        // 生成图片并输出
        CaptchaUtils.generateImage(code, response.getOutputStream());
    }
}
