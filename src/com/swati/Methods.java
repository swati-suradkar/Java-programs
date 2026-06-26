package com.swati;

public class Methods
 {
	//default method
public void siri() 
	    {
			System.out.println("Hey how are you?");	
    	}
   //parameters with arguments

    public void add(int a, int b)
        {
        	System.out.println(a+b);
        }
    //methods with return type
    static int square(int n) {
    	return n*n;
    }
    //basic program even odd with methods
    static void checkEvenOdd(int n) {
    	if(n % 2==0) {
    		System.out.println("Even");
    	}
  
    	else
    	{
    		System.out.println("Odd");
    	}
    	
    }
	public static void main(String []args) 
	{
		Methods obj =  new Methods();
	    obj.siri();
	    obj.add(12,15);	//Arguments
	    System.out.println(square(5));
	    checkEvenOdd(8);
	    
    }
}