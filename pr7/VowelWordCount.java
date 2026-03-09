import java.util.*;
import java.io.*;
class VowelWordCount{

public static void main(String []args)throws IOException{
FileReader r = new FileReader("Sample.txt");
int vowels=0;
int words=0;
int a=0;
int c;
while((c = r.read())!= -1){
char s = (char)c;
if(s == 'a' || s == 'e' || s == 'i' || s == 'o' || s=='u'){

vowels +=1;
}
if(s == ' '){
words+=1;
}
if(s == 'a'){
a+=1;
}
}
System.out.println("Number of vowels in file"+vowels);
System.out.println("Number of words in file"+words);
System.out.println("Number of a in file"+a);
}
}
