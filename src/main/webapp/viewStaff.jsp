<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="service.StaffDA" %>
<%@ page import="model.Staff" %>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Staff Directory</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f4f4f4;
        margin: 0;
        padding: 0;
    }

    main {
        width: 80%;
        margin: 20px auto;
        background-color: #fff;
        padding: 20px;
        border-radius: 5px;
        box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
    }

    table {
        width: 100%;
        border-collapse: collapse;
    }

    th, td {
        padding: 8px;
        border-bottom: 1px solid #ddd;
        text-align: left;
    }

    th {
        background-color: #f2f2f2;
    }

    tr:hover {
        background-color: #f5f5f5;
    }

    .btn-edit, .btn-delete {
        display: inline-block;
        padding: 6px 12px;
        margin: 3px;
        text-decoration: none;
        border-radius: 4px;
        color: #fff;
    }

    .btn-edit {
        background-color: #007bff;
    }

    .btn-delete {
        background-color: #dc3545;
    }

    .btn-edit:hover, .btn-delete:hover {
        filter: brightness(90%);
    }
</style>
</head>
<body>

<main>
    <h1 style="text-align: center;">Staff Directory</h1>
<a href="addStaff.jsp" class="btn-edit" style="display: inline-block; margin: 0 auto 20px; background-color: #28a745;">" New " Addition</a>
<%	StaffDA retrieve = new StaffDA();
 	List<Staff> list = retrieve.ViewStaff(); %>


<table>
    <thead>
        <tr>
            <th>Staff Id</th>
            <th>Staff Name</th>
            <th>Staff Role</th>
            <th>Staff Email</th>
            <th>Staff Phone</th>
            <th>Go to</th>
        </tr>
    </thead>

    <tbody>
        <% for(Staff staff:list) { %>
            <tr>
                <td><%= staff.getStaffId() %></td>
		        <td><%= staff.getStaffName() %></td>
		        <td><%= staff.getStaffRole() %></td>
		        <td><%= staff.getStaffEmail() %></td>
		        <td><%= staff.getStaffPhone() %></td>
   				<td>
                    <a href="EditStaff?staffId=<%= staff.getStaffId() %>" class="btn-edit">Edition</a>
                    
                    <a href="DeleteStaff?staffId=<%= staff.getStaffId() %>" class="btn-delete">Deletion</a>
                </td>
            </tr>
        <% } %>
    </tbody>
</table>


</main>

</body>
</html>
