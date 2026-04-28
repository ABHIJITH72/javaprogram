impor java.sql.*;
import java.util.scanner;
public class main{
    static final string URL="Jdbc:mysql://localhost:3306/studentdb";//Database name
    static final string USER="root";
    static final string PASSWORD ="pragnitha";//mysql password
    public ststic void main(string [] args)
    {
        scanner sc = new scanner(system.in);
        try
        {
            class.forName("com.mysql.cj.jdbc.Driver");
            connection conn = DriverManagre.getconnection(URL,USER,PASSWORD);
            while(true){
                system.out.println("|n--CRUD MENU---");
                System.out.println("1.insert");
                System.out.println("2.view");
                System.out.println("3.update");
                System.out.println("4.delete");
                System.out.println("5.exit");
                system.out.println("enter choice:");
                int choice = sc.nextINT();
                switch (choice){
                    case 1;
                    system.out.println("enter name:");
                    string name = sc.next();
                    System.out.println("enter age:");
                    int age = sc.nextINT();
                    System.out.println("enter course)
                    VALUse(?,?,?)";
                    prepared statement psinsert = conn.preparestatement(insertQuery);
                    psinsert.setstring(1,name);
                    psinsert.setINT(2,age);
                    psinsert.setstring(3,course);
                    psinsert.executeupdate();
                    System.out.println("record inserted!");
                    break;
                    case2:
                    string select query ="SELECT * FROM students";
                    statement st =conn.create statement();
                    resultset rs = st.executequery(selectquery);
                    System.out.println("|n---student recorde---");
                    while(rs.next()){
                        System.out.println(rs.getINT("id")+ "|"+rs.getstring("name")+"|"+rs.getint("age")+"|"+rs,getstring("course"));
                    }                }
break;
case 3:
    System.out.println("enter ID to update:");
    int updateid=SC.NEXTint();
    string update query="UPDATE studen"

            }
        }
    }
}