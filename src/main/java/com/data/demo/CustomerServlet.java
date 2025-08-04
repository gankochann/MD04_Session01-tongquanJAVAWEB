package com.data.demo;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "customer" , value = "/customer")
public class CustomerServlet extends HttpServlet {
 List <Customer> customerList = new ArrayList<>();
 public void init(){
     Customer c1 = new Customer(1, "pt ngan" , "1998-08-08" , "hung yen" , "https://img.freepik.com/premium-photo/sakura-cherry-blossoms-spring-japan-ai-generated-spring-landscape_467123-14265.jpg?w=2000");
     Customer c2 = new Customer(2, "nguyen van A" , "1998-06-09" , "ha noi" , "https://tse4.mm.bing.net/th/id/OIP.0xL1eyVKlVpbmwohqlW7gQHaE7?rs=1&pid=ImgDetMain&o=7&rm=3");
     Customer c3 = new Customer(3, "nguyen van b" , "1999-09-09" , "thai binh" , "https://httlvn.org/wp-content/uploads/2020/08/la-vang.jpg");
     Customer c4 = new Customer(4, "nguyen van c" , "1999-09-03", "ha nam" , "https://cdn.vntrip.vn/cam-nang/wp-content/uploads/2021/01/canh-dep-sapa-tuyet-roi-2021.jpg");
     Customer c5 = new Customer(5, "nguyen van D" , "2000-09-08", "hai duong" , "https://i.ytimg.com/vi/MYf5RAbphEA/maxresdefault.jpg");
     customerList.add(c1);
     customerList.add(c2);
     customerList.add(c3);
     customerList.add(c4);
     customerList.add(c5);
 }
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
req.setAttribute("customerList" , customerList);
        RequestDispatcher requestDispatcher = req.getRequestDispatcher("/customer.jsp");
        requestDispatcher.forward(req,resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

    }
}
