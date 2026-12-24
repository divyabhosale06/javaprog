class ThreadExam
{
public static void main(String args[])
{
Thread t = Thread.currentThread();
System.out.println("Current thread is:"+t);
t.setName("Demo Thread2");
System.out.println("After changing the name os Thread is :" +t);
try {
for (int i=32 ; i<=95;i++)
{
System.out.println((char)i);
Thread.sleep(1000);
}
}
catch (InterruptedException e){
System.out.println("Thread interrrupted");
}
}
}

