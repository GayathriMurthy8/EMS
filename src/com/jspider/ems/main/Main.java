package com.jspider.ems.main;

import com.jspider.ems.services.EmployeeServicesImpl;

import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        System.out.println("Welcome To The Application");
        Scanner s =new Scanner(System.in);
        EmployeeServicesImpl empSrv=new EmployeeServicesImpl();
        System.out.println("please select your option:");
        System.out.println("1.Add Employee\n2.View Employee\n3.Update Employee\n4.Delete Employee\n0.Exit");
        int choices=s.nextInt();
        switch (choices){
            case 1:
                empSrv.addEmployee();
                break;
            case 2:
                empSrv.viewEmployee();
                break;
            case 3:
                empSrv.updateEmployee();
                break;
            case 4:
                empSrv.deleteEmployee();

                break;
            default:
                System.exit(0);
        }
        System.out.println("Application end");
    }
}
