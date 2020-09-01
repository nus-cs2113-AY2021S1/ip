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
                    System.out.println((i+1) + "." + " " + List[i]);
                }
            }
            else{
                System.out.println(dashes);
                System.out.println("added: " + line);
                System.out.println(dashes);

                List[Count] = line;
                Count += 1;
            }
            }

        
        
        String outro = "Bye. Hope to see you again soon!";
        System.out.println(outro);
        System.out.println(dashes);
    }
}
