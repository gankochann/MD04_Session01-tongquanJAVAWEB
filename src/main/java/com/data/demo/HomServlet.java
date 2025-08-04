package com.data.demo;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet(name = "HomeServlet" , value = "/home")
public class HomServlet extends HttpServlet {
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
//        try {
////            String name = request.getParameter("name");
////            request.setAttribute("name" , name);
////            request.getRequestDispatcher("home.jsp").forward(request,response);
//
//        } catch (ServletException e) {
//            throw new RuntimeException(e);
//        }
//        response.sendRedirect("home.jsp");
        RequestDispatcher dispatcher = request.getRequestDispatcher("home.jsp");
        try {
            request.setAttribute("name" , "pham ngan");
            dispatcher.forward(request,response);
        } catch (ServletException e) {
            throw new RuntimeException(e);
        }

    }

}
