package entities;

import entities.enums.NivelDeTrabalhador;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class Trabalhador {
    private String nome;
    private NivelDeTrabalhador level;
    private Double salarioBase;
    private Departamento departamento;

    private List<ContratoDeHoras> contratos = new ArrayList<>();

    public Trabalhador() {
    }


    public Trabalhador(String nome, NivelDeTrabalhador nivelDeTrabalhador, Double salarioBase, Departamento departamento) {
        this.nome = nome;
        this.level = nivelDeTrabalhador;
        this.salarioBase = salarioBase;
        this.departamento = departamento;
    }


    public String getName() {
        return nome;
    }

    public void setName(String name) {
        this.nome = nome;
    }

    public NivelDeTrabalhador getLevel() {
        return level;
    }

    public void setLevel(NivelDeTrabalhador level) {
        this.level = level;
    }

    public Double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(Double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }

    public List<ContratoDeHoras> getContratos() {
        return contratos;
    }

    public void adiconarContrato(ContratoDeHoras contrato) {
        contratos.add(contrato);

    }

    public void removerContrato(ContratoDeHoras contrato) {
        contratos.remove(contrato);
    }

    public double renda(int mes, int ano) {
        double soma = salarioBase;

        for (ContratoDeHoras c : contratos) {
            Calendar cal = Calendar.getInstance();
            cal.setTime(c.getDate());
            int c_Ano = cal.get(Calendar.YEAR);
            int c_Mes = cal.get(Calendar.MONTH) + 1;

            if (c_Ano == ano && c_Mes == mes) {
                soma += c.valorTotal();
            }
        }

        return soma;
    }
}
