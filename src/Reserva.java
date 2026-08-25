public class Reserva {

    // ----- Atributos (encapsulados: acesso somente via getters/setters) -----
    private String nomeHospede;
    private String tipoQuarto;
    private int numeroDias;
    private double valorDiaria;

    /**
     * Construtor
     */
    public Reserva(String nomeHospede, String tipoQuarto, int numeroDias, double valorDiaria) {
        this.setNomeHospede(nomeHospede);
        this.setTipoQuarto(tipoQuarto);
        this.setNumeroDias(numeroDias);
        this.setValorDiaria(valorDiaria);
    }

    /**
     * Sobrecarga
     */
    public Reserva(String nomeHospede, String tipoQuarto) {
        this(nomeHospede, tipoQuarto, 1, 100.0);
    }

    // ----------------------------- Getters -----------------------------

    public String getNomeHospede() {
        return this.nomeHospede;
    }

    public String getTipoQuarto() {
        return this.tipoQuarto;
    }

    public int getNumeroDias() {
        return this.numeroDias;
    }

    public double getValorDiaria() {
        return this.valorDiaria;
    }

    // ----------------------------- Setters -----------------------------
    // As validações de regra de negócio ficam centralizadas aqui, para que
    // tanto os construtores quanto qualquer alteração futura passem pelas
    // mesmas checagens (evita duplicação de código / boas práticas).

    public void setNomeHospede(String nomeHospede) {
        if (nomeHospede == null || nomeHospede.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do hóspede não pode ser vazio.");
        }
        this.nomeHospede = nomeHospede.trim();
    }

    public void setTipoQuarto(String tipoQuarto) {
        if (tipoQuarto == null || tipoQuarto.trim().isEmpty()) {
            throw new IllegalArgumentException("O tipo de quarto não pode ser vazio.");
        }
        this.tipoQuarto = tipoQuarto.trim();
    }

    public void setNumeroDias(int numeroDias) {
        if (numeroDias < 1) {
            throw new IllegalArgumentException("O número de dias não pode ser menor que 1.");
        }
        this.numeroDias = numeroDias;
    }

    public void setValorDiaria(double valorDiaria) {
        if (valorDiaria <= 0) {
            throw new IllegalArgumentException("O valor da diária não pode ser negativo ou zero.");
        }
        this.valorDiaria = valorDiaria;
    }

    // --------------------------- Regra de negócio ---------------------------

    /**
     * Calcula o valor total da hospedagem (dias x diária).
     *
     * @return valor total da reserva
     */
    public double calcularValorTotal() {
        return this.numeroDias * this.valorDiaria;
    }

    // ------------------------------ toString ------------------------------

    @Override
    public String toString() {
        return String.format(
                "Hóspede: %-20s | Quarto: %-13s | Dias: %2d | Diária: R$ %8.2f | Total: R$ %9.2f",
                this.nomeHospede, this.tipoQuarto, this.numeroDias, this.valorDiaria, this.calcularValorTotal());
    }
}
