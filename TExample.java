class TExample extends Thread {
    public static void main(String args[]) {
        Texample obj = new Texample();
        
        // Pass the Runnable object and the thread name in double quotes
        Thread t1 = new Thread("My Thread1");
        Thread t2 = new Thread("My Thread2");
        
        t1.start();
        t2.start();
        
        System.out.println("Thread names are following:");
        System.out.println(t1.getName());
        System.out.println(t2.getName());
    }

    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName() + " is running.");
    }
}

