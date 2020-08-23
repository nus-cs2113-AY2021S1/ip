package com.company;

import java.util.Scanner;

public class Main {

    public static void start(){
        System.out.println("    ____________________________________________________________");
        System.out.println("    Hello! I'm Duke");
        System.out.println("    What can I do for you?");
        System.out.println("    ____________________________________________________________");
    }

    public static void exit(){
        System.out.println("    ____________________________________________________________");
        System.out.println("    Bye. Hope to see you again soon!");
        System.out.println("    ____________________________________________________________");
    }

    public static  void echo(String message){
        System.out.println("     " + message);
    }

    public static void handlesCommand(String command){
        System.out.println("    ____________________________________________________________");
        echo(command);
        System.out.println("    ____________________________________________________________");
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        start();
        String command = in.nextLine();
        while (command.equals("bye")==false) {
            handlesCommand(command);
            command = in.nextLine();
        }

        exit();

    }
}

