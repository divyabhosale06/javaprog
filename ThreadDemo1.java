class ThreadDemo1
{
public static void main(String args[])
{
Thread t = Thread.currentThread();
System.out.println("Current Thread is :" + t);
t.setName("Demo Thread");
System.out.println("After Changing the name of thread is :"+t);
try {
for(int i=100;i>=1;i--)
{
System.out.println(i);
Thread.sleep(500);
}
}
catch(InterruptedException e)
{
System.out.println("Thread interrupted");
}
}
} 

