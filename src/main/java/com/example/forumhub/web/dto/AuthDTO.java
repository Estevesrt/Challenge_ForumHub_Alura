package com.example.forumhub.web.dto;

public class AuthDTO {
    private String login;
    private String senha;

    public AuthDTO() {}

    public AuthDTO(String login, String senha) {
        this.login = login;
        this.senha = senha;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String username() {
        return "";
    }

    public Object password() {

        return null;
    }
    }
