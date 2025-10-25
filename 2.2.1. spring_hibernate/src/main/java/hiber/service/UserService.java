package hiber.service;

import hiber.model.User;

import java.util.List;

public interface UserService {
    void addUserWithCar(User user);

    void add(User user);

    List<User> listUsers();

    User findUserByCarModelAndSeries(String model, int series);
}
