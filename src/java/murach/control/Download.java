/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package murach.control;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

import murach.business.*;
import murach.data.*;

public class Download extends HttpServlet {
    
    @Override
    public void doGet(HttpServletRequest request , HttpServletResponse response) throws IOException , ServletException{
        String action = request.getParameter("action");
        if (action==null){
            action="viewAlbums";
        }
        String url = "/index.jsp";
        if (action.equals("viewAlbums")){
            url="/index.jsp";
        }
        else if (action.equals("checkuser")){
            url =CheckUser(request,response);
        }
        getServletContext().getRequestDispatcher(url).forward(request,response);
    }
    
    public void doPost(HttpServletRequest request , HttpServletResponse response) throws IOException , ServletException{
        String action = request.getParameter("action");
        
        String url = "/index.jsp";
        if (action.equals("registerUser")){
            url=RegisterUser(request,response);
        }
        getServletContext().getRequestDispatcher(url).forward(request,response);
    }
    
    public String CheckUser(HttpServletRequest request , HttpServletResponse response){
        String url;
        String productCode = request.getParameter("productCode");
        HttpSession session = request.getSession();
        session.setAttribute("productCode", productCode);
        User user = (User) session.getAttribute("user");
        if(user==null){
            Cookie[] cookies = request.getCookies();
            String emailAddress = CookieUtil.getCookieValue(cookies,"emailCookie");
            if (emailAddress==null || emailAddress==""){
                url="/register.jsp";
            }
            else{
                ServletContext sc = getServletContext();
                String path = sc.getRealPath("/WEB-INF/EmailList.txt");
                user = UserIO.getUser(emailAddress,path);
                session.setAttribute("user",user);
                url = "/"+productCode+"_download.jsp";
            }
        }
        else{
            url="/"+productCode+"_download.jsp";
        }
        return url;
    }
    
    public String RegisterUser(HttpServletRequest request , HttpServletResponse response){
        String email = request.getParameter("email");
        String userName = request.getParameter("userName");
        String password = request.getParameter("password");
        
        User user = new User();
        user.setEmail(email);
        user.setUserName(userName);
        user.setPassword(password);
        
        ServletContext sc = getServletContext();
        String path = sc.getRealPath("WEB-INF/EmailList.txt");
        UserIO.add(user,path);
        
        HttpSession session = request.getSession();
        session.setAttribute("user", user);
        
        Cookie cookie = new Cookie("emailCookie",email);
        cookie.setMaxAge(60*5); //lưu cookie trong 1 năm
        cookie.setPath("/"); //gửi cookie đi khi url có "/"
        response.addCookie(cookie);
        
        String productCode = (String) session.getAttribute("productCode");
        String url = "/" + productCode + "_download.jsp";
        return url;
        
    }
    
}
