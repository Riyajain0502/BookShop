package in.learn.pro;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
@WebServlet("/List")
public class List extends HttpServlet {
    private static final String query="Select * from data ";
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        PrintWriter pw= resp.getWriter();
        resp.setContentType("text/html");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver") ;
        }
        catch (ClassNotFoundException cnf)
        {
            cnf.printStackTrace();
        }
        try(Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/record","root","aahi2613")) {
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs=ps.executeQuery();
            pw.println("<table border='1' align='center'>");
            pw.println("<tr>");
            pw.println("<th>ID</th>");
            pw.println("<th>Title</th>");
            pw.println("<th>Edition</th>");
            pw.println("<th>Price</th>");
            pw.println("<th>Edit</th>");
            pw.println("<th>Delete</th>");
            pw.println("</tr>");
            while(rs.next())
            {
                pw.println("<tr>");
                pw.println("<td>"+rs.getInt(1)+"</td>");
                pw.println("<td>"+rs.getString(2)+"</td>");
                pw.println("<td>"+rs.getString(3)+"</td>");
                pw.println("<td>"+rs.getFloat(4)+"</td>");
                pw.println("<td><a href='editScreen?id="+rs.getInt(1)+"'>Edit</a></td>");
                pw.println("<td><a href='Delete?id="+rs.getInt(1)+"'>Delete</a></td>");
                pw.println("</tr>");
            }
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
