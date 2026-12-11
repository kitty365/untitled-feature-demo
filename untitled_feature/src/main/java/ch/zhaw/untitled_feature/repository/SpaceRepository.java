
package ch.zhaw.untitled_feature.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import ch.zhaw.untitled_feature.model.Space;

public interface SpaceRepository extends JpaRepository<Space, Long> {
    // Findet alle Spaces, bei denen die Artist-ID in der members-Liste vorkommt
    List<Space> findByMembers_Id(Long artistId);
}