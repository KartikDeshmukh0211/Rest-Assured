package utilities;

import com.github.javafaker.Faker;

import payloads.User;

public class UserUtils {
    public static User createUserPayload(){
        Faker faker = new Faker();

        User user = new User();
        user.setId(faker.idNumber().hashCode());
        user.setUsername(faker.name().username());
        user.setFirstName(faker.name().firstName());
        user.setLastName(faker.name().lastName());
        user.setEmail(faker.internet().safeEmailAddress());
        user.setPassword(faker.internet().password(5, 10));
        user.setPhone(faker.phoneNumber().cellPhone());

        return user;
    }
}
