<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Edition</title>
     <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f4f4;
            margin: 0;
            padding: 0;
        }

        h1 {
            text-align: center;
            color: #333;
        }

        .form {
            width: 50%;
            margin: 20px auto;
            background-color: #fff;
            padding: 20px;
            border-radius: 5px;
            box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
        }

        .form-field {
            margin-bottom: 15px;
        }

        label {
            display: block;
            font-weight: bold;
        }

        input[type="text"],
        input[type="email"],
        input[type="tel"] {
            width: calc(100% - 10px);
            padding: 8px;
            border: 1px solid #ccc;
            border-radius: 4px;
            box-sizing: border-box;
        }

        input[type="submit"],
        .btn-cancel {
            padding: 10px 20px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-size: 16px;
            text-decoration: none;
            color: #fff;
            background-color: #007bff; /* Blue color for submit button */
        }

        .btn-cancel {
            background-color: #dc3545; /* Red color for cancel button */
            margin-left: 10px;
        }

        input[type="submit"]:hover,
        .btn-cancel:hover {
            background-color: #0056b3; /* Darker blue on hover for submit button */
        }

        .btn-cancel:hover {
            background-color: #c82333; /* Darker red on hover for cancel button */
        }
    </style>
</head>
<body>
	<h1><b>Revitalization on process..</b></h1>
	
    <form id="Staff" class="form" method="post" action="<%=request.getContextPath()%>/UpdateStaff">

        <div class="form-field">
            <input type="hidden" name="staffId" id="staffId" value="<%=request.getAttribute("staffId")%>" autocomplete="off">
        </div>
        
        <div class="form-field">
            <label for="staffName">Staff Name :</label>
            <input type="text" name="staffName" id="staffName" value="<%=request.getAttribute("staffName")%>" autocomplete="off">
        </div>
        
        <div class="form-field">
            <label for="staffRole">Staff Role :</label>
            <input type="text" name="staffRole" id="staffRole" value="<%=request.getAttribute("staffRole")%>" autocomplete="off">
        </div>
        
        <div class="form-field">
            <label for="staffEmail">Contact Email :</label>
            <input type="text" name="staffEmail" id="staffEmail" value="<%=request.getAttribute("staffEmail")%>" autocomplete="off">
        </div>
        
        <div class="form-field">
            <label for="staffPhone">Contact Phone: </label>
            <input type="text" name="staffPhone" id="staffPhone" value="<%=request.getAttribute("staffPhone")%>" autocomplete="off">
        </div>
    
        <div class="form-field">
            <input type="submit" class="btn" value="Confirm">
            <a href="viewStaff.jsp" class="btn-cancel">Cancel</a>
        </div>
                    
    </form> 

</body>
</html>
