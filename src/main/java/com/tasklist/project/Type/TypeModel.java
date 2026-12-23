package com.tasklist.project.Type;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import com.tasklist.project.Tasks.TasksModel;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tb_type")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TypeModel {

    @Column(name = "id")
    private Long id;

    @Column(name = "name")
    private String name;

    @OneToMany(mappedBy = "types")
    private List<TasksModel> tasks;
}
