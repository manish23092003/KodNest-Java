class printer implements Runnable{
    @Override
    public synchronized void run(){
        try {
            String threadName = Thread.currentThread().getName();
            System.out.println(threadName + " started using printer");
            Thread.sleep(3000);
            System.out.println(threadName + " is using printer");
            Thread.sleep(3000);
            System.out.println(threadName + " stopped using printer");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}