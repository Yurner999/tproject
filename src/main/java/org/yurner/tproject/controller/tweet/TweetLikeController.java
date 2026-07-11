package org.yurner.tproject.controller.tweet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.yurner.tproject.entity.UserEntity;
import org.yurner.tproject.service.TweetService;
import org.yurner.tproject.service.impl.TweetServiceImpl;
import org.yurner.tproject.utils.UserUtils;

import java.io.IOException;
import java.sql.SQLException;

/**
 * 推文点赞
 */
@WebServlet("/tweet/like")
public class TweetLikeController extends HttpServlet {
    private TweetServiceImpl tweetService = new TweetServiceImpl();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取前端数据
        String tweetId = req.getParameter("tweet_id");
        //获取当前登录用户
        UserEntity loginUser = UserUtils.getLoginUser(req);
        if (loginUser != null) {
            try {
                String userId = loginUser.getId();
                //调用业务
                Integer count = tweetService.likeTweet(tweetId, userId);
                resp.setContentType("text/html;charset=UTF-8");
                resp.getWriter().write(count.toString());
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }else {
            resp.setContentType("text/html;charset=UTF-8");
            resp.getWriter().write("未登录");
        }
    }
}
