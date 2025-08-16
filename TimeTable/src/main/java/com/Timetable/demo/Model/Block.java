package com.Timetable.demo.Model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;

@Entity
@Table
public class Block {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "BlockName")
    private String blockname;

    // ✅ Relation avec Institut
    @ManyToOne
    @JoinColumn(name = "institut_id") // nom de la colonne dans la table Block
//    @JsonIgnoreProperties("blocks")   // si tu ajoutes une liste de blocks dans Institut pour éviter la récursivité
    private Institut institut;

    public Block() {
    }

    public Block(String blockname) {
        this.blockname = blockname;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBlockname() {
        return blockname;
    }

    public void setBlockname(String blockname) {
        this.blockname = blockname;
    }

    public Institut getInstitut() {
        return institut;
    }

    public void setInstitut(Institut institut) {
        this.institut = institut;
    }
}
