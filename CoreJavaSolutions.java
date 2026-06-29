import java.util.*;
import java.io.*;
import java.lang.reflect.*;
import java.net.http.*;
import java.net.URI;
import java.util.concurrent.*;
import java.util.stream.*;
import java.util.function.*;

// =============================================
// Q1: Hello World Program
// =============================================
class Q1_HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}

// =============================================
// Q2: Simple Calculator
// =============================================
class Q2_Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        double a = sc.nextDouble();
        System.out.print("Enter second number: ");
        double b = sc.nextDouble();
        System.out.print("Enter operation (+, -, *, /): ");
        char op = sc.next().charAt(0);

        double result;
        switch (op) {
            case '+': result = a + b; break;
            case '-': result = a - b; break;
            case '*': result = a * b; break;
            case '/':
                if (b == 0) { System.out.println("Cannot divide by zero"); return; }
                result = a / b; break;
            default: System.out.println("Invalid operator"); return;
        }
        System.out.println("Result: " + result);
        sc.close();
    }
}

// =============================================
// Q3: Even or Odd Checker
// =============================================
class Q3_EvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int n = sc.nextInt();
        System.out.println(n + " is " + (n % 2 == 0 ? "Even" : "Odd"));
        sc.close();
    }
}

// =============================================
// Q4: Leap Year Checker
// =============================================
class Q4_LeapYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a year: ");
        int year = sc.nextInt();
        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        System.out.println(year + " is " + (isLeap ? "a Leap Year" : "not a Leap Year"));
        sc.close();
    }
}

// =============================================
// Q5: Multiplication Table
// =============================================
class Q5_MultiTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
        sc.close();
    }
}

// =============================================
// Q6: Data Type Demonstration
// =============================================
class Q6_DataTypes {
    public static void main(String[] args) {
        int i = 42;
        float f = 3.14f;
        double d = 3.14159265;
        char c = 'A';
        boolean b = true;

        System.out.println("int: " + i);
        System.out.println("float: " + f);
        System.out.println("double: " + d);
        System.out.println("char: " + c);
        System.out.println("boolean: " + b);
    }
}

// =============================================
// Q7: Type Casting
// =============================================
class Q7_TypeCasting {
    public static void main(String[] args) {
        double d = 9.99;
        int fromDouble = (int) d;
        System.out.println("double to int: " + fromDouble);

        int x = 7;
        double fromInt = (double) x;
        System.out.println("int to double: " + fromInt);
    }
}

// =============================================
// Q8: Operator Precedence
// =============================================
class Q8_OperatorPrecedence {
    public static void main(String[] args) {
        int result1 = 10 + 5 * 2;
        System.out.println("10 + 5 * 2 = " + result1);  // 20

        int result2 = (10 + 5) * 2;
        System.out.println("(10 + 5) * 2 = " + result2); // 30

        int result3 = 10 + 4 / 2 - 1;
        System.out.println("10 + 4 / 2 - 1 = " + result3); // 11
    }
}

// =============================================
// Q9: Grade Calculator
// =============================================
class Q9_GradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks (0-100): ");
        int marks = sc.nextInt();

        String grade;
        if (marks >= 90) grade = "A";
        else if (marks >= 80) grade = "B";
        else if (marks >= 70) grade = "C";
        else if (marks >= 60) grade = "D";
        else grade = "F";

        System.out.println("Grade: " + grade);
        sc.close();
    }
}

// =============================================
// Q10: Number Guessing Game
// =============================================
class Q10_GuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int target = rand.nextInt(100) + 1;
        int guess;

        System.out.println("Guess a number between 1 and 100:");
        do {
            guess = sc.nextInt();
            if (guess < target) System.out.println("Too Low!");
            else if (guess > target) System.out.println("Too High!");
            else System.out.println("Correct!");
        } while (guess != target);
        sc.close();
    }
}

// =============================================
// Q11: Factorial Calculator
// =============================================
class Q11_Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative integer: ");
        int n = sc.nextInt();
        long factorial = 1;
        for (int i = 1; i <= n; i++) factorial *= i;
        System.out.println(n + "! = " + factorial);
        sc.close();
    }
}

// =============================================
// Q12: Method Overloading
// =============================================
class Q12_MethodOverloading {
    static int add(int a, int b) { return a + b; }
    static double add(double a, double b) { return a + b; }
    static int add(int a, int b, int c) { return a + b + c; }

    public static void main(String[] args) {
        System.out.println("add(2, 3) = " + add(2, 3));
        System.out.println("add(2.5, 3.5) = " + add(2.5, 3.5));
        System.out.println("add(1, 2, 3) = " + add(1, 2, 3));
    }
}

// =============================================
// Q13: Recursive Fibonacci
// =============================================
class Q13_Fibonacci {
    static int fibonacci(int n) {
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        System.out.println("Fibonacci(" + n + ") = " + fibonacci(n));
        sc.close();
    }
}

// =============================================
// Q14: Array Sum and Average
// =============================================
class Q14_ArraySumAvg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        int sum = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
            sum += arr[i];
        }

        System.out.println("Sum: " + sum);
        System.out.println("Average: " + (double) sum / n);
        sc.close();
    }
}

// =============================================
// Q15: String Reversal
// =============================================
class Q15_StringReversal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        String reversed = new StringBuilder(s).reverse().toString();
        System.out.println("Reversed: " + reversed);
        sc.close();
    }
}

// =============================================
// Q16: Palindrome Checker
// =============================================
class Q16_Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine().replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        String rev = new StringBuilder(s).reverse().toString();
        System.out.println(s.equals(rev) ? "Palindrome" : "Not a Palindrome");
        sc.close();
    }
}

// =============================================
// Q17: Class and Object Creation
// =============================================
class Car {
    String make, model;
    int year;

    Car(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    void displayDetails() {
        System.out.println(year + " " + make + " " + model);
    }
}

class Q17_CarDemo {
    public static void main(String[] args) {
        Car car1 = new Car("Toyota", "Camry", 2022);
        Car car2 = new Car("Honda", "Civic", 2021);
        car1.displayDetails();
        car2.displayDetails();
    }
}

// =============================================
// Q18: Inheritance
// =============================================
class Animal {
    void makeSound() {
        System.out.println("Some generic sound");
    }
}

class Dog extends Animal {
    @Override
    void makeSound() {
        System.out.println("Bark");
    }
}

class Q18_Inheritance {
    public static void main(String[] args) {
        Animal a = new Animal();
        Dog d = new Dog();
        a.makeSound();
        d.makeSound();
    }
}

// =============================================
// Q19: Interface Implementation
// =============================================
interface Playable {
    void play();
}

class Guitar implements Playable {
    public void play() { System.out.println("Playing Guitar"); }
}

class Piano implements Playable {
    public void play() { System.out.println("Playing Piano"); }
}

class Q19_Interface {
    public static void main(String[] args) {
        Playable g = new Guitar();
        Playable p = new Piano();
        g.play();
        p.play();
    }
}

// =============================================
// Q20: Try-Catch (Division by Zero)
// =============================================
class Q20_TryCatch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter dividend: ");
        int a = sc.nextInt();
        System.out.print("Enter divisor: ");
        int b = sc.nextInt();

        try {
            System.out.println("Result: " + (a / b));
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero");
        }
        sc.close();
    }
}

// =============================================
// Q21: Custom Exception
// =============================================
class InvalidAgeException extends Exception {
    InvalidAgeException(String msg) { super(msg); }
}

class Q21_CustomException {
    static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) throw new InvalidAgeException("Age must be 18 or above. Got: " + age);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        try {
            checkAge(age);
            System.out.println("Access granted");
        } catch (InvalidAgeException e) {
            System.out.println("Exception: " + e.getMessage());
        }
        sc.close();
    }
}

// =============================================
// Q22: File Writing
// =============================================
class Q22_FileWrite {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string to write: ");
        String text = sc.nextLine();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("output.txt"))) {
            bw.write(text);
            System.out.println("Data written to output.txt");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        sc.close();
    }
}

// =============================================
// Q23: File Reading
// =============================================
class Q23_FileRead {
    public static void main(String[] args) {
        try (BufferedReader br = new BufferedReader(new FileReader("output.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

// =============================================
// Q24: ArrayList Example
// =============================================
class Q24_ArrayList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<>();

        System.out.print("How many students? ");
        int n = sc.nextInt(); sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter name: ");
            names.add(sc.nextLine());
        }

        System.out.println("Student Names: " + names);
        sc.close();
    }
}

// =============================================
// Q25: HashMap Example
// =============================================
class Q25_HashMap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, String> map = new HashMap<>();

        System.out.print("How many entries? ");
        int n = sc.nextInt(); sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter ID: ");
            int id = sc.nextInt(); sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            map.put(id, name);
        }

        System.out.print("Enter ID to search: ");
        int searchId = sc.nextInt();
        System.out.println("Name: " + map.getOrDefault(searchId, "Not Found"));
        sc.close();
    }
}

// =============================================
// Q26: Thread Creation
// =============================================
class MyThread extends Thread {
    String msg;
    MyThread(String msg) { this.msg = msg; }

    public void run() {
        for (int i = 0; i < 3; i++) {
            System.out.println(msg + " - " + i);
        }
    }
}

class Q26_Threads {
    public static void main(String[] args) {
        MyThread t1 = new MyThread("Thread-1");
        MyThread t2 = new MyThread("Thread-2");
        t1.start();
        t2.start();
    }
}

// =============================================
// Q27: Lambda Expressions
// =============================================
class Q27_Lambda {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(Arrays.asList("Banana", "Apple", "Mango", "Cherry"));
        Collections.sort(list, (a, b) -> a.compareTo(b));
        System.out.println("Sorted: " + list);
    }
}

// =============================================
// Q28: Stream API
// =============================================
class Q28_StreamAPI {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> evens = nums.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println("Even numbers: " + evens);
    }
}

// =============================================
// Q29: Records (Java 16+)
// =============================================
record Person(String name, int age) {}

class Q29_Records {
    public static void main(String[] args) {
        List<Person> people = List.of(
            new Person("Alice", 25),
            new Person("Bob", 17),
            new Person("Charlie", 30)
        );

        System.out.println("Adults:");
        people.stream()
              .filter(p -> p.age() >= 18)
              .forEach(System.out::println);
    }
}

// =============================================
// Q30: Pattern Matching for switch (Java 21)
// =============================================
class Q30_PatternSwitch {
    static void checkType(Object obj) {
        String result = switch (obj) {
            case Integer i -> "Integer: " + i;
            case String s  -> "String: " + s;
            case Double d  -> "Double: " + d;
            default        -> "Unknown type";
        };
        System.out.println(result);
    }

    public static void main(String[] args) {
        checkType(42);
        checkType("Hello");
        checkType(3.14);
        checkType(true);
    }
}

// =============================================
// Q31: Basic JDBC Connection (MySQL)
// =============================================
/*
import java.sql.*;
class Q31_JDBCConnect {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root", pass = "password";

        Connection conn = DriverManager.getConnection(url, user, pass);
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM students");

        while (rs.next()) {
            System.out.println(rs.getInt("id") + " - " + rs.getString("name"));
        }
        conn.close();
    }
}
*/

// =============================================
// Q32: Insert and Update with JDBC
// =============================================
/*
import java.sql.*;
class StudentDAO {
    Connection conn;
    StudentDAO(Connection c) { this.conn = c; }

    void insertStudent(int id, String name) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("INSERT INTO students VALUES (?, ?)");
        ps.setInt(1, id); ps.setString(2, name);
        ps.executeUpdate();
        System.out.println("Inserted: " + name);
    }

    void updateStudent(int id, String newName) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("UPDATE students SET name=? WHERE id=?");
        ps.setString(1, newName); ps.setInt(2, id);
        ps.executeUpdate();
        System.out.println("Updated ID " + id + " to " + newName);
    }
}
*/

// =============================================
// Q33: JDBC Transaction Handling
// =============================================
/*
import java.sql.*;
class Q33_Transaction {
    public static void main(String[] args) throws Exception {
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/bank", "root", "pass");
        conn.setAutoCommit(false);
        try {
            PreparedStatement debit = conn.prepareStatement("UPDATE accounts SET balance = balance - ? WHERE id=?");
            debit.setDouble(1, 500); debit.setInt(2, 1);
            debit.executeUpdate();

            PreparedStatement credit = conn.prepareStatement("UPDATE accounts SET balance = balance + ? WHERE id=?");
            credit.setDouble(1, 500); credit.setInt(2, 2);
            credit.executeUpdate();

            conn.commit();
            System.out.println("Transfer successful");
        } catch (Exception e) {
            conn.rollback();
            System.out.println("Transfer failed. Rolled back.");
        }
        conn.close();
    }
}
*/

// =============================================
// Q34: Java Modules
// =============================================
/*
  File: com.utils/module-info.java
  module com.utils { exports com.utils; }

  File: com.utils/com/utils/Greeter.java
  package com.utils;
  public class Greeter {
      public static String greet(String name) { return "Hello, " + name; }
  }

  File: com.greetings/module-info.java
  module com.greetings { requires com.utils; }

  File: com.greetings/com/greetings/Main.java
  package com.greetings;
  import com.utils.Greeter;
  public class Main {
      public static void main(String[] args) {
          System.out.println(Greeter.greet("World"));
      }
  }
*/

// =============================================
// Q35: TCP Client-Server Chat
// =============================================
/*
// Server
import java.net.*;
import java.io.*;
class TCPServer {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(8080);
        System.out.println("Server waiting...");
        Socket client = ss.accept();
        BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
        PrintWriter out = new PrintWriter(client.getOutputStream(), true);
        String msg;
        Scanner sc = new Scanner(System.in);
        while ((msg = in.readLine()) != null) {
            System.out.println("Client: " + msg);
            out.println(sc.nextLine());
        }
    }
}

// Client
class TCPClient {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 8080);
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
        Scanner sc = new Scanner(System.in);
        while (true) {
            out.println(sc.nextLine());
            System.out.println("Server: " + in.readLine());
        }
    }
}
*/

// =============================================
// Q36: HTTP Client API (Java 11+)
// =============================================
/*
import java.net.http.*;
import java.net.URI;
class Q36_HTTPClient {
    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest req = HttpRequest.newBuilder()
            .uri(URI.create("https://api.github.com"))
            .header("User-Agent", "Java")
            .GET().build();
        HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
        System.out.println("Status: " + res.statusCode());
        System.out.println("Body: " + res.body());
    }
}
*/

// =============================================
// Q37: javap - Inspect Bytecode
// =============================================
/*
  Steps:
  1. Create a file Sample.java with any class
  2. Compile: javac Sample.java
  3. Inspect: javap -c Sample
  Output shows JVM instructions like:
     0: bipush 10
     2: istore_1
     3: return
*/

// =============================================
// Q38: Decompile a Class File
// =============================================
/*
  Steps:
  1. Compile a Java file: javac Hello.java
  2. Use CFR: java -jar cfr.jar Hello.class
  OR use JD-GUI: open Hello.class in the app
  You'll see decompiled Java source code
*/

// =============================================
// Q39: Reflection in Java
// =============================================
class Sample {
    public void greet(String name) {
        System.out.println("Hello, " + name);
    }
    public int add(int a, int b) {
        return a + b;
    }
}

class Q39_Reflection {
    public static void main(String[] args) throws Exception {
        Class<?> cls = Class.forName("Sample");
        Object obj = cls.getDeclaredConstructor().newInstance();

        Method[] methods = cls.getDeclaredMethods();
        for (Method m : methods) {
            System.out.println("Method: " + m.getName());
        }

        Method greet = cls.getDeclaredMethod("greet", String.class);
        greet.invoke(obj, "Kunnu");
    }
}

// =============================================
// Q40: Virtual Threads (Java 21)
// =============================================
class Q40_VirtualThreads {
    public static void main(String[] args) throws Exception {
        long start = System.currentTimeMillis();
        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < 100_000; i++) {
            Thread t = Thread.startVirtualThread(() -> {
                // Simulated task
            });
            threads.add(t);
        }

        for (Thread t : threads) t.join();

        long end = System.currentTimeMillis();
        System.out.println("100,000 virtual threads done in: " + (end - start) + "ms");
    }
}

// =============================================
// Q41: ExecutorService and Callable
// =============================================
class Q41_ExecutorCallable {
    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        List<Callable<Integer>> tasks = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            final int n = i;
            tasks.add(() -> {
                System.out.println("Task " + n + " running");
                return n * n;
            });
        }

        List<Future<Integer>> futures = executor.invokeAll(tasks);
        for (Future<Integer> f : futures) {
            System.out.println("Result: " + f.get());
        }

        executor.shutdown();
    }
}
