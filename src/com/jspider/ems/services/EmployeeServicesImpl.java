package com.jspider.ems.services;

import java.util.Scanner;
import com.jspider.ems.data.EmployeeDTO;
import com.jspider.ems.data.EmployeeDAO;


public class EmployeeServicesImpl implements EmployeeService{
   private final Scanner s=new Scanner(System.in);
    public void addEmployee() {

        System.out.println("Enter Employee Details:");

        System.out.println("Enter Employee Name:");
        String name = s.next();
        System.out.println("Enter Employee Job:");
        String job = s.next();
        System.out.println("Enter Employee sal");
        Integer sal = s.nextInt();

        EmployeeDTO empDto = new EmployeeDTO();
        empDto.setName(name);
        empDto.setJob(job);
        empDto.setSal(sal);

        EmployeeDAO dao = new EmployeeDAO();
        dao.add(empDto);

        System.out.println("Employee added successfully.");



    }
    public void viewEmployee() {
        EmployeeDAO dao = new EmployeeDAO();
        dao.view();
    }
    public void updateEmployee() {
        System.out.print("Enter Employee ID to update: ");
        int id = s.nextInt();
        System.out.print("Enter new name: ");
        String name = s.next();
        System.out.print("Enter new job: ");
        String job = s.next();
        System.out.print("Enter new salary: ");
        int sal = s.nextInt();

        EmployeeDAO dao = new EmployeeDAO();
        dao.update(id, name, job, sal);
    }
    public void deleteEmployee() {
        System.out.print("Enter Employee ID to delete: ");
        int id = s.nextInt();

        EmployeeDAO dao = new EmployeeDAO();
        dao.delete(id);
    }


}

