package com.example.employeemanager;


public class Employee {
    private int id;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String poste;
    private String departement;
    private String dateRecrutement;


    private boolean absent;


    public Employee(int id, String nom, String prenom, String email, String telephone,
                    String poste, String departement, String dateRecrutement, boolean absent) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
        this.poste = poste;
        this.departement = departement;
        this.dateRecrutement = dateRecrutement;
        this.absent = absent;
    }


    public String getNomComplet() {
        return prenom + " " + nom;
    }
    public String getInitiales() {
        String i1 = prenom.isEmpty() ? "" : prenom.substring(0, 1);
        String i2 = nom.isEmpty() ? "" : nom.substring(0, 1);
        return (i1 + i2).toUpperCase();
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getEmail() { return email; }
    public String getTelephone() { return telephone; }
    public String getPoste() { return poste; }
    public String getDepartement() { return departement; }
    public String getDateRecrutement() { return dateRecrutement; }
    public boolean isAbsent() { return absent; }

    public void setId(int id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public void setEmail(String email) { this.email = email; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public void setPoste(String poste) { this.poste = poste; }
    public void setDepartement(String departement) { this.departement = departement; }
    public void setDateRecrutement(String dateRecrutement) { this.dateRecrutement = dateRecrutement; }
    public void setAbsent(boolean absent) { this.absent = absent; }
}
