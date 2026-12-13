package edu.project;

import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;

class ShipmentServiceMockitoTest {
    @Test
    void проверка_взаимодействия_с_хранилищем() {
        // Создаем моки через Mockito
        DeliveryTimeSource time = mock(DeliveryTimeSource.class);
        DeliveryRandomSource random = mock(DeliveryRandomSource.class);
        ShipmentRepository repo = mock(ShipmentRepository.class);

        // Настраиваем поведение
        when(time.hourOfDay()).thenReturn(12);
        when(random.isLucky()).thenReturn(false);

        ShipmentService service = new ShipmentService(time, random, repo);
        Shipment s = new Shipment(10, 100, false);
        service.register(s, new StandardTariff());

        // Проверяем, что метод save вызван ровно 1 раз
        verify(repo, times(1)).save(eq(s), anyDouble());
    }
}