import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuestionBank {

    private static final List<Question> questions = new ArrayList<>();
    private static int id = 1;

    private static void add(String level, String topic,
                            String code, String answer, int points) {

        questions.add(new Question(
                id++, level, topic, code, answer, points
        ));
    }

    static {
        generateEasy();
        generateMedium();
        generateHard();
    }

    // EASY QUESTIONS - 50

    private static void generateEasy() {

        for (int i = 1; i <= 5; i++) {

            add("Easy", "Basic Java",
                    "int a = " + i + ";\n"
                    + "int b = 5;\n"
                    + "System.out.println(a + b);",
                    String.valueOf(i + 5), 10);

            add("Easy", "If-Else",
                    "int n = " + i + ";\n"
                    + "if (n % 2 == 0)\n"
                    + "    System.out.println(\"Even\");\n"
                    + "else\n"
                    + "    System.out.println(\"Odd\");",
                    i % 2 == 0 ? "Even" : "Odd", 10);

            add("Easy", "Loops",
                    "int sum = 0;\n"
                    + "for (int j = 1; j <= " + i + "; j++) {\n"
                    + "    sum += j;\n"
                    + "}\n"
                    + "System.out.println(sum);",
                    String.valueOf(i * (i + 1) / 2), 10);

            add("Easy", "Arrays",
                    "int[] a = {" + i + ", " + (i + 1) + ", "
                    + (i + 2) + "};\n"
                    + "System.out.println(a[0]);",
                    String.valueOf(i), 10);

            add("Easy", "Strings",
                    "String s = \"Java\";\n"
                    + "System.out.println(s.length());",
                    "4", 10);

            add("Easy", "Strings",
                    "String s = \"java\";\n"
                    + "System.out.println(s.toUpperCase());",
                    "JAVA", 10);

            add("Easy", "OOP",
                    "class Student {\n"
                    + "    int marks = " + (i * 10) + ";\n"
                    + "}\n"
                    + "Student s = new Student();\n"
                    + "System.out.println(s.marks);",
                    String.valueOf(i * 10), 10);

            add("Easy", "Collections",
                    "ArrayList<Integer> list = new ArrayList<>();\n"
                    + "list.add(" + i + ");\n"
                    + "list.add(20);\n"
                    + "System.out.println(list.size());",
                    "2", 10);

            add("Easy", "Wrapper Classes",
                    "String s = \"" + (i * 10) + "\";\n"
                    + "int n = Integer.parseInt(s);\n"
                    + "System.out.println(n);",
                    String.valueOf(i * 10), 10);

            add("Easy", "Methods",
                    "static int square(int n) {\n"
                    + "    return n * n;\n"
                    + "}\n"
                    + "System.out.println(square(" + i + "));",
                    String.valueOf(i * i), 10);
        }
    }

    // MEDIUM QUESTIONS - 50

    private static void generateMedium() {

        for (int i = 1; i <= 5; i++) {

            add("Medium", "Strings",
                    "String s = \"Java\";\n"
                    + "s.concat(\" Programming\");\n"
                    + "System.out.println(s);",
                    "Java", 20);

            add("Medium", "StringBuilder",
                    "StringBuilder sb = new StringBuilder(\"Code\");\n"
                    + "sb.append(\"" + i + "\");\n"
                    + "System.out.println(sb);",
                    "Code" + i, 20);

            add("Medium", "2D Arrays",
                    "int[][] a = {{1, 2}, {3, " + i + "}};\n"
                    + "System.out.println(a[1][1]);",
                    String.valueOf(i), 20);

            add("Medium", "Inheritance",
                    "class A {\n"
                    + "    void show() { System.out.println(\"Parent\"); }\n"
                    + "}\n"
                    + "class B extends A {\n"
                    + "    void show() { System.out.println(\"Child\"); }\n"
                    + "}\n"
                    + "A obj = new B();\n"
                    + "obj.show();",
                    "Child", 20);

            add("Medium", "Static",
                    "class Test {\n"
                    + "    static int count = " + i + ";\n"
                    + "}\n"
                    + "Test a = new Test();\n"
                    + "Test b = new Test();\n"
                    + "Test.count++;\n"
                    + "System.out.println(a.count);",
                    String.valueOf(i + 1), 20);

            add("Medium", "Exception Handling",
                    "try {\n"
                    + "    int x = 10 / 0;\n"
                    + "    System.out.println(\"Hello\");\n"
                    + "} catch (ArithmeticException e) {\n"
                    + "    System.out.println(\"Error\");\n"
                    + "}",
                    "Error", 20);

            add("Medium", "Collections",
                    "HashSet<Integer> set = new HashSet<>();\n"
                    + "set.add(" + i + ");\n"
                    + "set.add(" + i + ");\n"
                    + "set.add(10);\n"
                    + "System.out.println(set.size());",
                    "2", 20);

            add("Medium", "Collections",
                    "TreeSet<Integer> set = new TreeSet<>();\n"
                    + "set.add(30);\n"
                    + "set.add(10);\n"
                    + "set.add(20);\n"
                    + "System.out.println(set.first());",
                    "10", 20);

            add("Medium", "HashMap",
                    "HashMap<String, Integer> map = new HashMap<>();\n"
                    + "map.put(\"A\", " + i + ");\n"
                    + "map.put(\"B\", 50);\n"
                    + "System.out.println(map.get(\"A\"));",
                    String.valueOf(i), 20);

            add("Medium", "Queue",
                    "Queue<Integer> q = new LinkedList<>();\n"
                    + "q.add(" + i + ");\n"
                    + "q.add(20);\n"
                    + "System.out.println(q.poll());",
                    String.valueOf(i), 20);
        }
    }

    // HARD QUESTIONS - 50

    private static void generateHard() {

        for (int i = 1; i <= 5; i++) {

            add("Hard", "Polymorphism",
                    "class Calc {\n"
                    + "    int add(int a, int b) { return a + b; }\n"
                    + "    int add(int a, int b, int c) {\n"
                    + "        return a + b + c;\n"
                    + "    }\n"
                    + "}\n"
                    + "Calc c = new Calc();\n"
                    + "System.out.println(c.add(" + i + ", 2, 3));",
                    String.valueOf(i + 5), 30);

            add("Hard", "Constructors",
                    "class Student {\n"
                    + "    int marks;\n"
                    + "    Student(int m) { marks = m; }\n"
                    + "}\n"
                    + "Student s = new Student(" + (i * 10) + ");\n"
                    + "System.out.println(s.marks + 5);",
                    String.valueOf(i * 10 + 5), 30);

            add("Hard", "2D Arrays",
                    "int[][] a = {{1, 2}, {3, 4}};\n"
                    + "int sum = 0;\n"
                    + "for (int r = 0; r < 2; r++) {\n"
                    + "    for (int c = 0; c < 2; c++) {\n"
                    + "        sum += a[r][c];\n"
                    + "    }\n"
                    + "}\n"
                    + "System.out.println(sum);",
                    "10", 30);

            add("Hard", "StringBuilder",
                    "StringBuilder sb = new StringBuilder(\"Java\");\n"
                    + "sb.insert(0, \"" + i + "\");\n"
                    + "System.out.println(sb);",
                    i + "Java", 30);

            add("Hard", "Exception Handling",
                    "try {\n"
                    + "    System.out.print(\"A\");\n"
                    + "} catch (Exception e) {\n"
                    + "    System.out.print(\"B\");\n"
                    + "} finally {\n"
                    + "    System.out.print(\"C\");\n"
                    + "}",
                    "AC", 30);

            add("Hard", "Collections",
                    "ArrayList<Integer> list = new ArrayList<>();\n"
                    + "list.add(10);\n"
                    + "list.add(20);\n"
                    + "list.add(30);\n"
                    + "list.remove(1);\n"
                    + "System.out.println(list);",
                    "[10, 30]", 30);

            add("Hard", "LinkedHashMap",
                    "LinkedHashMap<Integer, String> map = "
                    + "new LinkedHashMap<>();\n"
                    + "map.put(1, \"A\");\n"
                    + "map.put(2, \"B\");\n"
                    + "System.out.println(map.keySet());",
                    "[1, 2]", 30);

            add("Hard", "TreeMap",
                    "TreeMap<Integer, String> map = new TreeMap<>();\n"
                    + "map.put(30, \"C\");\n"
                    + "map.put(10, \"A\");\n"
                    + "map.put(20, \"B\");\n"
                    + "System.out.println(map.firstKey());",
                    "10", 30);

            add("Hard", "Custom Exceptions",
                    "try {\n"
                    + "    int age = " + (i + 15) + ";\n"
                    + "    if (age < 18) {\n"
                    + "        throw new Exception(\"Not eligible\");\n"
                    + "    }\n"
                    + "    System.out.println(\"Allowed\");\n"
                    + "} catch (Exception e) {\n"
                    + "    System.out.println(e.getMessage());\n"
                    + "}",
                    i + 15 < 18 ? "Not eligible" : "Allowed", 30);

            // Replacement for the Multithreading question
            add("Hard", "PriorityQueue",
                    "PriorityQueue<Integer> q = new PriorityQueue<>();\n"
                    + "q.add(30);\n"
                    + "q.add(10);\n"
                    + "q.add(20);\n"
                    + "System.out.println(q.poll());",
                    "10", 30);
        }
    }

    public static List<Question> getQuestions(String difficulty) {

        List<Question> selected = new ArrayList<>();

        for (Question q : questions) {
            if (q.getDifficulty().equalsIgnoreCase(difficulty)) {
                selected.add(q);
            }
        }

        Collections.shuffle(selected);

        return selected;
    }

    public static int getTotalQuestions() {
        return questions.size();
    }
}
