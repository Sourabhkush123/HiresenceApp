<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
<link href="css/style.css" rel="stylesheet">

</head>
<body>
<%@ include file="/includes/header.jsp" %>

     <%
	    //int userId = (int) session.getAttribute("userId");
	    if (session == null || session.getAttribute("userId") == null
			|| !"admin".equals((String) session.getAttribute("userRole"))) {
		response.sendRedirect("login.jsp");
		return;
	     }
	 %>
   <main class="container py-5">
      <h2 class="mb-4">👑Admin Dashboard</h2>
      <!--filter section start-->
      <div class="p-4 mb-4">
        <h5>👥Filter Users</h5>
        <form action="AdminPanelServlet" method="get">
          <div class="row g-2">
            <div class="col-md-4">
              <input
                type="text"
                name="search"
                class="form-control"
                placeholder="Serach by name or email"
                value="${param.search}"
                
              />
            </div>
            <div class="col-md-3">
              <select name="role" id="" class="form-select">
                <option value="">All roles</option>
                <option value="employer"${param.role=='employer'?'selected':'' }>Employer</option>
                <option value="user"${param.role=='user'?'selected':'' }>User</option>
              </select>
            </div>
            <div class="col-md-3">
              <select name="status" id="" class="form-select">
                <option value="">All status</option>
                <option value="active"${param.status=='active'?'selected':'' }>Active</option>
                <option value="blocked"${param.status=='status'?'selected':'' }>Blocked</option>
              </select>
            </div>
            <div class="col-md-2">
              <button type="submit" class="btn btn-login">Apply Filters</button>
            </div>
          </div>
        </form>
      </div>
      <!--filter section end-->

      <!--user table start-->
      <%
		   java.util.List<hiresenceapp.pojo.UserPojo>userList=(java.util.List<hiresenceapp.pojo.UserPojo>)request.getAttribute("user");
		   if(userList!=null && !userList.isEmpty()){
		%>
      <div class="card p-4 mb-5">
        <h5>📄User</h5>
        <table class="table">
          <thead>
            <tr>
              <th>Name</th>
              <th>Email</th>
              <th>Role</th>
              <th>Status</th>
              <th>Action</th>
            </tr>
          </thead>
          <tbody>
          <%
		 			for(hiresenceapp.pojo.UserPojo pojo:userList){
		 		%>
            <tr>
              <td><%=pojo.getName()%></td>
              <td><%=pojo.getEmail()%></td>
              <td><%=pojo.getRole()%></td>
              <td><%=pojo.getStatus()%></td>
              <td>
              <% if("active".equals(pojo.getStatus())) { %>
                <a href="BlockUserServlet?userId=<%=pojo.getId()%>&status=blocked" class="btn btn-danger">Block</a>

             <% } else { %>
                <a href="BlockUserServlet?userId=<%=pojo.getId()%>&status=active" class="btn btn-success">Unblock</a>
              <% } %>
            </td>
            
            
            </tr>
              <%  } %>
              
	      <%}else{%> 
            <tr>
              <td colspan="5" class="text-center text-warning">
                No Users Found
              </td>
            </tr>   
           <%} %>
           
          </tbody>
        </table>
      </div>
      <!--user table end-->
      <!--manage job listing table-->
      <%
		   java.util.List<hiresenceapp.pojo.JobPojo>jobList=(java.util.List<hiresenceapp.pojo.JobPojo>)request.getAttribute("job");
		   if(jobList!=null && !jobList.isEmpty()){
		%>
      <div class="card p-4 mb-5">
        <h5>🤵Manage job Listing</h5>
        <table class="table">
          <thead>
            <tr>
              <th>Job Title</th>
              <th>Company</th>
              <th>Applicants</th>
              <th>Action</th>
            </tr>
          </thead>
          <tbody>
           <%
		 			for(hiresenceapp.pojo.JobPojo pojo:jobList){
		 		%>
            <tr>
              <td><%=pojo.getTitle()%></td>
              <td><%=pojo.getCompany()%></td>
              <td><%=pojo.getApplicantCount()%></td>

              <td>
                <a href="RemoveJobServlet?jobId=<%=pojo.getId()%>" class="btn btn-danger">Remove</a>
              </td>
            </tr>
                 <%
		 			}
		 	     %>	
		 	     <%
		              }else{
	            %>
            <tr>
              <td colspan="4" class="text-center text-warning">
                No Jobs Found
              </td>
            </tr>
             <%
		             }
	         %>
          </tbody>
        </table>
      </div>
      <!--manage job listing table end-->
    </main>

<%@ include file="/includes/footer.jsp" %>
 <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
</body>
</html>