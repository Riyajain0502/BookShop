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
@WebServlet("/Delete")
public class Delete extends HttpServlet {
    private static final String query="delete from  data  where id=?";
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

            int count=ps.executeUpdate();
            if(count>0)
            {
                pw.println("<h1 style='color:Green'>Deletion success</h1>");
            }
            else
            {
                pw.println("<h1 style='color:Red'>Try Again</h1>");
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
