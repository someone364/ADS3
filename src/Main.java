import java.util.Random;

public class Main {
    public static void main(String[] args) {

        MyHashTable<MyTestingClass, String> table = new MyHashTable<>();
        Random rand = new Random();


        for (int i = 0; i < 10000; i++) {
            MyTestingClass key = new MyTestingClass(rand.nextInt(100000), "Name" + i);
            table.put(key, "Student" + i);
        }


        printBucketDistribution(table);
    }

    public static void printBucketDistribution(MyHashTable<?, ?> table) {

        System.out.println("Bucket distribution:");
        for (int i = 0; i < table.getM(); i++) {
            int count = table.getChainLength(i);
            System.out.println("Bucket " + i + ": " + count + " elements");
        }
    }
}