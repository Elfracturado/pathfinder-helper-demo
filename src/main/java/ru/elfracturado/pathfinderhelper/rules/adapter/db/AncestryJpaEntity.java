package ru.elfracturado.pathfinderhelper.rules.adapter.db;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.jpa.domain.AbstractPersistable;
import ru.elfracturado.pathfinderhelper.common.Attribute;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AncestryJpaEntity extends AbstractPersistable<Long> {
    @Column
    private String name;

    @Column
    private String code;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "ancestry_boosts", joinColumns = @JoinColumn(name = "ancestry_code"))
    @Enumerated(EnumType.STRING)
    @Column(name = "attribute")
    private Set<Attribute> boosts = new HashSet<>();

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "ancestry_flaws", joinColumns = @JoinColumn(name = "ancestry_code"))
    @Enumerated(EnumType.STRING)
    @Column(name = "attribute")
    private Set<Attribute> flaws = new HashSet<>();

    @Column
    private int freeBoosts;

}
