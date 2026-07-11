package org.yurner.tproject.controller.tweet;

import cn.hutool.core.io.IoUtil;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.yurner.tproject.entity.UserEntity;
import org.yurner.tproject.service.impl.TweetServiceImpl;
import org.yurner.tproject.utils.JspPageUtils;
import org.yurner.tproject.utils.UserUtils;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

/**
 * 上传最大文件大小为1GB
 */
@MultipartConfig(maxFileSize=1024*1024*1024)
@WebServlet("/tweet/post")
public class TweetPostController extends HttpServlet {
    // 推文服务
    private TweetServiceImpl tweetService = new TweetServiceImpl();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        //验证登录
        UserEntity userLogin = UserUtils.getLoginUser(req);
        if (userLogin == null) {
            JspPageUtils.gotoPage(req, resp, "请先登录","/login.jsp");
            return;
        }

        // 获取 content
        String content = req.getParameter("content");

        // 获取表单数据
        Collection<Part> parts = req.getParts();

        List<String> urls = new ArrayList<>();
        // 遍历表单数据
        for (Part part : parts) {
            String name = part.getName();

            if ("images".equalsIgnoreCase(name) && part.getSize() > 0) {
                //获取图片名，并且防重复
                String fileName = part.getSubmittedFileName();
                fileName = UUID.randomUUID().toString()+"_"+fileName;

                // 获取上传的图片流
                InputStream inputStream = part.getInputStream();
                //获取实际路径
                ServletContext servletContext = req.getServletContext();
                // 网络路径
                String url = "/upload/" + fileName;
                //在磁盘中保存的路径
                String fileRealPath = servletContext.getRealPath(url);

                // 确保上传目录存在
                if (!Files.exists(Paths.get(servletContext.getRealPath("/upload")))) {
                    Files.createDirectories(Paths.get(servletContext.getRealPath("/upload")));
                }


                //传输
                try (FileOutputStream fileOutputStream = new FileOutputStream(fileRealPath);){
                    IoUtil.copy(inputStream, fileOutputStream);
                } catch(Exception e) {
                    e.printStackTrace();
                }

                urls.add(url);
            }
        }
        // 发布推文
        try {
            tweetService.postTweet(userLogin.getId(),content,urls);
            resp.sendRedirect("/tproject/index.html");
        } catch (SQLException e) {
            e.printStackTrace();
            resp.sendRedirect("/tproject/index.html");
        }

    }
}
