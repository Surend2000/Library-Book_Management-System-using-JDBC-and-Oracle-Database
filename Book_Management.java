package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class Book_Management 
{
	Scanner sc=new Scanner(System.in);
	String driver="oracle.jdbc.OracleDriver";
	String dburl="jdbc:oracle:thin:@localhost:1521:xe";
	String dbuname="SUREND";
	String dbpwd="Pass@2000";

	Connection connect()
	{
		Connection con=null;
		try
		{
			Class.forName(driver);
			con=DriverManager.getConnection(dburl,dbuname,dbpwd);
			System.out.println("connected to the DataBase");
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}

		
		return con;
		
	}
	
	void meth1()
	{
		Connection con=connect();
		
		try
		{
		Statement	stm=con.createStatement();
		System.out.println("\n Welcome to Library Book Management System");
		System.out.println("------choose the options from menu------\n");
		System.out.println(" 1) Adding books\n 2) Retriving books\n 3) deleting books\n 4) Display books\n 5) Exit");
		int choice=sc.nextInt();
		sc.nextLine();
		switch(choice)
		{
			case 1:
				System.out.println("enter the bookId");
				String bId=sc.nextLine();
				
				System.out.println("enter the book name");
				String bname=sc.nextLine();
				
				System.out.println("enter the author name");
				String bauthname=sc.nextLine();
				
				System.out.println("enter the book cost");
				int bcost=sc.nextInt();
				sc.nextLine();
				int	rowCount=stm.executeUpdate("insert into Library values('"+bId+"','"+bname+"','"+bauthname+"',"+bcost+")");
				
				if(rowCount>0)
				{
					System.out.println("data inserted successfully!!");
				}
				else
				{
					System.out.println("Data not updated");
				}
				break;
			case 2:
				
				System.out.println("enter the bookId");
				String Id=sc.nextLine();
				ResultSet	rs1=stm.executeQuery("select * from library where BOOKID='"+Id+"'");
				if(rs1.next())
			{
				System.out.println("Book Details\n");
				System.out.println(rs1.getString(1)+" "+rs1.getString(3)+" "+rs1.getInt(4));
			}
				break;
			case 3:
				System.out.println("enter the bookId for deleting book (e.g.B101) ");
				String Id1=sc.nextLine();
				int rowCount1=stm.executeUpdate("delete from Library where BOOKID ='"+Id1+"'");
				if(rowCount1>0)
				{
					System.out.println("Book delete successfully !!");
				}
				else
				{
					System.out.println("Book deletion unsuccessfull please enter the correct BookId!!");
				}
				break;
			case 4:
				
				ResultSet rs2=	stm.executeQuery("select * from Library");
				while(rs2.next())
				{
				System.out.println(rs2.getString(1)+" "+rs2.getString(3)+" "+rs2.getInt(4));
				}
				
				
				break;
			case 5:
				System.out.println("-------Thank-You Visit Again------");
				System.exit(0);
				
				break;
		}
		
			
		}
		
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	public static void main(String[] args) 
	{
		Book_Management	obj=new Book_Management();
		obj.meth1();
	}
}
