package ch.zhaw.untitled_feature.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import ch.zhaw.untitled_feature.model.Message;

public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findBySpaceIdOrderBySentAtAsc(Long spaceId);

    boolean existsBySpaceIdAndSentAtAfter(Long spaceId, java.time.LocalDateTime lastVisited);

    List<Message> findBySenderId(Long senderId);
}