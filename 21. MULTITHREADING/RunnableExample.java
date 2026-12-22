public class RunnableExample implements Runnable {
    @Override
    public void run() {
        System.out.println("Thread running using Runnable interface.");
    }

    public static void main(String[] args) {
        Thread t = new Thread(new RunnableExample());
        t.start();
    }
}
