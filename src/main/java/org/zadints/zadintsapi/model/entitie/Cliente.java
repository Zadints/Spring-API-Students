package org.zadints.zadintsapi.model.entitie;

import org.zadints.zadintsapi.enums.Permission;

import java.time.LocalDate;
import java.util.UUID;

public class Cliente {

    private UUID uuid;
    private String username;
    private String mail;
    private String password;
    private String phone;
    private LocalDate birthDate;
    private Permission permission;

    public Cliente(UUID uuid, String username, String mail, String password, String phone, LocalDate birthDate, Permission permission) {
        this.uuid = uuid;
        this.username = username;
        this.mail = mail;
        this.password = password;
        this.phone = phone;
        this.birthDate = birthDate;
        this.permission = permission;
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

    public Permission getRole() {
        return permission;
    }
}
