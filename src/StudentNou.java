public class StudentNou {
    private String numeGrupa;
    private String numeStudent;
    private int anNastere;
    private String specialitatea;
    int notaTest1;
    int notaTest2;
    int notaExamen;

//    public StudentNou(String numeGrupa, String numeStudent, int anNastere, String specialitatea, int notaTest1, int notaTest2, int notaExamen) {
//        this.numeGrupa = numeGrupa;
//        this.numeStudent = numeStudent;
//        this.anNastere = anNastere;
//        this.specialitatea = specialitatea;
//        this.notaTest1 = notaTest1;
//        this.notaTest2 = notaTest2;
//        this.notaExamen = notaExamen;
//    }

    public String getNumeGrupa() {
        return numeGrupa;
    }

    public void setNumeGrupa(String numeGrupa) {
        this.numeGrupa = numeGrupa;
    }

    public String getNumeStudent() {
        return numeStudent;
    }

    public void setNumeStudent(String numeStudent) {
        this.numeStudent = numeStudent;
    }

    public int getAnNastere() {
        return anNastere;
    }

    public void setAnNastere(int anNastere) {
        this.anNastere = anNastere;
    }

    public String getSpecialitatea() {
        return specialitatea;
    }

    public void setSpecialitatea(String specialitatea) {
        this.specialitatea = specialitatea;
    }

    public String varsta() {
        int varsta = 2026 - anNastere;
        if (varsta > 0 && varsta < 99) {
            return "varsta: " + varsta + " ani";
        } else {
            return "Varsta invalida";
        }
    }


    public String afisareStudent() {
        return  numeGrupa   + "\n" +
                numeStudent + "\n" +
                varsta()    + "\n" +
                specialitatea + "\n" +
                mediaText()       + "\n" +
                promovareAn();
    }

    public void setNotaTest1(int notaTest1) {
        this.notaTest1 = notaTest1;
    }

    public void setNotaTest2(int notaTest2) {
        this.notaTest2 = notaTest2;
    }

    public void setNotaExamen(int notaExamen) {
        this.notaExamen = notaExamen;
    }

    public int media() {
        return (notaTest1 + notaTest2 + notaExamen)/3;
    }

    public String mediaText() {
        return "Nota medie anuala este: " + (notaTest1 + notaTest2 + notaExamen)/3;
    }

    public String promovareAn() {
       if (media()>9) {
            return ("Ai promovat cu succes anul!");
        } else {
            return ("Nu ai promovat anul, incearca anul viitor!");
        }
    }
}
