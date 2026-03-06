package com.mvc402;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/sWKMvc")
public class SWKMvc extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse resp) throws ServletException, IOException {
        resp.setCharacterEncoding("GBK");
        request.setCharacterEncoding("GBK");
        resp.getWriter().println(request.getParameter("name")+" "+"偷了人参果");
    }
    protected void doPost(HttpServletRequest request,
                         HttpServletResponse resp) throws ServletException, IOException {
        resp.setCharacterEncoding("GBK");
        request.setCharacterEncoding("UTF-8");
        resp.getWriter().println(request.getParameter("username")+" "+"大闹天宫");
    }
}
