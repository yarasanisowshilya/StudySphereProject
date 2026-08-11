package org.example.studysphere.repository;

import org.example.studysphere.entity.Highlight;
import org.example.studysphere.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface HighlightRepository extends JpaRepository<Highlight, Long> {

    List<Highlight> findByUser(User user);
    Optional<Highlight> findByIdAndUser(Long id, User user);
}