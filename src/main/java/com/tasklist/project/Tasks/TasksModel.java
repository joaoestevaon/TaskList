package com.tasklist.project.Tasks;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import com.tasklist.project.Tasks.Enums.Dificulty;
import com.tasklist.project.Type.TypeModel;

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

    @Column(name = "description")
    private String description;

    // create EnumDificulty
    @Column(name = "dificulty")
    private Dificulty dificulty;

    @Column(name = "status")
    private boolean status;

    @Column(name = "time")
    private double time;

    @ManyToOne
    @JoinColumn(name = "type_id")
    private TypeModel type;
}
