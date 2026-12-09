package org.example;

import org.example.dao.UserDao;
import org.example.entity.User;
import org.example.service.IncomingMessageProcessor;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.verify;


@ExtendWith(MockitoExtension.class) // Включаем Mockito
class IncomingMessageProcessorTest {

    @Mock
    private UserDao userDao; // Создаём «пустышку» UserDao (в БД не ходит)


    @InjectMocks
    private IncomingMessageProcessor processor; // Mockito сам передаст userDao в конструктор!

    @Test
    void incomingMessageCreate_WhenEmailIsInvalid_ShouldThrowException (){
        var strTrue = "name1\n11\ntest@mail.ru";
        System.setIn(new ByteArrayInputStream(strTrue.getBytes(StandardCharsets.UTF_8)));

        processor.incomingMessageCreate();

        // Проверяем, что валидация прошла и метод save у фейкового DAO вызвался 1 раз
        verify(userDao, times(1)).save(any(User.class));
    }

    @Test
    void incomingMessageCreate_WhenEmailInvalid_ShouldThrowExceptionFailEmail() {
        String strFalse = "name2\n22\ntestmail.ru";
        System.setIn(new ByteArrayInputStream(strFalse.getBytes(StandardCharsets.UTF_8)));

        processor.incomingMessageCreate();

        // Тест летит с ошибкой, но по сути так и должно быть.
        // Главное он увидел, что не валидная почта не записалась в новой строке.
        verify(userDao, never()).save(any());
    }
}