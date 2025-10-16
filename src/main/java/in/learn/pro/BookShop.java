package in.learn.pro;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
@WebServlet("/record page")
public class BookShop extends HttpServlet {
    private static final String query="insert into data(BookName,Edition,Price ) values(?,?,?)";
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        PrintWriter pw= resp.getWriter();
        resp.setContentType("text/html");
        String BookName=req.getParameter("Title");
        String Edition=req.getParameter("Edition");
       Float Price=Float.parseFloat(req.getParameter("Price"));
        try {
           Class.forName("com.mysql.cj.jdbc.Driver") ;
        }
        catch (ClassNotFoundException cnf)
        {
          cnf.printStackTrace();
        }
        try(Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/record","root","aahi2613"))
        {
            PreparedStatement ps=con.prepareStatement(query);
            ps.setString(1,BookName);
            ps.setString(2,Edition);
            ps.setFloat(3,Price);
            int count= ps.executeUpdate();

            if(count>0)
            {
               pw.println("<h2>Record updated</h2>");

            }
            else
            {
                pw.println("<h2 style='color:red'>Error</h2>");
            }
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
        pw.println("<br>");
        pw.println("<a href='List'>Book List</a>");

    }


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
