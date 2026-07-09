package org.yurner.tproject.controller;

import cn.hutool.db.Session;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.yurner.tproject.entity.UserEntity;
import org.yurner.tproject.service.impl.UserServiceImpl;

import java.io.IOException;
import java.net.URLEncoder;
import java.sql.SQLException;

/**
 * 用户注册控制
 */
@WebServlet("/user/register")
public class UserRegisterController extends HttpServlet {

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        doPost(request, response);
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        System.out.println("user register");

        // 获取表单数据
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirm-password");
        System.out.println("username: " + username+" password: "+password+" email: "+email);

        //校验数据
        if(username == null || username.trim().isEmpty()){
            gotoRegister(request, response, "用户名不能为空");
            return;
        }

        //使用正则表达式匹配邮箱
        String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
        if (!email.matches(emailRegex)) {
            gotoRegister(request, response, "邮箱格式不正确");
            return;
        }

        // 密码校验：必须6位以上且要字母数字混合
        String passwordRegex = "^(?=.*[a-zA-Z])(?=.*\\d)[a-zA-Z\\d]{6,}$";
        if (!password.matches(passwordRegex)) {
            gotoRegister(request, response, "密码必须6位以上且包含字母数字");
            return;
        }

        // 确认密码一致性校验
        if (!password.equals(confirmPassword)) {
            gotoRegister(request, response, "两次密码不一致！");
            return;
        }


        //保存数据到数据库,先封装到JavaBean中方便传参
        UserServiceImpl userService = new UserServiceImpl();
        UserEntity userEntity = new UserEntity();
        userEntity.setUsername(username);
        userEntity.setEmail(email);
        userEntity.setPassword(password);
        try {
            userService.register(userEntity);
            HttpSession session = request.getSession();
            session.setAttribute("msg", "注册成功");
            response.sendRedirect("/tproject/login.jsp?msg=");
        } catch (SQLException e) {
            gotoRegister(request, response, "用户名或邮箱已存在！");
        } catch (Exception e) {
            gotoRegister(request, response, "注册失败!");
        }
    }

    // 跳转回注册页面，并显示错误信息
    private static void gotoRegister(HttpServletRequest request, HttpServletResponse response, String msg) throws ServletException, IOException {
        request.setAttribute("msg", msg);
        request.getRequestDispatcher("/register.jsp").forward(request, response);
    }
}
