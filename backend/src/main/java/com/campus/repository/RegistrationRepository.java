package com.campus.repository;

import com.campus.model.Registration;
import com.campus.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface RegistrationRepository extends JpaRepository<Registration, Long> {
    List<Registration> findByStudent(User student);
    List<Registration> findByStudent_Id(Long studentId);
    Optional<Registration> findByQrToken(String qrToken);
    boolean existsByStudent_IdAndEvent_Id(Long studentId, Long eventId);
}
