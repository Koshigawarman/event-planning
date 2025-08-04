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
 * Servlet implementation class EditStaff
 */
@WebServlet("/EditStaff")
public class EditStaff extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public EditStaff() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
		
		int staffId = Integer.parseInt(request.getParameter("staffId"));
		System.out.println(staffId);
		StaffDA edit = new StaffDA();
		
		Staff staff =  edit.selectRecord(staffId);
	    request.setAttribute("staffId", staff.getStaffId());
	    request.setAttribute("staffName", staff.getStaffName());
	    request.setAttribute("staffRole", staff.getStaffRole());
	    request.setAttribute("staffEmail", staff.getStaffEmail());
	    request.setAttribute("staffPhone", staff.getStaffPhone());
       
       System.out.printf("vvvvv",request);
        request.getRequestDispatcher("editStaff.jsp").forward(request,response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
