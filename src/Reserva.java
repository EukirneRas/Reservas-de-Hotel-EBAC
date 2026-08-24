/**
 * Representa uma reserva de hotel feita por um hóspede.
 *
 * A classe é responsável por armazenar os dados da reserva e por
 * garantir, através de validações nos setters/construtores, que
 * nenhuma reserva seja criada com dados inconsistentes
 * (ex.: dias de estadia menores que 1 ou diária negativa/zero).
 */
public class Reserva {

    // ----- Atributos (encapsulados: acesso somente via getters/setters) -----
    private String nomeHospede;
    private String tipoQuarto;
    private int numeroDias;
    private double valorDiaria;

    /**
     * Construtor completo.
     *
     * @param nomeHospede  nome do hóspede
     * @param tipoQuarto   tipo do quarto (ex.: Standard, Luxo, Presidencial)
     * @param numeroDias   quantidade de dias da estadia (mínimo 1)
     * @param valorDiaria  valor cobrado por dia (deve ser maior que 0)
     */
    public Reserva(String nomeHospede, String tipoQuarto, int numeroDias, double valorDiaria) {
        this.setNomeHospede(nomeHospede);
        this.setTipoQuarto(tipoQuarto);
        this.setNumeroDias(numeroDias);
        this.setValorDiaria(valorDiaria);
    }

    /**
     * Construtor reduzido (sobrecarga) — cadastro rápido apenas com nome
     * e tipo de quarto. Os demais campos recebem valores padrão válidos
     * (1 dia de estadia e diária de R$ 100,00), podendo ser ajustados
     * depois via setters.
     *
     * @param nomeHospede nome do hóspede
     * @param tipoQuarto  tipo do quarto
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
