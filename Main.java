import java.util.*;
import java.sql.*;

class Main {
    public static void main(String[] args) throws Exception {
        Main o = new Main();
        // Connection Eatablishment
        String url = "jdbc:mysql://localhost:3306/employee";
        String username = "root";
        String password = "18ten_06";
        Connection con = DriverManager.getConnection(url, username, password);
        Scanner sc = new Scanner(System.in);
        System.out.println("---------------------------------------");
        System.out.println("    Employee Management System    ");
        System.out.println("---------------------------------------");
        while (true) {
            System.out.println("1.Add Employee\n2.View All Employees\n3.Update Employee\n4.Delete Employee\n5.Exit");
            System.out.println();
            int ch;
            while (true) {
                try {
                    System.out.print("Enter Your Choice : ");
                    ch = sc.nextInt();
                    sc.nextLine();
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("----Invalid Choice----\n----Try Again----");
                    sc.nextLine();
                }
            }
            switch (ch) {
                case 1:
                    int rows = 0;
                    int empID = 0;
                    try {
                        while (true) {
                            try {
                                System.out.print("Enter Employee ID : ");
                                empID = sc.nextInt();
                                sc.nextLine();
                                break;
                            } catch (InputMismatchException e) {
                                System.out.println("----Invalid EmployeeID----\n----Try Again----");
                                sc.nextLine();
                            }
                        }
                        System.out.print("Enter Employee Name  :");
                        String empName = sc.nextLine();
                        System.out.println("Enter Department :");
                        System.out.printf("%18s%s%n%18s%s%n%18s%s%n%18s%s%n%18s%s%n%18s%s%n%18s%s%n%18s%s%n",
                                "", "1. Human Resource",
                                "", "2. Finance And Accounting",
                                "", "3. Marketing",
                                "", "4. Sales",
                                "", "5. Production",
                                "", "6. IT",
                                "", "7. Research And Development",
                                "", "8. Administration");
                        int choice;
                        while (true) {
                            try {
                                System.out.print("Enter Your Choice : ");
                                choice = sc.nextInt();
                                sc.nextLine();
                                if (choice >= 1 && choice <= 8)
                                    break;
                                else {
                                    System.out.println("----Enter Choice Within the Range----");
                                }
                            } catch (InputMismatchException e) {
                                System.out.println("----Enter valid Choice----");
                                sc.nextLine();
                            }
                        }
                        String empdept = o.Department(choice);
                        System.out.println("Enter Designation :");
                        System.out.printf("%18s%s%n%18s%s%n%18s%s%n%18s%s%n%18s%s%n%18s%s%n",
                                "", "1. Managing Director",
                                "", "2.General Manager",
                                "", "3.Senior Executive",
                                "", "4.Associate",
                                "", "5.Trainee",
                                "", "6.Intern");
                        int Choose;
                        while (true) {
                            try {
                                System.out.print("Enter your Choice : ");
                                Choose = sc.nextInt();
                                if (Choose >= 1 && Choose <= 6)
                                    break;
                                else {
                                    System.out.println("----Enter Choice Within the Range----");
                                }
                            } catch (InputMismatchException e) {
                                System.out.println("----Enter Valid Choice----");
                                sc.nextLine();
                            }
                        }
                        String empdesig = o.Department(Choose);
                        int empsal;
                        while (true) {
                            try {
                                System.out.print("Enter Salary :");
                                empsal = sc.nextInt();
                                sc.nextLine();
                                break;
                            } catch (InputMismatchException e) {
                                System.out.println("----Inavlid Salary----\n----Try Again----");
                                sc.nextLine();
                            }
                        }
                        String empemail = "";
                        while (true) {
                            System.out.print("Enter Email :");
                            empemail = sc.nextLine();
                            if (empemail.contains("@"))
                                break;
                            else {
                                System.out.println("----Enter Valid E-mail----");
                            }
                        }
                        String sql = "INSERT INTO EmployeeDetails "
                                + "(EmpID, Name, Dept, Designation, Salary, Email) "
                                + "VALUES (?, ?, ?, ?, ?, ?)";
                        PreparedStatement pst = con.prepareStatement(sql);
                        pst.setInt(1, empID);
                        pst.setString(2, empName);
                        pst.setString(3, empdept);
                        pst.setString(4, empdesig);
                        pst.setDouble(5, empsal);
                        pst.setString(6, empemail);

                        rows = pst.executeUpdate();
                        pst.close();
                        if (rows > 0) {
                            System.out.println("----Employee Added Succesfully----");
                        }
                    } catch (SQLIntegrityConstraintViolationException e) {
                        System.out.println("---Duplicate EmployeeID----\n----Employee Not Added----");

                    } catch (SQLException e) {
                        System.out.println("---Database Error---");
                    }
                    break;
                case 2:
                    String view = "Select *from EmployeeDetails";
                    PreparedStatement ps = con.prepareStatement(view);
                    ResultSet rs = ps.executeQuery();
                    System.out.println(
                            "------------------------------------------------------------------------------------------------------------------------");
                    System.out.printf("%-10s %-10s %-20s %-20s %-20s %-20s\n", "EmpID", "Name", "Dept",
                            "Designation", "Salary", "Email");
                    System.out.println(
                            "------------------------------------------------------------------------------------------------------------------------");
                    while (rs.next()) {
                        System.out.printf("%-10s %-10s %-20s %-20s %-20s %-20s\n", rs.getInt("EmpID"),
                                rs.getString("Name"), rs.getString("Dept"),
                                rs.getString("Designation"), rs.getInt("Salary"), rs.getString("Email"));
                    }
                    System.out.println();
                    break;
                case 3:
                    System.out.print("Enter EmployeeID   : ");
                    int emID = sc.nextInt();
                    System.out.print("Enter new Salary : ");
                    int sal = sc.nextInt();
                    String update = "Update EmployeeDetails set Salary=? where EmpID=?";
                    PreparedStatement p = con.prepareStatement(update);
                    p.setInt(1, sal);
                    p.setInt(2, emID);
                    int row = p.executeUpdate();
                    System.out.println("----Updated Successfully----");
                    System.out.println();
                    break;
                case 4:
                    System.out.print("Enter employeeID : ");
                    int eid = sc.nextInt();
                    String delete = "Delete from EmployeeDetails where EmpID=?";
                    PreparedStatement pps = con.prepareStatement(delete);
                    pps.setInt(1, eid);
                    int r = pps.executeUpdate();
                    System.out.println("Employee Deleted Successfully");
                    System.out.println();
                    break;

            }

        }

    }

    String Department(int choice) {
        switch (choice) {
            case 1:
                return "Human Resource";
            case 2:
                return "Finance And Accounting";
            case 3:
                return "Marketing";
            case 4:
                return "Sales";
            case 5:
                return "Production";
            case 6:
                return "IT";
            case 7:
                return "Research And Development";
            case 8:
                return "Administration";
            default:
                return null;

        }

    }

    String Designation(int choice) {
        switch (choice) {
            case 1:
                return "Managing Director";
            case 2:
                return "General Manager";
            case 3:
                return "Senior Executive";
            case 4:
                return "Associate";
            case 5:
                return "Trainee";
            case 6:
                return "Intern";
            default:
                return null;

        }

    }
}