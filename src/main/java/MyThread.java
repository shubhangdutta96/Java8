import java.awt.event.TextEvent;
import java.util.concurrent.*;

public class MyThread extends Thread{
    @Override
    public void run() {
        System.out.println("3 RUNNING");
        System.out.println(Thread.currentThread().getName());  // main thread is in sleep mode and MyThread is in RUNNABLE state
        try {
            Thread.sleep(2000);
        } catch(InterruptedException e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) throws InterruptedException {
//        System.out.println(Thread.currentThread().getName());
//        MyThread t1 = new MyThread();
//        System.out.println("1 " + t1.getState());  // NEW
//        t1.start();  // MyThread is RUNNING
//        System.out.println("2 " + t1.getState()); // RUNNING, there is no running state in Java, it is RUNNABLE
//        System.out.println("4 " + t1.getState());  // TIMED_WAITING
//        t1.join();  // waiting for the MyThread to finish
//        System.out.println("5 " + t1.getState());  // TERMINATED: MyThread is finished

        //// Using ExecutorService

        ThreadPoolExecutor executor = new ThreadPoolExecutor(
                2,
                4,
                10,
                TimeUnit.MINUTES,
                new ArrayBlockingQueue<>(2),
                new myCustomThreadFactory(),
                new customRejectHandler()
        );

        executor.allowCoreThreadTimeOut(true); // If this is set to true, core threads will be terminated if they are idle for the keep-alive time.

        for (int i=1; i<=10; i++) {

            int finalI = i;
            executor.submit(() -> {
                try {
                    Thread.sleep(2000);
                } catch(Exception _) {}

                System.out.println("Task " + finalI + " processed by: " + Thread.currentThread().getName());
            });
        }

        executor.shutdown();
    }
}

class myCustomThreadFactory implements ThreadFactory {

    @Override
    public Thread newThread(Runnable r) {
        Thread th = new Thread(r);
        th.setPriority(Thread.NORM_PRIORITY);
        th.setDaemon(false);
//        th.setName("MyCustomThread-" + th.getId());
        return th;
    }
}

class customRejectHandler implements RejectedExecutionHandler {

    @Override
    public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
        System.out.println("Task rejected: " + r.toString());
    }
}