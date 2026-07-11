package org.yurner.tproject.controller.sys;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.yurner.tproject.entity.TweetEntity;
import org.yurner.tproject.service.impl.TweetServiceImpl;

import java.io.IOException;
import java.util.List;

/**
 * 首页控制器
 */
@WebServlet("/index.html")
public class IndexController extends HttpServlet {
    /**
     * 推文服务
     */
    private TweetServiceImpl tweetService = new TweetServiceImpl();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //查询所有推文数据
        List<TweetEntity> tweets =tweetService.getTweets();
        // 转发到首页页面
        req.setAttribute("tweets", tweets);
        req.getRequestDispatcher("/WEB-INF/index.jsp").forward(req, resp);
    }
}
