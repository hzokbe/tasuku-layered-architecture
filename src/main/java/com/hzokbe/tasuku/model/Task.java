package com.hzokbe.tasuku.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import java.util.UUID;
import org.hibernate.annotations.UuidGenerator;

@Entity
public class Task extends PanacheEntityBase {
  @Id @GeneratedValue @UuidGenerator public UUID id;

  @Column(nullable = false)
  public String title;

  public String description;

  public Task() {}

  public Task(String title, String description) {
    this.title = title;

    this.description = description;
  }
}
