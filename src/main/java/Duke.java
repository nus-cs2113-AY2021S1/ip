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

        String intro = "Hello! I'm Duke\nWhat can I do for you?";
        System.out.println(intro);
        System.out.println(dashes);
        String[] List = new String[100];
        String[] List2 = new String[100];
        int TN=0;
        int Count=0;
        while(true){
            String line;
            Scanner in = new Scanner(System.in);
            line = in.nextLine();
            if(line.equals("bye")){
                break;
            }
            if (line.equals("list")){
                for (int i = 0; i<Count; i++){
                    System.out.println((i+1) + "." + List2[i] + " " + List[i]);
                }
            }
            else if (line.split(" ")[0].equals("done")){
                int c = Integer.parseInt(line.split(" ")[1]);
                List2[c-1] = "[✓]";
                System.out.println("Nice! I've marked this task as done: ");
                System.out.println((c) + "." + List2[c-1] + " " + List[c-1]);
            }
            else{
                System.out.println(dashes);
                System.out.println("added: " + line);
                System.out.println(dashes);

                List[Count] = line;
                List2[Count] = "[✗]";
                Count += 1;
            }
            }

        
        
        String outro = "Bye. Hope to see you again soon!";
        System.out.println(outro);
        System.out.println(dashes);
    }
}
