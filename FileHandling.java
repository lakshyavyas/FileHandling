package com.lakshya;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import com.calender.ConsoleInput;

public class FileHandling {
	
	
	static void filewrite() {
	try {
		FileOutputStream filestream= new FileOutputStream("D:\\java\\Fileeoperations\\src\\com\\lakshya\\first.txt");
		String str="This is Cdac 🤣🤣🤣🤣🤣🤣";
		filestream.write(str.getBytes());
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	
	
	
	}
	
	
	static byte[] fileread() {
		try {
			FileInputStream inFileStreamOBj=new FileInputStream("D:\\java\\Fileeoperations\\src\\com\\lakshya\\first.txt");
			
			try {
			 File filestream= new File("D:\\java\\Fileeoperations\\src\\com\\lakshya\\first.txt");
			int size=(int)filestream.length();
			byte[]data=new byte[size];
			inFileStreamOBj.read(data);
			System.out.println(new String(data));
			return data;
			
			
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		return null;
	}
	
	static byte[] encryption(byte[]b1,int len) {
		byte j;
		for(int i=0;i<len;i++) {
			j=b1[i];
			j=(byte)(j+10);
			b1[i]=j;
		}
		System.out.println(new String(b1));
		try {
			FileOutputStream fileout=new FileOutputStream("D:\\java\\Fileeoperations\\src\\com\\lakshya\\encrypted.enc");
			try {
				fileout.write(b1);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
		
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return b1;
		
	}
	
	
	
	static void  decryption(byte[]b1,int len) {
		byte j;byte[]arr;
		for(int i=0;i<len;i++) {
			j=b1[i];
			j=(byte)(j-10);
			b1[i]=j;
		}
		
		
		System.out.println(new String(b1));
		try {
			FileInputStream filein=new FileInputStream("D:\\java\\Fileeoperations\\src\\com\\lakshya\\encrypted.enc");
			
			File fileOBject=new File("D:\\java\\Fileeoperations\\src\\com\\lakshya\\encrypted.enc");
			
			int size=(int)fileOBject.length();
			arr=new byte[size];
			try {
				filein.read(arr);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
		
		
		
		
		
		
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			FileOutputStream fileOut=new FileOutputStream("D:\\java\\Fileeoperations\\src\\com\\lakshya\\encrypted.txt");
		
			try {
				fileOut.write(b1);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	//	return arr;
		
		
		
		
	}
	
public static void main(String args[]) {
	
	System.out.println("Enter your choice");
	System.out.println("1)fileWrite\n"
			+ "2)read From File\n"
			+ "3)Encrypt the file \n"
			+ "4)Decrypt The File");
	
	byte[]arr=new byte[100];
	int size = 0;

	int Choice;
	do {
		Choice=ConsoleInput.getInt();
		switch (Choice) {

		case 1: {
			filewrite();
			break;
		}
		case 2: {
			arr = fileread();
			size = arr.length;
			break;
		}
		case 3: {
			arr = encryption(arr, size);
			break;

		}

		case 4: {
			decryption(arr, size);

		}

		}
	} while (Choice!=4);
	
	

	
	
	
	//byte[]arr=new byte[100];
	//arr=encryption(arr,size);
	//decryption(arr,size);
	
	
}

}
