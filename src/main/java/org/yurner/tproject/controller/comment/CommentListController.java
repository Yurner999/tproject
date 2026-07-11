package org.yurner.tproject.controller.comment;


import cn.hutool.json.JSONUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.yurner.tproject.commen.Resp;
import org.yurner.tproject.entity.CommentsEntity;
import org.yurner.tproject.service.impl.CommentServiceImpl;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/comment/list")
public class CommentListController extends HttpServlet {

    private CommentServiceImpl commentService = new CommentServiceImpl();
    /**
     *只获取doget
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取数据
        String tweetId = req.getParameter("tweet_id");

        //查询回复列表
        List<CommentsEntity> commentEntity = commentService.getCommentsByTweetId(tweetId);

        //JSon封装数据
        Resp respJson = new Resp();
        respJson.setCode(0);
        respJson.setMessage("成功");
        respJson.setData(commentEntity);
        //转JSON字符串
        String jsonStr = JSONUtil.toJsonStr(respJson);

        resp.setContentType("application/json;charset=UTF-8");
        resp.getWriter().write(jsonStr);
    }
}

