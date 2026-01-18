package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;
import model.UserDAO;

import java.io.IOException;

public class Register extends HttpServlet {
    public void processRequest(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String userID = request.getParameter("userID");
        String fullName = request.getParameter("fullName");
        String password = request.getParameter("password");
        String roleID = request.getParameter("roleID");
        boolean status = true;

        UserDAO userDAO = new UserDAO();
        User u = new User(userID, fullName, password, roleID, status);
        boolean result = userDAO.addUser(u);
        String message;
        if (result) {
            message = "User successfully added!";
            request.setAttribute("SUCCESS_MESSAGE", message);
            request.getRequestDispatcher("index.jsp").forward(request, response);
        } else {
            message = "Registration failed. Please try again.";
            request.setAttribute("ERROR_MESSAGE", message);
            request.getRequestDispatcher("Register.jsp").forward(request, response);
     }
    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        processRequest(request, response);
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        processRequest(request, response);
    }
}
