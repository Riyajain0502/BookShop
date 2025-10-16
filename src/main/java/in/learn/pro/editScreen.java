package in.learn.pro;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
@WebServlet("/editScreen")
public class editScreen extends HttpServlet {
    private static final String query="Select * from data where id=?";
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        PrintWriter pw= resp.getWriter();
        resp.setContentType("text/html");
      int id=Integer.parseInt(req.getParameter("id"));
        try {
            Class.forName("com.mysql.cj.jdbc.Driver") ;
        }
        catch (ClassNotFoundException cnf)
        {
            cnf.printStackTrace();
        }
        try(Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/record","root","aahi2613"))
        {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1,id);
            ResultSet rs=ps.executeQuery();
            rs.next();
           pw.println("<form action='Edit?id="+id+"' method='post'>");
           pw.println("<table align='center'>");
            pw.println("<tr>");
            pw.println("<td>BookName</td>");
            pw.println("<td><input type='text' name='BookName' value='"+rs.getString(2)+"'></td>");
            pw.println("</tr>");
            pw.println("<tr>");
            pw.println("<td>Edition</td>");
            pw.println("<td><input type='text' name='Edition' value='"+rs.getString(3)+"'></td>");
            pw.println("</tr>");
            pw.println("<tr>");
            pw.println("<td>Price</td>");
            pw.println("<td><input type='text' name='Price' value='"+rs.getFloat(4)+"'></td>");
            pw.println("</tr>");
            pw.println("<tr>");
            pw.println("<td><input type='submit' value='Add'></td>");
            pw.println("<td><input type='reset' value='Undo'></td>");
            pw.println("</tr>");
            pw.println("</table>");
        }
        catch (SQLException se)
        {
            se.printStackTrace();
            pw.println("<h1>"+se.getMessage()+"</h1>");
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
            pw.println("<h1>"+ex.getMessage()+"</h1>");
        }
        pw.println("<a href='home.html'>Home</a>");
    }


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
