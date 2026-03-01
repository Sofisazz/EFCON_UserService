package com.example.userservice.entity;

import com.example.userservice.enums.ActivityLevels;
import com.example.userservice.enums.Genders;
import com.example.userservice.enums.Goals;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.util.List;

@Entity
@Table(name = "users")
@SQLDelete(sql = "UPDATE users SET is_deleted = true WHERE user_id = ?")
@SQLRestriction("is_deleted = false")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int userId;

    @NotBlank(message = "Имя обязательно")
    @Size(min = 2, max = 50, message = "Количество символов от 2 до 50")
    @Column(nullable = false, length = 50)
    private String name;

    @NotBlank(message = "Email обязателен")
    @Email(message = "Некорректный формат email")
    @Column(unique = true, nullable = false)
    private String email;

    @NotBlank(message = "Телефон обязателен")
    @Size(min = 2, max = 15, message = "Количество символов от 2 до 15")
    @Column(unique = true, length = 15)
    private String phone;

    @NotNull(message = "Возраст обязателен")
    @Min(value = 12, message = "Возраст не может быть меньше 12. Приложение 12+")
    @Max(value = 120, message = "Возраст не может быть больше 120")
    @Column(nullable = false)
    private Integer age;

    @NotNull(message = "Рост обязателен")
    @Min(value = 100, message = "Рост не может быть меньше 100 см")
    @Column(nullable = false)
    private Integer height;

    @NotNull(message = "Гендер обязателен")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Genders gender;

    @NotNull(message = "Уровень активности обязателен")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ActivityLevels activityLevel;

    @NotNull(message = "Цель обязательна")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Goals goal;

    @ElementCollection
    @CollectionTable(name="user_allergies", joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "allergy")
    private List<String> allergies;

    @ElementCollection
    @CollectionTable(name="user_unfavorite_foods", joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "unfavorite_food")
    private List<String> unfavoriteFoods;

    @ElementCollection
    @CollectionTable(name="user_food_triggers", joinColumns = @JoinColumn(name = "user_id"))
    @Column(name = "food_trigger")
    private List<String> foodTriggers;

    @Column(name = "is_deleted")
    private boolean isDeleted = false;

    public int getUserId() {
        return userId;
    }

    public String getName() { return name; }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Integer getHeight() {
        return height;
    }

    public void setHeight(Integer height) {
        this.height = height;
    }

    public ActivityLevels getActivityLevel() {
        return activityLevel;
    }

    public void setActivityLevel(ActivityLevels activityLevel) {
        this.activityLevel = activityLevel;
    }

    public Genders getGender() {
        return gender;
    }

    public void setGender(Genders gender) {
        this.gender = gender;
    }

    public Goals getGoal() {
        return goal;
    }

    public void setGoal(Goals goal) {
        this.goal = goal;
    }

    public List<String> getAllergies() {
        return allergies;
    }

    public void setAllergies(List<String> allergies) {
        this.allergies = allergies;
    }

    public List<String> getUnfavoriteFoods() {
        return unfavoriteFoods;
    }

    public void setUnfavoriteFoods(List<String> unfavoriteFoods) {
        this.unfavoriteFoods = unfavoriteFoods;
    }

    public List<String> getFoodTriggers() {
        return foodTriggers;
    }

    public void setFoodTriggers(List<String> foodTriggers) {
        this.foodTriggers = foodTriggers;
    }
}
