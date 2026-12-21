package org.example.restapipractice.Repository;

import org.example.restapipractice.Entity.Task;
import org.example.restapipractice.Entity.User;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface TaskRepository extends JpaRepository<@NonNull Task, @NonNull Long> {
    List<Task> findAllByUser_Id(Long userId);
    Task findTaskByUser_Id(Long userId);
    Task findByUserIdAndId(Long userId, Long id);



    Long user(User user);
}
