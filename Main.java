package com.codegnan.oopexamples;

public class Main {

	public static void main(String[] args) {
		//object creation
		Box mybox1=new Box(1.0,2.0,3.0);
		/*mybox1.height=1.0;
		mybox1.depth=2.0;
		mybox1.width=3.0;*/
		double vol;
		vol=mybox1.depth*mybox1.height*mybox1.width;
		System.out.println("Volume of Box1 is : "+vol);
		
		Box mybox2=new Box(2.0,4.0,6.0);
		/*mybox2.height=2.0;
		mybox2.width=4.0;
		mybox2.depth=6.0;*/
		vol=mybox2.height*mybox2.width*mybox2.depth;
		System.out.println("Box 2 volume: "+vol);
		
		

	}

}
