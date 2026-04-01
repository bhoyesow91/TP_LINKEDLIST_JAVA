class Salle {
    private static int auto_increment = 1;
    private int id;
    private String code;
    private String libelle;

    public Salle(String code, String libelle) {
        this.id = ++auto_increment;
        this.code = code;
        this.libelle = libelle;
    }
    public Salle() {
        this("", "");
    }
    public String toString() {
        return "Salle id : " + id + ", code : " + code + " libelle : " + libelle;
    }
    public int getId() {
        return id;
    }
    public String getCode() {
        return code;
    }
    public String getLibelle() {
        return libelle;
    }
    public void setCode(String code) {
        this.code = code;
    }
    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }
    public boolean equals(Object o) {
        Salle s = (Salle) o;
        return (this.id == s.id && this.code.equals(s.code)) && (this.libelle.equals(s.libelle));
    }
}