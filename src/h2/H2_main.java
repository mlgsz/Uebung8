package h2;

public class H2_main {

    public static void main(String[] args) {

        SimpleList myList = new SimpleList();

        myList.append(12);
        myList.append(45);
        myList.append(66);
        myList.append(12);
        myList.append(45);
        myList.append(60);

        System.out.println("Initial: " + myList); // 12,45,66,12,45,60


        boolean inserted = myList.insertAfter(45, 4);
        System.out.println("insertAfter(45,4) -> " + inserted + " => " + myList);


        Node found = myList.findFirst(45);
        System.out.println("findFirst(45) -> " + (found != null ? found.value : "null"));


        boolean deleted = myList.delete(45);
        System.out.println("delete(45) -> " + deleted + " => " + myList);


        Node first = myList.getFirst();
        Node last = myList.getLast();
        System.out.println("first: " + (first != null ? first.value : "null"));
        System.out.println("last: " + (last != null ? last.value : "null"));


        System.out.println("delete(999) -> " + myList.delete(999)); // false (nicht vorhanden)
        System.out.println("insertAfter(1000,5) -> " + myList.insertAfter(1000, 5)); // false


        SimpleList empty = new SimpleList();
        System.out.println("empty.getFirst() -> " + empty.getFirst()); // null
        System.out.println("empty.getLast() -> " + empty.getLast());   // null
    }
}
