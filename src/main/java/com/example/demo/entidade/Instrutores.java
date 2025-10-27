package com.example.demo.entidade;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity // Classe que vira tabela no banco
public class Instrutores {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment
    private Long id_instrutores; // PK

    @Column(nullable = false, unique = true)
    private String nome;

    @Column(nullable = false)
    private int ra; 

    @Column(nullable = false)
    private String telefone; 

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String password; 


    
    public Instrutores(String nome, int ra, String telefone, String email, String password) {
    
        this.nome = nome;
        this.ra = ra;
        this.telefone = telefone;
        this.email = email;
        this.password = password;
    }

    public Long getId_instrutores() {
        return id_instrutores;
    }

    public void setId_instrutores(Long id_instrutores) {
        this.id_instrutores = id_instrutores;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getRa() {
        return ra;
    }

    public void setRa(Integer ra) {
        this.ra = ra;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
  
    
    
}
