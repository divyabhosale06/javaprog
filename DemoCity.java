import java.util.*;
import java.io.*;
public class DemoCity
{
public static void main(String args[])throws Exception
{
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
ArrayList a = new ArrayList();
System.out.println("\n how many city");
int n= Integer.parseInt(br.readLine());
System.out.println("\nEnter the City Name :");
for(int i = 1; i<= n; i++)
{
a.add(br.readLine());
}
TreeSet tr = new TreeSet(a);
System.out.println("Sorted City names are : "+tr);
}
}

