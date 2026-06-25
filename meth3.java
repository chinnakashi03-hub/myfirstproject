public class meth3 {
    // 1. Definition: This method takes a String argument but returns nothing (void)
    public static void printGreeting(String name) {
        System.out.println("Hello, " + name + "! Welcome to Java.");
        // The method performs an action (printing) but does not pass a value back
    }

    public static void main(String[] args) {
        String userName = "Alex";
        
        // 2. Execution: Calling the method and passing 'userName' as the argument
        printGreeting(userName); 
    }
}

    

