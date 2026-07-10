<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>登录 - Tblog</title>
<%--   以后金标准：
    1. 页面所有资源都使用： /项目名/静态资源路径  引用资源
    2. 服务器端，转发还是重定向都ok
 --%>
    <script src="/tproject/lib/tailwindcss.3.4.16.js"></script>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    <script>
        // 刷新验证码，通过修改url地址实现，不刷新页面
        function refreshCaptcha() {
            document.getElementById('captcha-img').src = '/tproject/sys/captcha?' + new Date().getTime();
        }
    </script>
    <style>
        .custom-shadow { box-shadow: 0 1px 3px 0 rgba(0, 0, 0, 0.1), 0 1px 2px 0 rgba(0, 0, 0, 0.06); }
    </style>
</head>
<body class="bg-gray-50 text-gray-900">
    <!-- 顶部导航 -->
    <nav class="bg-white border-b border-gray-200 sticky top-0 z-50">
        <div class="max-w-6xl mx-auto px-4">
            <div class="flex items-center justify-between h-16">
                <div class="flex items-center space-x-2">
                    <div class="w-8 h-8 bg-black text-white rounded-full flex items-center justify-center font-bold">T</div>
                    <span class="text-xl font-bold">博客</span>
                </div>
            </div>
        </div>
    </nav>

    <!-- 登录表单 -->
    <div class="max-w-md mx-auto px-4 pt-16">
        <div class="bg-white custom-shadow p-6 rounded-2xl">
            <h2 class="text-2xl font-bold mb-6 text-center">登录</h2>
            <form class="space-y-4" action="/tproject/user/login" method="post">
                <div>
                    <span style="color: red">
                        ${msg}
                    </span>
                    <%
                    request.removeAttribute("msg");
                    %>
                </div>
                <div>
                    <label for="email" class="block text-sm font-medium text-gray-700">邮箱或用户名</label>
                    <input type="text" id="email" name="email" 
                           class="mt-1 block w-full px-4 py-2 border border-gray-300 rounded-md shadow-sm placeholder-gray-400 focus:outline-none focus:ring-blue-500 focus:border-blue-500">
                </div>
                <div>
                    <label for="password" class="block text-sm font-medium text-gray-700">密码</label>
                    <input type="password" id="password" name="password"
                           class="mt-1 block w-full px-4 py-2 border border-gray-300 rounded-md shadow-sm placeholder-gray-400 focus:outline-none focus:ring-blue-500 focus:border-blue-500">
                </div>
                <div>
                    <label for="captcha" class="block text-sm font-medium text-gray-700">验证码</label>
                    <div class="flex space-x-3 mt-1">
                        <input type="text" id="captcha" name="captcha" maxlength="4"
                               class="block w-32 px-4 py-2 border border-gray-300 rounded-md shadow-sm placeholder-gray-400 focus:outline-none focus:ring-blue-500 focus:border-blue-500">
                        <img id="captcha-img" src="/tproject/sys/captcha" alt="验证码" onclick="refreshCaptcha()"
                             class="h-10 w-28 border border-gray-300 rounded-md cursor-pointer hover:opacity-80 transition-opacity">
                    </div>
                </div>
                <button type="submit" class="w-full bg-black text-white px-6 py-2 rounded-full hover:bg-gray-800 transition-colors">登录</button>
                <p class="text-center text-sm text-gray-600">还没有账号？<a href="/tproject/register.jsp" class="text-blue-500 hover:underline">立即注册</a></p>
            </form>
        </div>
    </div>
</body>
</html>