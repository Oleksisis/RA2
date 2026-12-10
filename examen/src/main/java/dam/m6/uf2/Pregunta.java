package dam.m6.uf2;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "preguntes")
public class Pregunta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "pregunta", nullable = false)
    private String pregunta;

    @Column(name = "op1", nullable = false)
    private String op1;

    @Column(name = "op2", nullable = false)
    private String op2;

    @Column(name = "op3", nullable = false)
    private String op3;

    @Column(name = "op4", nullable = false)
    private String op4;

    @Column(name = "resposta", nullable = false)
    private int resposta;

    // Constructor buit (obligatori per a Hibernate)
    public Pregunta() {
    }

    public Pregunta(String pregunta, String op1, String op2, String op3, String op4, int resposta) {
        this.pregunta = pregunta;
        this.op1 = op1;
        this.op2 = op2;
        this.op3 = op3;
        this.op4 = op4;
        this.resposta = resposta;
    }

    public Pregunta(int id, String pregunta, String op1, String op2, String op3, String op4, int resposta) {
        this(pregunta, op1, op2, op3, op4, resposta);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPregunta() {
        return pregunta;
    }

    public void setPregunta(String pregunta) {
        this.pregunta = pregunta;
    }

    public String getOp1() {
        return op1;
    }

    public void setOp1(String op1) {
        this.op1 = op1;
    }

    public String getOp2() {
        return op2;
    }

    public void setOp2(String op2) {
        this.op2 = op2;
    }

    public String getOp3() {
        return op3;
    }

    public void setOp3(String op3) {
        this.op3 = op3;
    }

    public String getOp4() {
        return op4;
    }

    public void setOp4(String op4) {
        this.op4 = op4;
    }

    public int getResposta() {
        return resposta;
    }

    public void setResposta(int resposta) {
        this.resposta = resposta;
    }

    @Override
    public String toString() {
        return "Pregunta [id=" + id + ", pregunta=" + pregunta
                + ", op1=" + op1 + ", op2=" + op2 + ", op3=" + op3 + ", op4=" + op4
                + ", resposta=" + resposta + "]";
    }

    public static void add(Pregunta pregunta2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'add'");
    }
}