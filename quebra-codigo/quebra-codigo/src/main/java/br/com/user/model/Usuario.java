package br.com.user.model;

import br.com.user.model.enums.Role;
import br.com.user.model.enums.SubscriptionStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "usuarios", indexes = @Index(columnList = "nome", unique = true))
public class Usuario extends BaseEntity {

    @NotBlank @Size(max = 64)
    @Column(nullable = false, unique = true)
    private String nome; // nickname usado pelos jogos

    @Email @Size(max = 120)
    private String email; // opcional

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role = Role.USER; // adm = Role.ADMIN

    @Column(nullable = false)
    private int pontos = 0;

    @Column(nullable = false)
    private int moedas = 0;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SubscriptionStatus assinatura = SubscriptionStatus.NONE;

    // getters / setters
    public String getNome() {return nome;}
    public void setNome(String nome) {this.nome = nome;}
    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}
    public Role getRole() {return role;}
    public void setRole(Role role) {this.role = role;}
    public int getPontos() {return pontos;}
    public void setPontos(int pontos) {this.pontos = pontos;}
    public int getMoedas() {return moedas;}
    public void setMoedas(int moedas) {this.moedas = moedas;}
    public SubscriptionStatus getAssinatura() {return assinatura;}
    public void setAssinatura(SubscriptionStatus assinatura) {this.assinatura = assinatura;}
}