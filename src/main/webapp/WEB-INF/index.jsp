<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="zh-CN">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Tblog，记录每一件事</title>
    <script src="/tproject/lib/tailwindcss.3.4.16.js"></script>
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    <style>
        .custom-shadow {
            box-shadow: 0 1px 3px 0 rgba(0, 0, 0, 0.1), 0 1px 2px 0 rgba(0, 0, 0, 0.06);
        }

        .hover-bg {
            transition: background-color 0.2s ease;
        }

        .hover-bg:hover {
            background-color: rgba(15, 20, 25, 0.1);
        }

        .tweet-card {
            transition: all 0.2s ease;
        }

        .tweet-card:hover {
            background-color: rgba(0, 0, 0, 0.03);
        }

        .image-preview-grid {
            display: grid;
            grid-template-columns: repeat(3, 1fr);
            gap: 8px;
        }

        .image-preview-item {
            position: relative;
            aspect-ratio: 1;
            border-radius: 12px;
            overflow: hidden;
        }

        .image-preview-item img {
            width: 100%;
            height: 100%;
            object-fit: cover;
        }

        .image-preview-item .remove-btn {
            position: absolute;
            top: 4px;
            right: 4px;
            width: 24px;
            height: 24px;
            background-color: rgba(0, 0, 0, 0.6);
            border-radius: 50%;
            display: flex;
            align-items: center;
            justify-content: center;
            cursor: pointer;
            opacity: 0;
            transition: opacity 0.2s;
        }

        .image-preview-item:hover .remove-btn {
            opacity: 1;
        }

        .image-preview-item.single {
            grid-column: span 3;
        }

        .image-preview-item.double {
            grid-column: span 1;
        }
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
                    <h3 class="text-xl font-bold mb-4">热门话题</h3>
                    <div class="space-y-3">
                        <div class="hover-bg p-2 rounded-lg cursor-pointer">
                            <p class="text-sm text-gray-600">科技 · 热门</p>
                            <p class="font-medium">#人工智能发展</p>
                            <p class="text-sm text-gray-600">48.2K推文</p>
                        </div>
                        <div class="hover-bg p-2 rounded-lg cursor-pointer">
                            <p class="text-sm text-gray-600">体育 · 热门</p>
                            <p class="font-medium">#世界杯</p>
                            <p class="text-sm text-gray-600">156K推文</p>
                        </div>
                        <div class="hover-bg p-2 rounded-lg cursor-pointer">
                            <p class="text-sm text-gray-600">娱乐 · 热门</p>
                            <p class="font-medium">#新电影上映</p>
                            <p class="text-sm text-gray-600">32.1K 推文</p>
                        </div>
                    </div>
                </div>

                <div class="bg-gray-50 rounded-2xl p-6">
                    <h3 class="text-xl font-bold mb-4">推荐关注</h3>
                    <div class="space-y-3">
                        <div class="flex items-center justify-between">
                            <div class="flex items-center space-x-3">
                                <div class="w-10 h-10 bg-gradient-to-r from-blue-500 to-purple-500 rounded-full"></div>
                                <div>
                                    <p class="font-medium">科技新闻</p>
                                    <p class="text-sm text-gray-600">@tech_news</p>
                                </div>
                            </div>
                            <button class="bg-black text-white px-4 py-1 rounded-full text-sm hover:bg-gray-800 transition-colors">关注</button>
                        </div>
                        <div class="flex items-center justify-between">
                            <div class="flex items-center space-x-3">
                                <div class="w-10 h-10 bg-gradient-to-r from-green-500 to-teal-500 rounded-full"></div>
                                <div>
                                    <p class="font-medium">设计师小王</p>
                                    <p class="text-sm text-gray-600">@designer_wang</p>
                                </div>
                            </div>
                            <button class="bg-black text-white px-4 py-1 rounded-full text-sm hover:bg-gray-800 transition-colors">关注</button>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <!-- 中间主要内容 -->
        <div class="lg:col-span-2">
            <!-- 发推区域 -->
            <div class="bg-white rounded-2xl custom-shadow mb-6 p-6">
                <form id="tweetForm" action="/tproject/tweet/post" method="POST" enctype="multipart/form-data">
                    <div class="flex space-x-4">
                        <div class="w-12 h-12 bg-gradient-to-r from-blue-500 to-purple-500 rounded-full flex-shrink-0"></div>
                        <div class="flex-1">
                            <textarea id="tweetContent" name="content" placeholder="今天要干什么？" class="w-full h-24 resize-none border-none outline-none text-xl placeholder-gray-500"></textarea>

                            <!-- 图片预览区域 -->
                            <div id="imagePreviewContainer" class="image-preview-grid mt-3 hidden"></div>

                            <div class="flex items-center justify-between mt-4 pt-3 border-t border-gray-100">
                                <div class="flex space-x-4">
                                    <label class="cursor-pointer text-blue-500 hover:bg-blue-50 p-2 rounded-full transition-colors">
                                        <i class="fas fa-image"></i>
                                        <input type="file" id="imageInput" name="images" accept="image/*" multiple class="hidden">
                                    </label>
                                    <button type="button" class="text-blue-500 hover:bg-blue-50 p-2 rounded-full transition-colors">
                                        <i class="fas fa-video"></i>
                                    </button>
                                    <button type="button" class="text-blue-500 hover:bg-blue-50 p-2 rounded-full transition-colors">
                                        <i class="fas fa-poll"></i>
                                    </button>
                                    <button type="button" class="text-blue-500 hover:bg-blue-50 p-2 rounded-full transition-colors">
                                        <i class="fas fa-calendar"></i>
                                    </button>
                                </div>
                                <c:if test="${empty userLogin}">
                                    <button type="button" onclick="alert('请先登录')" class="bg-black text-white px-6 py-2 rounded-full hover:bg-gray-800 transition-colors">发推</button>
                                </c:if>
                                <c:if test="${not empty userLogin}">
                                    <button type="submit" class="bg-black text-white px-6 py-2 rounded-full hover:bg-gray-800 transition-colors">发推</button>
                                </c:if>
                            </div>
                        </div>
                    </div>
                </form>
            </div>

            <!-- 推文流 -->
            <div class="space-y-6">
                <!-- 推文卡片 -->
                <c:forEach var="t" items="${tweets}">
                    <div class="bg-white rounded-2xl custom-shadow p-6 tweet-card">
                        <div class="flex space-x-4">
                            <div class="w-12 h-12 bg-gradient-to-r from-red-500 to-pink-500 rounded-full flex-shrink-0"></div>
                            <div class="flex-1">
                                <div class="flex items-center space-x-2 mb-2">
                                    <h3 class="font-bold">${t.username}</h3>
                                    <span class="text-blue-500"><i class="fas fa-check-circle"></i></span>
                                    <span class="text-gray-500">@${t.username}</span>
                                    <span class="text-gray-500">·</span>
                                    <span class="text-gray-500">${t.createdAt}</span>
                                </div>
                                <p class="text-gray-900 mb-4">${t.content}</p>
                                <div class="mb-4">
                                    <!--  -->
                                    <c:if test="${not empty t.mediaUrls and t.mediaUrls.trim() ne ''}">
                                        <div class="mb-4 grid grid-cols-2 gap-2">
                                            <c:set var="mediaUrlList" value="${fn:split(t.mediaUrls, ',')}" />
                                            <c:forEach var="mediaUrl" items="${mediaUrlList}">
                                                <img src="/tproject${mediaUrl.trim()}" alt="推文图片" class="w-full h-32 object-cover rounded-xl">
                                            </c:forEach>
                                        </div>
                                    </c:if>
                                </div>
                                <div class="flex items-center justify-between text-gray-500">
                                    <button onclick="toggleComments(${t.id})" class="flex items-center space-x-2 hover:text-blue-500 transition-colors">
                                        <i class="far fa-comment"></i>
                                        <span id="commentCount_${t.id}">${t.commentCount}</span>
                                    </button>
                                    <button class="flex items-center space-x-2 hover:text-green-500 transition-colors">
                                        <i class="fas fa-retweet"></i>
                                        <span>${t.retweetCount}</span>
                                    </button>
                                    <button onclick="sendLikeReq(${t.id})" class="flex items-center space-x-2 hover:text-red-500 transition-colors">
                                        <i class="far fa-heart"></i>
                                        <span id="likesCount_${t.id}">${t.likesCount}</span>
                                    </button>
                                    <button class="flex items-center space-x-2 hover:text-blue-500 transition-colors">
                                        <i class="fas fa-share"></i>
                                    </button>
                                </div>

                                <!-- 评论列表区域 -->
                                <div id="commentsSection_${t.id}" class="hidden mt-4 pt-4 border-t border-gray-100">
                                    <div id="commentsList_${t.id}" class="space-y-4">
                                        <!-- 示例评论1 -->
<%--                                        <div class="flex space-x-3 comment-item">--%>
<%--                                            <div class="w-10 h-10 bg-gradient-to-r from-green-500 to-teal-500 rounded-full flex-shrink-0"></div>--%>
<%--                                            <div class="flex-1">--%>
<%--                                                <div class="flex items-center space-x-2">--%>
<%--                                                    <span class="font-bold">科技爱好者</span>--%>
<%--                                                    <span class="text-gray-500 text-sm">2026-07-11 10:30</span>--%>
<%--                                                </div>--%>
<%--                                                <p class="text-gray-800 mt-1">这个观点很赞同！现在的发展趋势确实如此。</p>--%>
<%--                                                <div class="flex items-center space-x-4 mt-2 text-gray-500 text-sm">--%>
<%--                                                    <button class="hover:text-blue-500 transition-colors">--%>
<%--                                                        <i class="far fa-comment"></i> 回复--%>
<%--                                                    </button>--%>
<%--                                                    <button class="hover:text-red-500 transition-colors">--%>
<%--                                                        <i class="far fa-heart"></i> 12--%>
<%--                                                    </button>--%>
<%--                                                </div>--%>
<%--                                            </div>--%>
<%--                                        </div>--%>
                                    </div>
                                </div>

                                <!-- 评论输入框区域 -->
                                <div id="commentInputSection_${t.id}" class="hidden mt-4 pt-4 border-t border-gray-100">
                                    <input type="hidden" id="replyToCommentId_${t.id}" value="0">
                                    <div class="flex space-x-3">
                                        <div class="w-10 h-10 bg-gradient-to-r from-blue-500 to-purple-500 rounded-full flex-shrink-0"></div>
                                        <div class="flex-1">
                                            <input type="text" id="commentInput_${t.id}" placeholder="发表评论..." 
                                                   class="w-full px-4 py-2 border border-gray-200 rounded-full focus:outline-none focus:border-blue-500 focus:ring-1 focus:ring-blue-500">
                                            <div class="flex justify-end mt-2">
                                                <button onclick="submitComment(${t.id})" 
                                                        class="bg-blue-500 text-white px-4 py-2 rounded-full text-sm hover:bg-blue-600 transition-colors">
                                                    发布评论
                                                </button>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </div>
    </div>
</div>

<script src="https://unpkg.com/axios/dist/axios.min.js"></script>
<script src="/tproject/lib/index.js"></script>

<!-- 底部移动端导航 -->
<div class="fixed bottom-0 left-0 right-0 bg-white border-t border-gray-200 lg:hidden">
    <div class="flex items-center justify-around py-3">
        <a href="#" class="text-gray-600 hover:text-black transition-colors">
            <i class="fas fa-home text-xl"></i>
        </a>
        <a href="#" class="text-gray-600 hover:text-black transition-colors">
            <i class="fas fa-search text-xl"></i>
        </a>
        <a href="#" class="text-gray-600 hover:text-black transition-colors">
            <i class="fas fa-bell text-xl"></i>
        </a>
        <a href="#" class="text-gray-600 hover:text-black transition-colors">
            <i class="fas fa-envelope text-xl"></i>
        </a>
    </div>
</div>
</body>

</html>
