<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Addition</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f4f4f4;
        margin: 0;
        padding: 0;
    }
    h2 {
        text-align: center;
        color: #333;
    }
    .form {
        width: 300px;
        margin: 0 auto;
        background-color: #fff;
        padding: 20px;
        border-radius: 5px;
        box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
    }
    label {
        font-weight: bold;
    }
    input[type="text"],
    input[type="email"],
    input[type="tel"] {
        width: calc(100% - 10px);
        padding: 8px;
        margin-bottom: 10px;
        border: 1px solid #ccc;
        border-radius: 4px;
    }
    input[type="submit"] {
        width: 100%;
        background-color: #4CAF50;
        color: white;
        padding: 10px 20px;
        border: none;
        border-radius: 4px;
        cursor: pointer;
        font-size: 16px;
    }
    input[type="submit"]:hover {
        background-color: #45a049;
    }
    .error {
        color: red;
        font-size: 12px;
        margin-top: -10px;
        margin-bottom: 10px;
    }
</style>
</head>
<body>

<h2>Staff Addition</h2>
<form id="addStaff" class="form" method="post" action="<%=request.getContextPath()%>/CreateStaff">
    
    <label for="staffName">Staff Name:</label><br>
    <input type="text" id="staffName" name="staffName" required pattern="[A-Z][a-zA-Z]*" title="Name must start with a capital letter"><br>
    <span class="error" id="nameError"></span>
    
    <label for="staffRole">Staff Role:</label><br>
    <input type="text" id="staffRole" name="staffRole" required pattern="[A-Ca-c]" title="Role must contain A, B, or C"><br>
    <span class="error" id="roleError"></span>
    
    <label for="staffEmail">Contact Email:</label><br>
    <input type="email" id="staffEmail" name="staffEmail" required pattern="[a-zA-Z0-9._%+-]+@gmail.com" title="Email must end with @gmail.com"><br>
    <span class="error" id="emailError"></span>
    
    <label for="staffPhone">Contact Phone:</label><br>
    <input type="tel" id="staffPhone" name="staffPhone" required pattern="[0-9]{10,12}" title="Phone number must be 10-12 digits"><br>
    <span class="error" id="phoneError"></span><br>
    
    <input type="submit" value="Add To Directory">
	
<script>
    
</script>
    
    
</form>

<script>

    document.getElementById("addStaff").addEventListener("submit", function(event) {
        var name = document.getElementById("staffName").value;
        var role = document.getElementById("staffRole").value;
        var email = document.getElementById("staffEmail").value;
        var phone = document.getElementById("staffPhone").value;
        var nameRegex = /^[A-Z][a-zA-Z]*$/;
        var roleRegex = /^[A-Ca-c]$/;
        var emailRegex = /[a-zA-Z0-9._%+-]+@gmail.com/;
        var phoneRegex = /[0-9]{10,12}/;
        var nameError = document.getElementById("nameError");
        var roleError = document.getElementById("roleError");
        var emailError = document.getElementById("emailError");
        var phoneError = document.getElementById("phoneError");
        var isValid = true;

        nameError.innerHTML = "";
        roleError.innerHTML = "";
        emailError.innerHTML = "";
        phoneError.innerHTML = "";

        if (!nameRegex.test(name)) {
            nameError.innerHTML = "Name must start with a capital letter.";
            isValid = false;
        }

        if (!roleRegex.test(role)) {
            roleError.innerHTML = "Role must contain A, B, or C.";
            isValid = false;
        }

        if (!emailRegex.test(email)) {
            emailError.innerHTML = "Email must end with @gmail.com.";
            isValid = false;
        }

        if (!phoneRegex.test(phone)) {
            phoneError.innerHTML = "Phone number must be 10-12 digits.";
            isValid = false;
        }

        if (!isValid) {
            event.preventDefault();
        }
    });
</script>
</body>
</html>
