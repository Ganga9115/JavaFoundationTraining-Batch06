public class StringThreadDemo {

    public static void main(String[] args) throws InterruptedException {

        // String
        String name = "Java";
        name.concat(" Programming");

        System.out.println("String: " + name);

        // StringBuilder
        StringBuilder builder = new StringBuilder("Java");

        builder.append(" Programming");

        System.out.println("StringBuilder: " + builder);

        // StringBuffer
        StringBuffer buffer = new StringBuffer("Java");

        buffer.append(" Programming");

        System.out.println("StringBuffer: " + buffer);

        // Thread safety demonstration

        StringBuffer sharedBuffer = new StringBuffer();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                sharedBuffer.append("A");
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                sharedBuffer.append("B");
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("StringBuffer length: " + sharedBuffer.length());
    }
}