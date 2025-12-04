package com.jspider.ems.data;

import java.sql.*;

public class EmployeeDAO {
    public void add(EmployeeDTO empDto){
      try{
          Connection con= DbConnection.getDbConnection();
          String insertSql="insert into ems.emp values(0,?,?,?);";
          PreparedStatement psm1=con.prepareStatement(insertSql);
          psm1.setString(1,empDto.getName());
          psm1.setString(2,empDto.getJob());
          psm1.setInt(3,empDto.getSal());
          psm1.executeUpdate();

      } catch (SQLException e) {
         System.err.println(e.getMessage());
      }


        }
    public void view (){
        try {
            Connection con=DbConnection.getDbConnection();
            String selectSql="select * from emp;";
            PreparedStatement psm2 = con.prepareStatement(selectSql);
            ResultSet res=psm2.executeQuery();
            System.out.println("Employee Records:");
            System.out.println("-----------------------------");
            while (res.next()) {

                String name = res.getString("name");
                String job = res.getString("job");
                int sal = res.getInt("sal");


                System.out.println("Name: " + name);
                System.out.println("Job: " + job);
                System.out.println("Salary: " + sal);
                System.out.println("-----------------------------");
            }




        }
        catch (SQLException e){
            System.err.println(e.getMessage());

        }
    }
    public void update(int id, String name, String job, int sal) {
        try {
            Connection con = DbConnection.getDbConnection();
            String updateSql = "UPDATE emp SET name = ?, job = ?, sal = ? WHERE id = ?;";
            PreparedStatement psm = con.prepareStatement(updateSql);
            psm.setString(1, name);
            psm.setString(2, job);
            psm.setInt(3, sal);
            psm.setInt(4, id);

            int rowsAffected = psm.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Employee updated successfully.");
            } else {
                System.out.println("No employee found with ID: " + id);
            }
        } catch (SQLException e) {
            System.err.println("Error updating employee: " + e.getMessage());
        }
    }
    public void delete(int id) {
        try {
            Connection con = DbConnection.getDbConnection();
            String deleteSql = "DELETE FROM emp WHERE id = ?;";
            PreparedStatement psm = con.prepareStatement(deleteSql);
            psm.setInt(1, id);

            int rowsAffected = psm.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Employee deleted successfully.");
            } else {
                System.out.println("No employee found with ID: " + id);
            }
        } catch (SQLException e) {
            System.err.println("Error deleting employee: " + e.getMessage());
        }
    }


}
