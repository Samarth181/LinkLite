package com.linklite.repository;

import com.linklite.model.Link;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface LinkRepository extends JpaRepository<Link, String> {

    List<Link> findByOwnerIdOrderByCreatedAtDesc(Long ownerId);

    List<Link> findAllByOrderByCreatedAtDesc();

    // One UPDATE statement, so two simultaneous clicks are both counted.
    @Modifying
    @Query("update Link l set l.clickCount = l.clickCount + 1 where l.code = :code")
    void incrementClicks(String code);
}
