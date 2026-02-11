import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.PrintWriter;
import java.io.IOException;

@WebServlet("/course-form")
public class CourseForm extends HttpServlet{
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp)throws ServletException, IOException{
        resp.setContentType("text/html");
        PrintWriter out=resp.getWriter();

        out.print("<center>");
        out.print("<h1>Course Registration Form !</h1>");
        out.print("<form action='course-servlet'>");
        out.print("Course Id: <input type='number' name='id'><br><br>");
        out.print("Course Name: <input type='text' name='name'><br><br>");
        out.print("Duration: <input type='text' name='duration'><br><br>");
        out.print("Fees: <input type='number' name='fees'><br><br>");
        out.print("<input type='submit' value='Register course'><br><br>");
        out.print("<a href='course-servlet'>View All Courses</a>");
        out.print("</form>");
        out.print("</center>");

    }
}
