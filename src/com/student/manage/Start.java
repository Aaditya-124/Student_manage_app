package com.student.manage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Start {

	public static void main(String[] args)throws IOException {
		System.out.println("welcome student management ");
		
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		while(true) {
			System.out.println("Press 1 to add students");
			System.out.println("Press 2 to Delete students");
			System.out.println("Press 3 to display students");
			System.out.println("Press 4 to exit app");
			int choice=Integer.parseInt(br.readLine());
			
			if(choice == 1) {
				//add student
				System.out.println("enter user name");
				String name = br.readLine();
				
				System.out.println("enter user phone");
				String phone = br.readLine();
				
				System.out.println("enter user city");
				String city=br.readLine();
				
				//create students object to store student
				Students st = new Students(name,phone,city);
				
				boolean answer =StudentDao.insertStudentToDB(st);
				if(answer) {
					System.out.println("student is added successfuly ");
				}else {
					System.out.println("something went wrong");
				}
				
				System.out.println(st);
			}else if(choice ==2) {
				//delete student
				System.out.println("enter student id to delete: ");
				int userId = Integer.parseInt(br.readLine());
				boolean f=StudentDao.deletestudent(userId);
				if(f) {
					System.out.println("delete succesfully");
				}else {
					System.out.println("something went wrong");
				}
				
			}else if(choice == 3) {
				//display students
				StudentDao.showAllStudent();
			}else if (choice == 4) {
				//exit
				break;
			}else {
				System.out.println("invalid choice");
			}
		}
		System.out.println("Thanku for using my appliction....");
		System.out.println("see you soon....");

	}

}
