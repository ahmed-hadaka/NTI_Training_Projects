package org.hadaka.animelabboot.repository;


import org.hadaka.animelabboot.entity.Anime;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AnimeRepository extends JpaRepository<Anime, Long> {
    @Query(value = "select * from animes where name like concat('%',:keyword,'%') or email like concat('%',:keyword,'%') ",nativeQuery = true)
    List<Anime> search(@Param("keyword")String keyword);
}
