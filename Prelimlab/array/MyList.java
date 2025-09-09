public class MyList {
    private String[] items;
    private int currentIndex;
    private int maxCapacity;

    public MyList(int size) {
        items = new String[size];
        maxCapacity = size;
        currentIndex = 0;
    }

    public void add(String value) {
        if (currentIndex < maxCapacity) {
            items[currentIndex] = value;
            currentIndex++;
        } else {
            System.out.println("List is full");
        }
    }

    public void remove(int index) {
        if (index >= 0 && index < currentIndex) {
            for (int a = index; a < currentIndex - 1; a++) {
                items[a] = items[a + 1];
            }
            currentIndex--;
        }
    }

    public void modify(int index, String newValue) {
        if (index >= 0 && index < currentIndex) {
            items[index] = newValue;
        }
    }

    public void display() {
        for (int i = 0; i < currentIndex; i++) {
            System.out.println("Item #" + (i + 1) + ": " + items[i]);
        }
    }

    public static void main(String[] args) {

        MyList list = new MyList(5);
        list.add("Juan");
        list.add("Maria");
        list.add("Pedro");
        list.display();
        list.add("Ana");
        list.display();
        list.modify(1, "Carlos");
        list.display();
        list.remove(0);
        list.display();
    }
}
