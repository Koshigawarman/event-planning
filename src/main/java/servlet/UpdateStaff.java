package servlet;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.Staff;
import service.StaffDA;

/**
 * Servlet implementation class UpdateStaff
 */
@WebServlet("/UpdateStaff")
public class UpdateStaff extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UpdateStaff() {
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
		doGet(request, response);
		
		System.out.println(request.getParameter("staffId"));
		int staffId = Integer.parseInt(request.getParameter("staffId"));
		String staffName = request.getParameter("staffName");
		String staffRole = request.getParameter("staffRole");
		String staffEmail = request.getParameter("staffEmail");
		String staffPhone = request.getParameter("staffPhone");

		Staff staff = new Staff();
		staff.setStaffId(staffId);
        staff.setStaffName(staffName);
        staff.setStaffRole(staffRole);
        staff.setStaffEmail(staffEmail);
        staff.setStaffPhone(staffPhone);
        
        try {
        	
        	StaffDA up = new StaffDA();
            up.updateStaff(staff);
            response.sendRedirect("viewStaff.jsp");
        }
        
        catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        
	}
}
