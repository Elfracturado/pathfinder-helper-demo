package ru.elfracturado.pathfinderhelper.rules.adapter.db;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AncestryRepository extends JpaRepository<AncestryJpaEntity, Long> {
    Optional<AncestryJpaEntity> findByCode(String code);
}
