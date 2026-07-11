<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>消息 - Z时代</title>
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
                <h2 class="text-2xl font-bold mb-6">消息</h2>
                <div class="space-y-4">
                    <div class="hover-bg p-4 rounded-lg flex items-center space-x-4">
                        <div class="w-8 h-8 bg-gray-300 rounded-full"></div>
                        <div class="flex-1">
                            <div class="flex justify-between items-center">
                                <p class="font-medium">用户@设计小助手</p>
                                <p class="text-sm text-gray-600">10:30</p>
                            </div>
                            <p class="text-sm text-gray-600">"关于设计稿的修改意见已发送，麻烦查收~"</p>
                        </div>
                    </div>
                    <div class="hover-bg p-4 rounded-lg flex items-center space-x-4">
                        <div class="w-8 h-8 bg-gray-300 rounded-full"></div>
                        <div class="flex-1">
                            <div class="flex justify-between items-center">
                                <p class="font-medium">用户@科技前沿</p>
                                <p class="text-sm text-gray-600">昨天</p>
                            </div>
                            <p class="text-sm text-gray-600">"最新AI工具推荐，可能对你有帮助！"</p>
                        </div>
                    </div>
                    <div class="hover-bg p-4 rounded-lg flex items-center space-x-4">
                        <div class="w-8 h-8 bg-gray-300 rounded-full"></div>
                        <div class="flex-1">
                            <div class="flex justify-between items-center">
                                <p class="font-medium">用户@前端社区</p>
                                <p class="text-sm text-gray-600">3天前</p>
                            </div>
                            <p class="text-sm text-gray-600">"本周技术分享会报名通道已开启~"</p>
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
            <a href="notifications.jsp" class="text-gray-600 hover:text-black transition-colors">
                <i class="fas fa-bell text-xl"></i>
            </a>
            <a href="messages.html" class="text-gray-600 hover:text-black transition-colors">
                <i class="fas fa-envelope text-xl"></i>
            </a>
        </div>
    </div>
</body>
</html>