package com.example.myapplication.models;

import com.google.gson.annotations.SerializedName;

public class Usuario {
    @SerializedName("id")
    private Long idUsuario;

    @SerializedName("nombre")
    private String nombre;

    @SerializedName("apellidos")
    private String apellidos;

    @SerializedName("username")
    private String username;

    @SerializedName("email")
    private String email;

    @SerializedName("password")
    private String passwordHash;

    @SerializedName("ciudadResidencia")
    private String ciudadResidencia;

    @SerializedName("codigoPostal")
    private String codigoPostal;

    @SerializedName("edad")
    private Integer edad;

    @SerializedName("peso")
    private Double peso;

    @SerializedName("estatura")
    private Double estatura;

    @SerializedName("nivelExperiencia")
    private String nivelExperiencia;

    @SerializedName("objetivos")
    private String objetivos;

    @SerializedName("idioma")
    private String idioma;

    public Usuario() {
    }

    public Usuario(Long idUsuario, String nombre, String apellidos, String username,
                   String email, String passwordHash, String ciudadResidencia,
                   String codigoPostal, Integer edad, Double peso, Double estatura,
                   String nivelExperiencia, String objetivos, String idioma) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.username = username;
        this.email = email;
        this.passwordHash = passwordHash;
        this.ciudadResidencia = ciudadResidencia;
        this.codigoPostal = codigoPostal;
        this.edad = edad;
        this.peso = peso;
        this.estatura = estatura;
        this.nivelExperiencia = nivelExperiencia;
        this.objetivos = objetivos;
        this.idioma = idioma;
    }

    public void actualizarDatosBiometricos(Double peso, Double estatura, String objetivos) {
        this.peso = peso;
        this.estatura = estatura;
        this.objetivos = objetivos;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getCiudadResidencia() {
        return ciudadResidencia;
    }

    public void setCiudadResidencia(String ciudadResidencia) {
        this.ciudadResidencia = ciudadResidencia;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public Double getEstatura() {
        return estatura;
    }

    public void setEstatura(Double estatura) {
        this.estatura = estatura;
    }

    public String getNivelExperiencia() {
        return nivelExperiencia;
    }

    public void setNivelExperiencia(String nivelExperiencia) {
        this.nivelExperiencia = nivelExperiencia;
    }

    public String getObjetivos() {
        return objetivos;
    }

    public void setObjetivos(String objetivos) {
        this.objetivos = objetivos;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }
}