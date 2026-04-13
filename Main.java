Вот чистый код всех задач в одном файле. Я убрал все лишние текстовые пояснения, оставив только логику выбора и сами алгоритмы.

Java
import java.util.*;

public class Assignment2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        while (sc.hasNextInt()) {
            int choice = sc.nextInt();
            if (choice == 0) break;

            switch (choice) {
                case 1: solveTask1(sc); break;
                case 2: solveTask2(sc); break;
                case 3: solveTask3(sc); break;
                case 4: solveTask4(sc); break;
                case 5: solveTask5(sc); break;
                case 6: solveTask6(sc); break;
            }
        }
    }

    public static void solveTask1(Scanner sc) {
        int n = sc.nextInt();
        ArrayList<ArrayList<Integer>> lines = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int d = sc.nextInt();
            ArrayList<Integer> line = new ArrayList<>();
            for (int j = 0; j < d; j++) {
                line.add(sc.nextInt());
            }
            lines.add(line);
        }
        int q = sc.nextInt();
        for (int i = 0; i < q; i++) {
            int x = sc.nextInt();
            int y = sc.nextInt();
            if (x <= lines.size() && y <= lines.get(x - 1).size()) {
                System.out.println(lines.get(x - 1).get(y - 1));
            } else {
                System.out.println("ERROR!");
            }
        }
    }

    public static void solveTask2(Scanner sc) {
        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }
        int q = sc.nextInt();
        for (int i = 0; i < q; i++) {
            String op = sc.next();
            if (op.equalsIgnoreCase("Insert")) {
                list.add(sc.nextInt(), sc.nextInt());
            } else if (op.equalsIgnoreCase("Delete")) {
                list.remove(sc.nextInt());
            }
        }
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + (i == list.size() - 1 ? "" : " "));
        }
        System.out.println();
    }

    public static void solveTask3(Scanner sc) {
        int n = sc.nextInt();
        Deque<Integer> shelf = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            int op = sc.nextInt();
            if (op == 1) shelf.addFirst(sc.nextInt());
            else if (op == 2) shelf.addLast(sc.nextInt());
            else if (op == 3) System.out.println(shelf.pollFirst());
            else if (op == 4) System.out.println(shelf.pollLast());
        }
    }

    public static void solveTask4(Scanner sc) {
        int n = sc.nextInt();
        Stack<Integer> s = new Stack<>();
        for (int i = 0; i < n; i++) s.push(sc.nextInt());
        reverse(s);
        while (!s.isEmpty()) {
            System.out.print(s.pop() + " ");
        }
        System.out.println();
    }

    private static void reverse(Stack<Integer> s) {
        if (s.isEmpty()) return;
        int x = s.pop();
        reverse(s);
        insertAtBottom(s, x);
    }

    private static void insertAtBottom(Stack<Integer> s, int x) {
        if (s.isEmpty()) {
            s.push(x);
            return;
        }
        int temp = s.pop();
        insertAtBottom(s, x);
        s.push(temp);
    }

    public static void solveTask5(Scanner sc) {
        int n = sc.nextInt();
        Queue<Integer> students = new LinkedList<>();
        for (int i = 0; i < n; i++) students.add(sc.nextInt());
        
        Stack<Integer> samsas = new Stack<>();
        int[] tempSamsa = new int[n];
        for (int i = 0; i < n; i++) tempSamsa[i] = sc.nextInt();
        for (int i = n - 1; i >= 0; i--) samsas.push(tempSamsa[i]);

        int rotations = 0;
        while (!students.isEmpty() && rotations < students.size()) {
            if (students.peek().equals(samsas.peek())) {
                students.poll();
                samsas.pop();
                rotations = 0;
            } else {
                students.add(students.poll());
                rotations++;
            }
        }
        System.out.println(students.size());
    }

    public static void solveTask6(Scanner sc) {
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        
        for (int i = n / 2 - 1; i >= 0; i--) {
            minHeapify(arr, n, i);
        }
        System.out.println(Arrays.toString(arr));
    }

    private static void minHeapify(int[] arr, int n, int i) {
        int smallest = i;
        int l = 2 * i + 1;
        int r = 2 * i + 2;
        if (l < n && arr[l] < arr[smallest]) smallest = l;
        if (r < n && arr[r] < arr[smallest]) smallest = r;
        if (smallest != i) {
            int temp = arr[i];
            arr[i] = arr[smallest];
            arr[smallest] = temp;
            minHeapify(arr, n, smallest);
        }
    }
}
