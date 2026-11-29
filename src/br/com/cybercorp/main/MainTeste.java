package br.com.cybercorp.main;

import br.com.cybercorp.model.Credencial;
import br.com.cybercorp.model.Departamento;
import br.com.cybercorp.model.Funcionario;
import br.com.cybercorp.model.SistemaSeguranca;
import br.com.cybercorp.model.Veiculo;

public class MainTeste {
    public static void main(String[] args) {
        // 1. Entidades
        Departamento depto = new Departamento("TI", "Tecnologia da Informação", 3);
        Funcionario func = new Funcionario("F-100", "Carlos Lima", depto);
        Veiculo carro = new Veiculo("ABC-1234", "Civic", func);

        // 2. Sistema com apenas 2 vagas
        SistemaSeguranca sistema = new SistemaSeguranca(2);

        // 3 e 4. Credencial original e clone (mesmo código, outro objeto)
        Credencial c1 = new Credencial("FFF-999", true, func);
        Credencial clone = new Credencial("FFF-999", true, func);

        // 5. Catraca: o mesmo funcionário duas vezes
        sistema.registrarCatraca(func);
        sistema.registrarCatraca(func);

        // 6. Cofre: original passa, clone é bloqueado
        sistema.acessarCofre(c1);
        sistema.acessarCofre(clone);

        // 7. Garagem: vaga 0 funciona, vaga 5 estoura o array
        sistema.estacionarVeiculo(carro, 0);
        sistema.estacionarVeiculo(carro, 5);
    }
}
