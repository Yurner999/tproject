package org.yurner.tproject.controller.user;

import cn.hutool.db.Session;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.yurner.tproject.entity.UserEntity;
import org.yurner.tproject.service.impl.UserServiceImpl;
import org.yurner.tproject.utils.CaptchaUtil;
import org.yurner.tproject.utils.JspPageUtils;

import java.io.IOException;

/**
 * @author Yurner
 */
@WebServlet("/user/login")
public class UserLoginController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("user login");

        // 验证验证码
        String captcha = req.getParameter("captcha");
        String sessionCaptcha = (String) req.getSession().getAttribute("captcha");
        if (!CaptchaUtil.verify(captcha, sessionCaptcha)) {
            JspPageUtils.gotoPage(req, resp, "验证码错误", "/login.jsp");
            // 用完清除验证码
            req.getSession().removeAttribute("captcha");
            return;
        }


        //获取表单数据
        String usernameOrEmail = req.getParameter("email");
        String password = req.getParameter("password");

        //调用登陆
        UserServiceImpl userService = new UserServiceImpl();
        UserEntity userLogin = userService.login(usernameOrEmail, password);

        //判断是否存在用户
        if (userLogin != null) {
            HttpSession session = req.getSession();
            session.setAttribute("userLogin", userLogin);
            resp.sendRedirect("/tproject/index.jsp");
        } else {
            JspPageUtils.gotoPage(req, resp, "用户名或密码错误", "/login.jsp");
        }
    }
}
