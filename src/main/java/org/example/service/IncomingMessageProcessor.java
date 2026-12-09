package org.example.service;

import org.example.dao.UserDao;
import org.example.entity.User;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.Scanner;

public class IncomingMessageProcessor {
    User user = new User();
    private static final Logger incomingLogger = LoggerFactory.
            getLogger(IncomingMessageProcessor.class);
    private final UserDao userDao;

    // Конструктор для тестов (сюда Mockito передаст @Mock)
    public IncomingMessageProcessor(UserDao userDao) {
        this.userDao = userDao;
    }

    // Обычный конструктор для работы программы
    public IncomingMessageProcessor() {
        this.userDao = new UserDao();
    }

    public void incomingMessageCreate(){
            var scannerItems = new Scanner(System.in);
            try {

                System.out.print("name: ");
                user.setName(scannerItems.nextLine());
                System.out.print("age: ");
                user.setAge(scannerItems.next());
                System.out.print("email: ");
                var emailValidation = scannerItems.next();
                if (mailValidate(emailValidation)){
                    user.setEmail(emailValidation);
                }
                user.setCreatedAt(LocalDateTime.now());
                userDao.save(user);
                incomingLogger.info("Юзер создан с: id {}, name {}",
                        user.getId(), user.getName());
            } catch (Exception e){
                incomingLogger.error("Произошла ошибка создания: {}", e);
            }
    }

    public User incomingMessageSelect(Long id){
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            incomingLogger.info("Юзер выведен с: id {}, name {}",
                    user.getId(), user.getName());
            return session.find(User.class, id);
        } catch (Exception e){
            incomingLogger.error("Произошла ошибка вывода данных: {}", e);
            return null;
        }
    }

    public void incomingMessageUpdate(){
        System.out.print("Что мы изменим? Писать нужно в " +
                "хормате - [id] [column name] [new value]: ");
        Scanner scanner = new Scanner(System.in);
        var values = scanner.nextLine().trim().split("\\s+");
        user.setId(Long.parseLong(values[0]));
        try (Session session = HibernateUtil.getSessionFactory().openSession()){
            var transaction = session.beginTransaction();
            User dBUser = session.find(User.class, values[0]);
            switch (values[1].toUpperCase()){
                case "AGE" -> dBUser.setAge(values[2]);
                case "NAME" -> dBUser.setName(values[2]);
                case "EMAIL" -> dBUser.setEmail(values[2]);
            }
            incomingLogger.info("Юзер id {}, name {} был изменен {} значением ",
                    user.getId(), user.getName(), values[2]);
            transaction.commit();
        }  catch (Exception e){
            incomingLogger.error("Произошла ошибка изменения данных: {}", e);
        }
    }

    public void incomingMessageDelete(String id){
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            var transaction = session.beginTransaction();
            User user = session.find(User.class, id);
            session.remove(user);
            incomingLogger.info("Юзер id {}, name {} был удален из таблицы",
                    user.getId(), user.getName());
            transaction.commit();
        } catch (Exception e){
            incomingLogger.error("Произошла ошибка удаления: {}", e);
        }
    }
    private boolean mailValidate (String str){
        boolean boolMailValidate = str.matches("^[/w.-]+@[/w.-]+//.+//w+$");
        return boolMailValidate;
    }
}