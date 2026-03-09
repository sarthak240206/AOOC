import java.io.*;
class ReadData{
public static void main(String []args)throws IOException{
FileReader in = new FileReader("Sample.txt");
int c;
while((c = in.read()) != -1){
System.out.print((char)c);
}
in.close();
}
}
