package hiber;

import hiber.config.AppConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.sql.SQLException;
import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        UserService userService = context.getBean(UserService.class);


        Car car1 = new Car("BMW", 5);
        User user1 = new User("Alice", "Smith", "alice@mail.com");
        user1.setCar(car1);
        userService.addUserWithCar(user1);

        Car car2 = new Car("Audi", 8);
        User user2 = new User("Bob", "Jones", "bob@mail.com");
        user2.setCar(car2);
        userService.addUserWithCar(user2);

        userService.addUserWithCar(new User("Charlie", "Brown", "charlie@mail.com"));

        List<User> users = userService.listUsers();
        for (User user : users) {
            System.out.println("ID=" + user.getId() +
                    ", Name=" + user.getFirstName() + " " + user.getLastName() +
                    ", Email=" + user.getEmail() +
                    ", Car=" + (user.getCar() != null ? user.getCar().getModel() + " " + user.getCar().getSeries() : "НЕТ МАШИНЫ"));
        }

        User foundUser = userService.findUserByCarModelAndSeries("BMW", 5);

        if (foundUser != null) {
            System.out.println("Найден пользователь " + foundUser.getFirstName() + " на " + foundUser.getCar().getModel());
        } else {
            System.out.println("Пользователь не найден.");
        }
        context.close();
    }
}
