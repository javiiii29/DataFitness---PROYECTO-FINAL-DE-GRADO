package com.example.myapplication.models;

public class Usuario {
    private Long idUsuario;
    private String nombre;
    private String apellidos;
    private String username;
    private String email;
    private String passwordHash;
    private String ciudadResidencia;
    private String codigoPostal;
    private int edad;
    private float peso;
    private float estatura;
    private String nivelExperiencia;
    private String objetivos;
    private String idioma;

    public Usuario() {
    }

    public Usuario(Long idUsuario, String nombre, String apellidos, String username,
                   String email, String passwordHash, String ciudadResidencia,
                   String codigoPostal, int edad, float peso, float estatura,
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

    public void actualizarDatosBiometricos(float peso, float estatura, String objetivos) {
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

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public float getPeso() {
        return peso;
    }

    public void setPeso(float peso) {
        this.peso = peso;
    }

    public float getEstatura() {
        return estatura;
    }

    public void setEstatura(float estatura) {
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
