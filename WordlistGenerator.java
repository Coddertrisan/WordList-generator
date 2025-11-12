import java.io.*;
import java.lang.Thread;
import java.lang.reflect.Array;
import java.util.*;
public class Main {
	public static void main(String[] args)throws Exception{
		FileWriter fw=new FileWriter("Wordlist.txt");
		Scanner sc=new Scanner(System.in);
		String a[]={"Trisan","Biswas","17","01","08","2008"};
		System.out.println("Do you want to add some extra symbols like ' _ ' , '#' , '@' ");
		String st=sc.next();
		System.out.print("Generating your wordlist ");
		//corsur move
		String store="";
		boolean check=false;
		int sf=0;
		for(int t=1;t<=5;t++){
			Thread.sleep(500);
			System.out.print(".");
		}
		System.out.println(" ");
		System.out.print("Loading:- ");
		
		System.out.print("[");
		for(int k=1;k<=20;k++){
			if(k>=10){
				Thread.sleep(100);
			}
			else{
				Thread.sleep(500);
			}
			System.out.print("■");
		}
		System.out.print("]");
		System.out.println(" ");
		System.out.println(" ");
		if(st.equals("yes")){
			String ar[]={"_","-"};
			String arr[]={"#","@"};
		String s="";
		
		int r=0;
		for(int i=0;i<a.length;i++){
			
			for(int j=0;j<a.length;j++){
				for(int sy=0;sy<ar.length;sy++){
				for( int syy=0;syy<arr.length;syy++){
				if(a[i]==a[j]){
					
				}
				else{
					r++;
			s=a[i]+ar[sy]+a[j]+arr[syy];
			store+=s+",";
			Thread.sleep(50);
			System.out.println(r+")  "+s);
			fw.write("\n"+r+") "+s);
				}
					}
			}
			}
		}
		fw.close();
		System.out.println("No.of word list "+r);
		System.out.println("Your wordlist is ready go hacker.");
			System.out.println("[   Enter to sesrch   ]");
	String ss=sc.next();
	String[] part=store.split(",");
	for(int i=0;i<part.length;i++){
	if(ss.equals(part[i])){
		check=true;
		sf=i;
	}
	}
	if(check==true){
		System.out.println("Found at:- "+(sf+1));
	}
	else{
		System.out.println("Invalid Not Found Among The Given Details");
	}
		}
		else{
				String s;
		int re=0;
		for(int l=0;l<a.length;l++){
			for(int h=0;h<a.length;h++){
				if(a[l]==a[h]){
					
				}
				else{
					re++;
			s=a[l]+a[h];
			store+=s+",";
			Thread.sleep(100);
			System.out.println(re+")  "+s);
			fw.write("\n"+re+") "+s);
				}
			}
		}
		fw.close();
		System.out.println("No of word list "+re);
	System.out.println("Your wordlist is ready go hacker.");
	System.out.println("[   Enter to sesrch   ]");
	String ss=sc.next();
	String[] part=store.split(",");
	for(int i=0;i<part.length;i++){
	if(ss.equals(part[i])){
		check=true;
		sf=i;
	}
	}
	if(check==true){
		System.out.println("Found at:- "+(sf+1));
	}
	else{
		System.out.println("Invalid Not Found Among The Given Details");
	}
	
			}
	}
}