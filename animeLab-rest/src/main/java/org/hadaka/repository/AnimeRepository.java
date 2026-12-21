package org.hadaka.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.hadaka.entity.Anime;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AnimeRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public AnimeRepository() {}

    public void save(Anime anime) {
        entityManager.persist(anime);
    }

    public Optional<Anime> findById(Long id) {
        return Optional.ofNullable(
                entityManager.find(Anime.class, id)
        );
    }


    public Optional<Anime> findByEmail(String email) {
        return entityManager.createQuery(
                        "SELECT a FROM Anime a WHERE a.email = :email", Anime.class)
                .setParameter("email", email)
                .getResultStream()
                .findFirst();
    }

    public List<Anime> findAll() {
        return entityManager
                .createQuery(
                        "SELECT a FROM Anime a ORDER BY a.id",
                        Anime.class
                )
                .getResultList();
    }

    public void delete(Anime anime) {
        entityManager.remove(
                entityManager.contains(anime) ? anime : entityManager.merge(anime)
        );
    }

    public void update(Anime anime){
        entityManager.merge(anime);
    }

}
