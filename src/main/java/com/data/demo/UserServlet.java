package com.data.demo;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "user" , value = "/user")
public class UserServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    int id = 1;
    String name = "pham thi ngan";
    String email = "ptngan@gmail.com";
    int age = 18;

    req.setAttribute("id" , id);
    req.setAttribute("name" , name);
    req.setAttribute("email" , email);
    req.setAttribute("age" , age);

        RequestDispatcher requestDispatcher = req.getRequestDispatcher("/user.jsp");
        requestDispatcher.forward(req,resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {



    }
}
