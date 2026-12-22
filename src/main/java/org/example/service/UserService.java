package org.example.service;

import org.example.HelpAnotation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Scanner;

public class UserService {

    public void executiveMethod () {
        final Logger userDaoLogger = LoggerFactory.
                getLogger(UserService.class);
        System.out.println("Добро пожаловать!.\n" +
                "Пожалуйста, введите команду или введите Help " +
                "для ознакомления.");
        final String CREATE = "CREATE";
        final String SELECT = "SELECT";
        final String UPDATE = "UPDATE";
        final String DELETE = "DELETE";
        final String EXIT = "EXIT";
        final String HELP = new HelpAnotation().help();
        while (true) {
            Scanner mainScanner = new Scanner(System.in);
            String[] asd = mainScanner.nextLine().split(" ");
            if (asd.length < 2) {
                if (asd[0].toUpperCase().equals(CREATE)) {
                    IncomingMessageProcessor iMC = new IncomingMessageProcessor();
                    iMC.incomingMessageCreate();
                } else if (asd[0].toUpperCase().equals(UPDATE)) {
                    IncomingMessageProcessor iMU = new IncomingMessageProcessor();
                    iMU.incomingMessageUpdate();
                } else if (asd[0].toUpperCase().equals(EXIT)) {
                    userDaoLogger.info("Вы вышли из приложения");
                    return;
                } else if (asd[0].toUpperCase().equals("HELP")) {
                    System.out.println(HELP);
                }
            } else {

                if (asd[0].toUpperCase().equals(SELECT)) {
                    IncomingMessageProcessor iMS = new IncomingMessageProcessor();
                    var selectList = iMS.incomingMessageSelect(Long.parseLong(asd[1]));
                    System.out.printf("****************************************" +
                                    "*********************************%n" +
                                    "id\t|Age\t|Name\t|Email\t\t\t|Date_Time%n" +
                                    "%s\t|%s\t\t|%s\t|%s\t|%s\t", asd[1],
                            selectList.getAge(), selectList.getName(),
                            selectList.getEmail(), selectList.getCreatedAt());
                } else if (asd[0].toUpperCase().equals(DELETE)) {
                    IncomingMessageProcessor iMD = new IncomingMessageProcessor();
                    iMD.incomingMessageDelete(asd[1]);
                } else {
                    System.out.println("Unknown command");
                }
            }
        }
    }
}
