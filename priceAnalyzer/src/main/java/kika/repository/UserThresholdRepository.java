package kika.repository;

import kika.model.UserThreshold;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserThresholdRepository extends JpaRepository<UserThreshold, Long> {
    List<UserThreshold> findByProductId(Long userId);
    Optional<UserThreshold> findByUserIdAndProductId(Long userId, Long productId);
}
