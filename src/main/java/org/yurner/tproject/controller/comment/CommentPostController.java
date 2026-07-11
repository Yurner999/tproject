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
import org.yurner.tproject.utils.UserUtils;

import java.io.IOException;

/**
 * 推文回复
 */
@WebServlet("/comment/post")
public class CommentPostController extends HttpServlet {
    private CommentServiceImpl commentService = new CommentServiceImpl();
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //获取前端数据
        String tweetId = req.getParameter("tweet_id");
        String content = req.getParameter("content");
        String parentCommentId = req.getParameter("parent_comment_id");

        //判断是否登录
        if (UserUtils.getLoginUser(req) == null){
            resp.setContentType("text/html;charset=UTF-8");
            resp.getWriter().write("未登录");
            return;
        }

        String userId = UserUtils.getLoginUser(req).getId();

        try {
            //封装数据
            CommentsEntity commentsEntity = new CommentsEntity();
            commentsEntity.setContent(content);
            commentsEntity.setTweetId(Long.valueOf(tweetId));
            commentsEntity.setUserId(Long.valueOf(userId));
            if (parentCommentId != null && !"".equals(parentCommentId)){
                commentsEntity.setParentCommentId(Long.valueOf(parentCommentId));
            }


            //调用业务层
            commentService.save(commentsEntity);

            //响应给前端
            Resp respBean = new Resp();
            respBean.setCode(0);
            respBean.setMessage("回复成功");
            resp.setContentType("application/json;charset=UTF-8");
            resp.getWriter().write(JSONUtil.toJsonStr(respBean));

        }catch (Exception e) {
            //数据不正确
            Resp respBean = new Resp();
            respBean.setCode(200);
            respBean.setMessage("回复失败");
            resp.setContentType("application/json;charset=UTF-8");
            resp.getWriter().write(JSONUtil.toJsonStr(respBean));
        }


    }
}
