class HelloRunnable implements Runnable {
    public void run() {
        System.out.println("Hello World");
    }

    public static void main(String[] args) {
        Thread t = new Thread(new HelloRunnable());
        t.start();   // starts the thread
    }
}
