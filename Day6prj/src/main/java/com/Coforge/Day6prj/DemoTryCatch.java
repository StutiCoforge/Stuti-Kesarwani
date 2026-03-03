package com.Coforge.Day6prj;

public class DemoTryCatch {
    public static void main(String[] args) {
    	int a=5,b=0;
    	try {
    	System.out.println(a/b);
    	}
    	catch(ArithmeticException e) {
    	
    	System.out.println("Exception occured");
    	e.printStackTrace();
    	System.out.println(e.getMessage());
    	
    	}
    	System.out.println("application completed");
    	
    }
}
