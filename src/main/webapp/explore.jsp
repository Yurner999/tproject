<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>探索 - Z时代</title>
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
        <div class="grid grid-cols-1 lg:grid-cols-3 gap-8">
            <!-- 左侧边栏 -->
            <div class="hidden lg:block">
                <div class="sticky top-24">
                    <div class="bg-gray-50 rounded-2xl p-6 mb-6">
                        <h3 class="text-xl font-bold mb-4">热门分类</h3>
                        <div class="space-y-3">
                            <div class="hover-bg p-2 rounded-lg cursor-pointer">
                                <p class="font-medium">Python</p>
                                <p class="text-sm text-gray-600">15.1 活跃话题</p>
                            </div>
                            <div class="hover-bg p-2 rounded-lg cursor-pointer">
                                <p class="font-medium">Java</p>
                                <p class="text-sm text-gray-600">12.3K 活跃话题</p>
                            </div>
                            <div class="hover-bg p-2 rounded-lg cursor-pointer">
                                <p class="font-medium">C++</p>
                                <p class="text-sm text-gray-600">8.7K 活跃话题</p>
                            </div>
                        </div>
                    </div>
                </div>
            </div>

            <!-- 中间主要内容 -->
            <div class="lg:col-span-2">
                <div class="bg-white rounded-2xl custom-shadow p-6">
                    <h2 class="text-2xl font-bold mb-6">热门探索</h2>
                    <div class="space-y-4">
                        <div class="hover-bg p-4 rounded-lg">
                            <h3 class="font-medium text-lg">#AI设计工具</h3>
                            <p class="text-sm text-gray-600">最新AI设计工具评测，提升效率300%！</p>
                            <p class="text-sm text-gray-600">1.2K 推文 · 2小时前</p>
                        </div>
                        <div class="hover-bg p-4 rounded-lg">
                            <h3 class="font-medium text-lg">#前端开发趋势</h3>
                            <p class="text-sm text-gray-600">2024前端框架对比，React还是Vue？</p>
                            <p class="text-sm text-gray-600">890 推文 · 4小时前</p>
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
            <a href="explore.html" class="text-gray-600 hover:text-black transition-colors">
                <i class="fas fa-search text-xl"></i>
            </a>
            <a href="notifications.jsp" class="text-gray-600 hover:text-black transition-colors">
                <i class="fas fa-bell text-xl"></i>
            </a>
            <a href="messages.jsp" class="text-gray-600 hover:text-black transition-colors">
                <i class="fas fa-envelope text-xl"></i>
            </a>
        </div>
    </div>
</body>
</html>