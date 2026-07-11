<%--
  Created by IntelliJ IDEA.
  User: Yurner
  Date: 2026/7/10
  Time: 4:22
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<nav class="fixed top-0 left-0 right-0 bg-white/80 backdrop-blur-md border-b border-gray-200 z-50">
    <div class="max-w-6xl mx-auto px-4">
        <div class="flex items-center justify-between h-16">
            <div class="flex items-center space-x-8">
                <div class="flex items-center space-x-2">
                    <div
                            class="w-8 h-8 bg-black text-white rounded-full flex items-center justify-center font-bold">
                        T</div>
                    <span class="text-xl font-bold"></span>
                </div>
                <div class="hidden md:flex space-x-6">
                    <a href="/tproject/index.html" class="text-gray-600 hover:text-black transition-colors">首页</a>
                    <a href="/tproject/explore.jsp" class="text-gray-600 hover:text-black transition-colors">探索</a>
                    <c:if test="${not empty userLogin}">
                        <a href="/tproject/notifications.jsp" class="text-gray-600 hover:text-black transition-colors">通知</a>
                        <a href="/tproject/messages.jsp" class="text-gray-600 hover:text-black transition-colors">消息</a>
                        <a href="/tproject/profile.jsp" class="text-gray-600 hover:text-black transition-colors">个人资料</a>
                    </c:if>
                </div>
            </div>
            <div class="flex items-center space-x-4">
                <div class="relative">
                    <input type="text" placeholder="搜索..."
                           class="w-64 px-4 py-2 bg-gray-100 rounded-full focus:outline-none focus:ring-2 focus:ring-blue-500">
                    <i class="fas fa-search absolute right-3 top-1/2 transform -translate-y-1/2 text-gray-500"></i>
                </div>
                <c:if test="${not empty userLogin}">
                    <a href="/tproject/user/logout"
                       class="bg-black text-white px-6 py-2 rounded-full hover:bg-gray-800 transition-colors">
                        注销
                    </a>
                </c:if>
                <c:if test="${empty userLogin}">
                    <a href="/tproject/login.jsp"
                       class="bg-black text-white px-6 py-2 rounded-full hover:bg-gray-800 transition-colors">
                        登录
                    </a>
                    <a href="/tproject/register.jsp"
                       class="bg-gray-100 text-gray-900 px-6 py-2 rounded-full hover:bg-gray-200 transition-colors">
                        注册
                    </a>
                </c:if>
                <a href="/tproject/profile.jsp" class="w-8 h-8 bg-gray-300 rounded-full"></a>
                <span>
                    ${userLogin.username}
                </span>
            </div>
        </div>
    </div>
</nav>
