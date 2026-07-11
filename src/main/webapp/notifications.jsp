<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>通知 - T</title>
        <script src="lib/tailwindcss.3.4.16.js"></script>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    <style>
        .custom-shadow { box-shadow: 0 1px 3px 0 rgba(0, 0, 0, 0.1), 0 1px 2px 0 rgba(0, 0, 0, 0.06); }
        .hover-bg { transition: background-color 0.2s ease; }
        .hover-bg:hover { background-color: rgba(15, 20, 25, 0.1); }
    </style>
</head>
<body class="bg-white text-gray-900 font-sans">
    <!-- 顶部导航 -->
    <jsp:include page="/WEB-INF/navbar.jsp"/>

    <!-- 主要内容区域 -->
    <div class="max-w-6xl mx-auto px-4 pt-20">
        <div class="lg:ml-32">
            <div class="bg-white rounded-2xl custom-shadow p-6">
                <h2 class="text-2xl font-bold mb-6">通知</h2>
                <div class="space-y-4">
                    <div class="hover-bg p-4 rounded-lg flex items-center space-x-4">
                        <div class="w-8 h-8 bg-gray-300 rounded-full"></div>
                        <div class="flex-1">
                            <p class="font-medium">用户@前端小能手 赞了你的推文</p>
                            <p class="text-sm text-gray-600">"2024前端趋势分析" · 30分钟前</p>
                        </div>
                    </div>
                    <div class="hover-bg p-4 rounded-lg flex items-center space-x-4">
                        <div class="w-8 h-8 bg-gray-300 rounded-full"></div>
                        <div class="flex-1">
                            <p class="font-medium">用户@设计达人 关注了你</p>
                            <p class="text-sm text-gray-600">现在查看他的个人资料 · 1小时前</p>
                        </div>
                    </div>
                    <div class="hover-bg p-4 rounded-lg flex items-center space-x-4">
                        <div class="w-8 h-8 bg-gray-300 rounded-full"></div>
                        <div class="flex-1">
                            <p class="font-medium">用户@科技观察者 在推文中提到了你</p>
                            <p class="text-sm text-gray-600">"@Z时代用户 这个AI工具你用过吗？" · 2小时前</p>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- 底部移动端导航 -->
    <div class="fixed bottom-0 left-0 right-0 bg-white border-t border-gray-200 lg:hidden">
        <div class="flex items-center justify-around py-3">
            <a href="WEB-INF/index.jsp" class="text-gray-600 hover:text-black transition-colors">
                <i class="fas fa-home text-xl"></i>
            </a>
            <a href="explore.jsp" class="text-gray-600 hover:text-black transition-colors">
                <i class="fas fa-search text-xl"></i>
            </a>
            <a href="notifications.html" class="text-gray-600 hover:text-black transition-colors">
                <i class="fas fa-bell text-xl"></i>
            </a>
            <a href="messages.jsp" class="text-gray-600 hover:text-black transition-colors">
                <i class="fas fa-envelope text-xl"></i>
            </a>
        </div>
    </div>
</body>
</html>