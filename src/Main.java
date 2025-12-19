public class Main {

    public static void main(String[] args) {

        MyList<Integer> arrayList = new MyArrayList<>();

        MyList<Integer> linkedList = new MyLinkedList<>();

        arrayList.add(10);
        arrayList.add(20);
        arrayList.add(30);

        linkedList.add(100);
        linkedList.add(200);
        linkedList.add(300);

        System.out.println("ArrayList:");
        CustomIterator<Integer> it1 = arrayList.iterator();  // получаем итератор
        while (it1.hasNext()) {                              // пока есть следующий элемент
            System.out.println(it1.next());                  // выводим элемент
        }

        System.out.println("\nLinkedList:");
        CustomIterator<Integer> it2 = linkedList.iterator(); // получаем итератор
        while (it2.hasNext()) {
            System.out.println(it2.next());
        }
    }
}