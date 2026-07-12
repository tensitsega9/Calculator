public class Threads extends Thread{

    int delay;

    Threads(String kebede, int ahmed) {
        this.setName(kebede);
        this.delay = ahmed;
    }


    public void run() {
        for (int x = 0; x < 10; x++) {
            System.out.println("Message from thread: " + Thread.currentThread().getName());
            try {
                Thread.sleep(delay);
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().getName() + " it have error");
            }
        }
    }

    public static void main(String[] args) {

        System.out.println("This is the first lab to show how to use thread");

        Threads t1 = new Threads("Hello", 4000);
        Threads t2 =  new Threads("Hi", 3000);

        t1.start();
        t2.start();
    }
}
