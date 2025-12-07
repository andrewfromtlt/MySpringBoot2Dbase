package ru.novikov.MySpringBoot2Dbase.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "DISCIPLINES")
public class Discipline {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "name")
    private String name;

    @Column(name = "credit_count") // Количество зачетных единиц
    private int creditCount;

    @Column(name = "control_type") // Тип контроля (Экзамен или зачет)
    private String controlType;
}
