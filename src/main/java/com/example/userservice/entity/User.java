package com.example.userservice.entity;

import com.example.userservice.enums.ActivityLevels;
import com.example.userservice.enums.Genders;
import com.example.userservice.enums.Goals;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "users")
@SQLDelete(sql = "UPDATE users SET is_deleted = true WHERE id = ?")
@SQLRestriction("is_deleted = false")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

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
    @Min(value = 50, message = "Рост не может быть меньше 50 см")
    @Max(value = 350, message = "Рост не может быть больше 350 см")
    @Column(nullable = false)
    private Integer height;

    @NotNull(message = "Вес обязателен")
    @Min(value = 30, message = "Вес не может быть меньше 30 кг")
    @Max(value = 500, message = "Вес не может быть больше 500 кг")
    @Column(nullable = false)
    private Integer weight;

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
}
