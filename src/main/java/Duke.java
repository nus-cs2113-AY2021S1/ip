import java.util.Scanner;

public class Duke {
    public static void main(String[] args) {
        String logo = " ____        _        \n"
                + "|  _ \\ _   _| | _____ \n"
                + "| | | | | | | |/ / _ \\\n"
                + "| |_| | |_| |   <  __/\n"
                + "|____/ \\__,_|_|\\_\\___|\n";
        System.out.println("Hello from\n" + logo);
        String dashes = "____________________________________________________________";

        String intro = "Hello! I'm Duke\n
     What can I do for you?";
        System.out.println(intro);
        System.out.println(dashes);
        task tasks[] = new task[100];
        int TN=0;

        while(true){
            String line;
            Scanner in = new Scanner(System.in);
            inp = in.nextLine();
            if(line.equals("bye")){
                break;
            }
            else{
                System.out.println(dashes);
                System.out.println(inp);
                System.out.println(dashes);
                TN++;
            }
            }

        
        
        String outro = "Bye. Hope to see you again soon!";
        System.out.println(outro);
        System.out.println(dashes);
    }
}
