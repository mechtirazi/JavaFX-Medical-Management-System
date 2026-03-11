package model;

public class PatientMed {
    private String refMed;
    private String cinPat;


    public PatientMed(String refMed, String cinPat) {
        this.refMed = refMed;
        this.cinPat = cinPat;
    }

    public String getRefMed() { return refMed; }
    public void setRefMed(String refMed) { this.refMed = refMed; }

    public String getCinPat() { return cinPat; }
    public void setCinPat(String cinPat) { this.cinPat = cinPat; }
}
