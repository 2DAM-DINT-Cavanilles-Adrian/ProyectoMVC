package Modelo;

public class modelo {
    private int numeroUno;
    private int numeroDos;
    private int resultado;

    // Getters y Setters
    public int getNumeroUno() { return numeroUno; }
    public void setNumeroUno(int numeroUno) { this.numeroUno = numeroUno; }
    public int getNumeroDos() { return numeroDos; }
    public void setNumeroDos(int numeroDos) { this.numeroDos = numeroDos; }
    public int getResultado() { return resultado; }
    public void setResultado(int resultado) { this.resultado = resultado; }

    // Operaciones
    public int multiplicar() {
        this.resultado = this.numeroUno * this.numeroDos;
        return this.resultado;
    }

    public int sumar() {
        this.resultado = this.numeroUno + this.numeroDos;
        return this.resultado;
    }

    public int restar() {
        this.resultado = this.numeroUno - this.numeroDos;
        return this.resultado;
    }

    public int dividir() {
        this.resultado = this.numeroUno / this.numeroDos;
        return this.resultado;
    }
}