package com.tasklist.project.tasks;

import com.tasklist.project.tasks.Enums.Dificulty;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tb_tasks")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TasksModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    // create EnumDificulty
    @Column(name = "dificulty")
    private Dificulty dificulty;

    @Column(name = "status")
    private boolean status;

    @Column(name = "time")
    private double time;

    @ManyToOne
    @JoinColumn(name = "type_id")
    private Type type;
}
