package org.example;

public class HelpAnotation {
    public String help(){
        String textHelp = "Можете писать в любом регистре — каком захотите.\n"+
                "Create - Создает новую кортеж (строку)\n" +
                "Select [id] - Выводит кортеж (строку) по id\n" +
                "Update - [id] [column name] [new value] изменяет данные\n" +
                "записывать нужно данные именно в таком порядке, через пробел\n" +
                "Delete [id] - Удаляет кортеж (строку) по id\n" +
                "Exit - Выход из консольной программы";
        return textHelp;
    }
}
