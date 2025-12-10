package com.example.colegiosapp.entity;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "instituciones")
public class Institucion {

    @Id
    @Column(name = "Id_Colegio")
    private Long id;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "localidad")
    private String localidad;

    @Column(name = "direccion_principal")
    private String direccionPrincipal;

    @Column(name = "correo")
    private String correo;

    @Column(name = "telefono")
    private String telefono;

    /**
     * Misión de la institución educativa. El gestor debe completar este campo
     * cuando registre la información de la institución por primera vez. Describe
     * el propósito y los valores fundamentales de la institución.
     */
    @Column(name = "mision")
    private String mision;

    /**
     * Visión de la institución educativa. El gestor debe completar este campo
     * al registrar la institución. Describe las aspiraciones a mediano y largo
     * plazo de la institución.
     */
    @Column(name = "vision")
    private String vision;

    /**
     * Grados académicos que ofrece la institución. Se almacena como una cadena
     * separada por comas (por ejemplo: "Primero,Segundo,Quinto"). Permite al
     * gestor indicar hasta qué grado llega la institución para que los padres
     * puedan conocer qué niveles se imparten.
     */
    @Column(name = "grados_academicos")
    private String gradosAcademicos;

    /**
     * Jornadas disponibles en la institución (diurna, nocturna, sabatina, jornada
     * completa, etc.), separadas por comas. Ayuda a los padres a conocer los
     * horarios ofrecidos por la institución.
     */
    @Column(name = "jornadas")
    private String jornadas;

    /**
     * Cupos disponibles por grado en formato de texto. Aunque en un diseño
     * robusto sería preferible una entidad separada para cada grado, este
     * atributo permite almacenar un resumen de los cupos por grado de forma
     * simplificada (ejemplo: "Primero:20,Segundo:15").
     */
    @Column(name = "cupos_por_grado")
    private String cuposPorGrado;

    public Institucion() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public String getDireccionPrincipal() {
        return direccionPrincipal;
    }

    public void setDireccionPrincipal(String direccionPrincipal) {
        this.direccionPrincipal = direccionPrincipal;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getMision() {
        return mision;
    }

    public void setMision(String mision) {
        this.mision = mision;
    }

    public String getVision() {
        return vision;
    }

    public void setVision(String vision) {
        this.vision = vision;
    }

    public String getGradosAcademicos() {
        return gradosAcademicos;
    }

    public void setGradosAcademicos(String gradosAcademicos) {
        this.gradosAcademicos = gradosAcademicos;
    }

    public String getJornadas() {
        return jornadas;
    }

    public void setJornadas(String jornadas) {
        this.jornadas = jornadas;
    }

    public String getCuposPorGrado() {
        return cuposPorGrado;
    }

    public void setCuposPorGrado(String cuposPorGrado) {
        this.cuposPorGrado = cuposPorGrado;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Institucion that = (Institucion) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}