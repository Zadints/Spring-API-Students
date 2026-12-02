package org.zadints.zadintsapi.model.entitie;

import org.zadints.zadintsapi.model.enums.Roles;

import java.time.LocalDate;
import java.util.UUID;

public class Cliente {

    private UUID uuid;
    private String username;
    private String mail;
    private String password;
    private String phone;
    private LocalDate birthDate;
    private Roles role;

    public Cliente(UUID uuid, String username, String mail, String password, String phone, LocalDate birthDate, Roles role) {
        this.uuid = uuid;
        this.username = username;
        this.mail = mail;
        this.password = password;
        this.phone = phone;
        this.birthDate = birthDate;
        this.role = role;
    }

    public UUID getUuid() {
        return uuid;
    }

    public String getUsername() {
        return username;
    }

    public String getMail() {
        return mail;
    }

    public String getPassword() {
        return password;
    }

    public String getPhone() {
        return phone;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public Roles getRole() {
        return role;
    }
}
