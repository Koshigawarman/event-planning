package servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Staff;
import service.StaffDA;

/**
 * Servlet implementation class CreateStaff
 */
@WebServlet("/CreateStaff")
public class CreateStaff extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CreateStaff() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String staffName = request.getParameter("staffName");
		String staffRole = request.getParameter("staffRole");
		String staffEmail = request.getParameter("staffEmail");
		String staffPhone = request.getParameter("staffPhone");

		Staff staff = new Staff(staffName, staffRole, staffEmail, staffPhone);

		try {
			
		    StaffDA staffDA = new StaffDA();
		    staffDA.addStaff(staff);	
		    response.sendRedirect("viewStaff.jsp");    
		}
		
		catch (Exception e) {
			
		    e.printStackTrace();
		}
		
		doGet(request, response);
	}


}
