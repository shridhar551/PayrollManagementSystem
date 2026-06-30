import java.util.*;public class PayrollManagementSystem{
public static void main(String[]a){Scanner s=new Scanner(System.in);Employee e=null;int c;
do{System.out.println("1.Add 2.View 3.Payslip 4.Exit");c=s.nextInt();s.nextLine();
if(c==1){System.out.print("ID:");int id=s.nextInt();s.nextLine();System.out.print("Name:");String n=s.nextLine();System.out.print("Dept:");String d=s.nextLine();System.out.print("Basic:");double b=s.nextDouble();e=new Employee(id,n,d,b);}
else if(c==2&&e!=null){System.out.println(e.id+" "+e.name+" "+e.dept+" "+e.basic);}
else if(c==3&&e!=null){double g=Payroll.gross(e.basic),t=Payroll.tax(g);System.out.println("Net:"+(g-t));}
}while(c!=4);}}