package controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;
import model.UserDAO;

import java.io.IOException;

public class MainController extends HttpServlet {
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }

    public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }

    private void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");
        String url = "login.jsp";

        switch(action){
            case "login":
                url = "login";
                break;
            case "register":
                url = "register";
                break;
            case "logout":
                url = "logout";
                break;
            default:
                url = "login.jsp";
                break;
        }
        RequestDispatcher rd = req.getRequestDispatcher(url);
        rd.forward(req, resp);
    }

}
/*

public class MainController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        processRequest(req, resp);
    }

    private void processRequest(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");
        String url = "index.jsp";

        if ("login".equals(action)) {
            String userName = req.getParameter("txtUsername");
            String password = req.getParameter("txtPassword");
            UserDAO userDAO = new UserDAO();

            if (userName == null || userName.isBlank() || password == null || password.isBlank()) {
                url = "login.jsp";
            } else {
                User user = userDAO.login(userName, password);
                if (user != null) {
                    req.getSession().setAttribute("user", user);
                    url = "dashboard.jsp";
                } else {
                    url = "loginError.jsp";
                }
            }
        }

        RequestDispatcher rd = req.getRequestDispatcher(url);
        rd.forward(req, resp);
    }
}
 */
