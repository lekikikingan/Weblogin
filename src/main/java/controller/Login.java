package controller;


import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;
import model.UserDAO;

import java.io.IOException;

public class Login extends HttpServlet {

    public void processRequest(HttpServletRequest request, jakarta.servlet.http.HttpServletResponse response) throws IOException, ServletException {
        String userName = request.getParameter("txtUsername");
        String password = request.getParameter("txtPassword");

        UserDAO userDAO = new UserDAO();
        User u = userDAO.login(userName, password);
        if (u != null && u.isStatus()) {
            request.getRequestDispatcher("dashboard.jsp").forward(request, response);
        }else{
            request.getRequestDispatcher("loginError.jsp").forward(request, response);
        }
    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processRequest(request, response);
    }
}
