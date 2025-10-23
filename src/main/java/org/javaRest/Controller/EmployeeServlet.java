package org.javaRest.Controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.javaRest.DAO.EmployeeDAO;
import org.javaRest.Model.Employee;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/employees")
public class EmployeeServlet extends HttpServlet {
  private final EmployeeDAO employeeDAO = new EmployeeDAO();
  private final ObjectMapper mapper = new ObjectMapper();

  protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException{
   resp. setContentType("application/json");

   PrintWriter out = resp.getWriter();
  try{
   BufferedReader reader = req.getReader();
   Employee emp = mapper.readValue(reader, Employee.class);

   if(emp.getName() == null || emp.getName().trim().isEmpty()){
    resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
    out.write("{\"error\":\"Invalid name\"}");
            return;
   }

   employeeDAO.addEmployee(emp);

   ObjectNode result = mapper.createObjectNode();
   result.put("status","success");
   result.put("message", "Employee added successfully");
   out.write(result.toString());
  }catch (Exception e){
   resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
   out.write("{\"error\":\"" + e.getMessage() + "\"}");
  }
 }

 @Override
 protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
  resp.setContentType("application/json");
  PrintWriter out = resp.getWriter();

  try {
   List<Employee> empl = employeeDAO.getAllEmpl();

   ArrayNode arr = mapper.createArrayNode();
   for (Employee e : empl) {
    ObjectNode obj = mapper.createObjectNode();
    obj.put("id", e.getId());
    obj.put("name", e.getName());
    obj.put("age", e.getAge());
    arr.add(obj);
   }

   out.write(arr.toString());

  } catch (Exception e) {
   resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
   out.write("{\"error\":\"" + e.getMessage() + "\"}");
  }
 }

}
