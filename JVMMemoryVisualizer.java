public class JVMMemoryVisualizer {

    /* =======================
       METHOD AREA VISUALIZER
       ======================= */
    static class User {

        static {
            System.out.println("[Method Area] User class loaded");
        }

        int age;

        User(int age) {
            this.age = age;
            System.out.println("[Heap] User object created | age = " + age);
        }
    }

    /* =======================
       STACK & STACK FRAME
       ======================= */
    static void methodA() {
        System.out.println("\n[Stack] Entering methodA()");
        int x = 10; // Local variable → Stack Frame
        System.out.println("[Stack Frame] methodA | local x = " + x);

        methodB();

        System.out.println("[Stack] Exiting methodA()");
    }

    static void methodB() {
        System.out.println("\n[Stack] Entering methodB()");

        // Simulated PC Register (instruction execution)
        System.out.println("[PC Register] Executing instruction 1");

        User u = new User(25); // Reference in stack, object in heap

        System.out.println("[PC Register] Executing instruction 2");

        u = null; // Object eligible for GC
        System.out.println("[Heap] User object eligible for Garbage Collection");

        System.out.println("[Stack] Exiting methodB()");
    }

    /* =======================
       THREAD DEMO
       ======================= */
    static void threadWork() {
        System.out.println("\n[Thread] Running in: " + Thread.currentThread().getName());
        methodA();
    }

    /* =======================
       MAIN METHOD
       ======================= */
    public static void main(String[] args) {

        System.out.println("========== JVM MEMORY AREA VISUALIZER ==========\n");

        // Thread info
        System.out.println("[Thread] Main thread: " + Thread.currentThread().getName());

        // Stack starts here
        System.out.println("\n[Stack] Entering main()");

        // Call stack demo
        methodA();

        // New thread → new Stack + PC Register
        Thread t = new Thread(() -> threadWork(), "Worker-Thread");
        t.start();

        try {
            t.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\n[Stack] Exiting main()");
        System.out.println("\n========== PROGRAM END ==========");
    }
}
