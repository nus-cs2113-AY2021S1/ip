package com.company;

import java.util.Scanner;

public class Main {

    public static void start(){
        printDashedLine();
        System.out.println("    Hello! I'm Duke");
        System.out.println("    What can I do for you?");
        printDashedLine();
    }

    private static void printDashedLine() {
        System.out.println("    ____________________________________________________________");
    }

    public static void exit(){
        printDashedLine();
        System.out.println("    Bye. Hope to see you again soon!");
        printDashedLine();
    }

    public static void handlesCommand(String command, TaskList list){

        printDashedLine();
        if (command.equals("list")) {
            list.printTaskList();
        } else if (command.contains("done")) {
            list.markAsDone(command);
        } else {
            list.addTask(command);
        }
        printDashedLine();
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        TaskList list = new TaskList();

        start();
        String command = in.nextLine();
        while (!command.equals("bye")) {
            handlesCommand(command,list);
            command = in.nextLine();
        }

        exit();

    }
}

