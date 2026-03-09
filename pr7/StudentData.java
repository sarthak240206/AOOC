import java.util.*;
import java.io.*;
class StudentData{

String name = "";
 int age;
 float weight = 0f;
 float height = 0f;
 String city = "";
 int Phoneno;
 
 public void takeinput(){
 Scanner sc = new Scanner(System.in);
 System.out.println("Enteer your name");
 name = sc.next();
 System.out.println("Enter age");
 age = sc.nextInt();
 System.out.println("Enter weight");
 weight = sc.nextFloat();
 System.out.println("Enter height");
 height = sc.nextFloat();
 System.out.println("Enter your city");
 city = sc.next();
 System.out.println("Enter Phone number");
 Phoneno = sc.nextInt();
 
 }


public static void main(String []args)throws IOException{
 
 DataOutputStream dout = new DataOutputStream(new FileOutputStream("StudentData.bin"));
 DataInputStream din = new DataInputStream(new FileInputStream("StudentData.bin"));
 StudentData d = new StudentData();
 d.takeinput();
 dout.writeUTF(d.name);
 dout.writeUTF(d.city);
 dout.writeInt(d.age);
 dout.writeFloat(d.weight);
 dout.writeFloat(d.height);
 dout.writeInt(d.Phoneno);
 
 String n = din.readUTF();
 String c = din.readUTF();
 int a = din.readInt();
 float w = din.readFloat();
 float h = din.readFloat();
 int p = din.readInt();

 System.out.println(n);
  System.out.println(c);
  System.out.println(a);
  System.out.println(w);
  System.out.println(h);
  System.out.println(p);
}
}
