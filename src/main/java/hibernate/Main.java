package hibernate;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

    	Scanner sc= new Scanner(System.in);

    	util call= new util();

    	System.out.println("********************************");
    	System.out.println("** 1- To get Employee with ID **");
        System.out.println("** 2- To add Employee         **");
        System.out.println("** 3- To get Employees        **");
        System.out.println("** 4- To get Delete Employee  **");
        System.out.println("** 5- To get EDIT Employee    **");
        System.out.println("********************************");
        int choice=sc.nextInt();

    	switch(choice){
        case 1:
        	call.fetchEmp();
        	break;
        case 2:
        	call.addEmp();
        	call.getEmps();
        	break;
        case 3:
        	call.getEmps();
        	break;
        case 4:
        	call.delEmp();
        	break;
        case 5:
        	call.editEmp();
        	break;
        default:
        	System.out.println("enter the correct option");
        }




    }
}
