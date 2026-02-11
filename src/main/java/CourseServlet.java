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
import java.sql.*;

@WebServlet("/course-servlet")
public class CourseServlet extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp)throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        String cId = req.getParameter("id");
        String cName = req.getParameter("name");
        String cDuration = req.getParameter("duration");
        String cFees = req.getParameter("fees");

        try {
            String mysqlDriver = "com.mysql.cj.jdbc.Driver";
            String mysqlUrl = "jdbc:mysql://localhost:3306/advance_java";
            String userName = "root";
            String password = "manu24";

            Class.forName(mysqlDriver);
            Connection con = DriverManager.getConnection(mysqlUrl, userName, password);
            if (cId != null) {

                PreparedStatement psmt = con.prepareStatement("insert into courses values (?,?,?,?)");
                psmt.setInt(1, Integer.parseInt(cId));
                psmt.setString(2, cName);
                psmt.setString(3, cDuration);
                psmt.setDouble(4, Double.parseDouble(cFees));

                psmt.executeUpdate();
                out.print("<h3>Register Successfully!");
            }
            //View courses
            out.print("<h2>Registered Courses List</h2>");

            out.print("<table border='1' width='60%'><tr><th>ID</th><th>Name</th><th>Duration</th><th>Fees</th></tr>");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("select * from courses");
            while (rs.next()) {
                out.print("<tr><td>" + rs.getInt(1) + "</td><td>" + rs.getString(2) + "</td><td>" + rs.getString(3) + "</td><td>" + rs.getDouble(4) + "</td></tr>");
            }
            out.print("</table>");
            out.print("<br><a href='course-form'>Add Another Course</a>");
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
