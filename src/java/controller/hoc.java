package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "hoc", urlPatterns = {"/hoc"})
public class hoc extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
         PrintWriter out = response.getWriter();
        try{
         
        String num1_r = request.getParameter("num1");
        String num2_r = request.getParameter("num2");
        String cal = request.getParameter("cal");
        int num1 = Integer.parseInt(num1_r);
        int num2 = Integer.parseInt(num2_r);
        out.print("ket qua la : ");
       if(cal.equals("cong")){
           out.print(num1+num2);
       }else{
           out.print(num1-num2);
       }}
        catch(Exception E){
            out.print("m ngu aaaa");
        }
      
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
