package br.edu.poo.m0016;

import java.util.Scanner;
import br.edu.poo.m0016.dao.ClienteDAO;
import br.edu.poo.m0016.model.Cliente;
import br.edu.poo.m0016.service.ViaCepService;
import br.edu.poo.m0016.dao.VeiculoDAO;
import br.edu.poo.m0016.model.Veiculo;
import java.math.BigDecimal;
import br.edu.poo.m0016.dao.LocacaoDAO;
import br.edu.poo.m0016.model.Locacao;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Main {

    private static final ClienteDAO clienteDAO = new ClienteDAO();
    private static final VeiculoDAO veiculoDAO = new VeiculoDAO();
    private static final LocacaoDAO locacaoDAO = new LocacaoDAO();
    private static final ViaCepService viaCep = new ViaCepService();


    public static boolean validarCPF(String cpf) {

        cpf = cpf.replaceAll("\\D", "");

        if (!cpf.matches("\\d{11}")) {
            return false;
        }

        if (cpf.matches("(\\d)\\1{10}")) {
            return false;
        }

        int soma = 0;

        for (int i = 0; i < 9; i++) {
            soma += Character.getNumericValue(cpf.charAt(i)) * (10 - i);
        }

        int primeiroDigito = 11 - (soma % 11);

        if (primeiroDigito >= 10) {
            primeiroDigito = 0;
        }

        if (primeiroDigito != Character.getNumericValue(cpf.charAt(9))) {
            return false;
        }

        soma = 0;

        for (int i = 0; i < 10; i++) {
            soma += Character.getNumericValue(cpf.charAt(i)) * (11 - i);
        }

        int segundoDigito = 11 - (soma % 11);

        if (segundoDigito >= 10) {
            segundoDigito = 0;
        }

        return segundoDigito == Character.getNumericValue(cpf.charAt(10));
    }
    public static boolean validarNome(String nome) {
        return nome.matches("[\\p{L}\\p{M}]+([ '\\-][\\p{L}\\p{M}]+)*");
    }

    public static boolean validarTextoVeiculo(String texto) {
        return texto.matches("[\\p{L}\\p{M}0-9]+([ .'-][\\p{L}\\p{M}0-9]+)*");
    }

    public static boolean validarValorDiaria(BigDecimal valor) {
        return valor.compareTo(BigDecimal.ZERO) > 0
                && valor.compareTo(VALOR_MAXIMO_DIARIA) <= 0
                && valor.stripTrailingZeros().scale() <= 2;
    }

    private static final BigDecimal VALOR_MAXIMO_DIARIA =
            new BigDecimal("99999999.99");

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int opcao;

        do {
            System.out.println("\n===== SISTEMA DE LOCAÇÃO DE VEÍCULOS =====");
            System.out.println("1 - Gerenciar clientes");
            System.out.println("2 - Gerenciar veículos");
            System.out.println("3 - Gerenciar locações");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {

                    case 1:
                        menuClientes(scanner);
                        break;

                    case 2:
                        menuVeiculos(scanner);
                        break;

                    case 3:
                        menuLocacoes(scanner);
                        break;

                    case 0:
                        System.out.println("Encerrando o sistema...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (NumberFormatException erro) {
                opcao = -1;
                System.out.println("Digite apenas números!");
            }

        } while (opcao != 0);

        scanner.close();
    }

    public static void menuClientes(Scanner scanner) {

        int opcao;

        do {
            System.out.println("\n===== GERENCIAMENTO DE CLIENTES =====");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Listar clientes");
            System.out.println("3 - Atualizar cliente");
            System.out.println("4 - Excluir cliente");
            System.out.println("5 - Consultar CEP");
            System.out.println("0 - Voltar ao menu principal");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {

                    case 1:
                        cadastrarCliente(scanner);
                        break;

                    case 2:
                        listarClientes();
                        break;

                    case 3:
                        atualizarCliente(scanner);
                        break;

                    case 4:
                        excluirCliente(scanner);
                        break;

                    case 5:
                        consultarCep(scanner);
                        break;

                    case 0:
                        System.out.println("Voltando ao menu principal...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (NumberFormatException erro) {
                opcao = -1;
                System.out.println("Digite apenas números!");
            }

        } while (opcao != 0);
    }

    public static void menuVeiculos(Scanner scanner) {

        int opcao;

        do {
            System.out.println("\n===== GERENCIAMENTO DE VEÍCULOS =====");
            System.out.println("1 - Cadastrar veículo");
            System.out.println("2 - Listar veículos");
            System.out.println("3 - Atualizar veículo");
            System.out.println("4 - Excluir veículo");
            System.out.println("0 - Voltar ao menu principal");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {

                    case 1:
                        cadastrarVeiculo(scanner);
                        break;

                    case 2:
                        listarVeiculos();
                        break;

                    case 3:
                        atualizarVeiculo(scanner);
                        break;

                    case 4:
                        excluirVeiculo(scanner);
                        break;

                    case 0:
                        System.out.println("Voltando ao menu principal...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (NumberFormatException erro) {
                opcao = -1;
                System.out.println("Digite apenas números!");
            }

        } while (opcao != 0);
    }

    public static void menuLocacoes(Scanner scanner) {

        int opcao;

        do {
            System.out.println("\n===== GERENCIAR LOCAÇÕES =====");
            System.out.println("1 - Cadastrar locação");
            System.out.println("2 - Listar locações");
            System.out.println("3 - Atualizar locação");
            System.out.println("4 - Excluir locação");
            System.out.println("0 - Voltar");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1:
                        cadastrarLocacao(scanner);
                        break;

                    case 2:
                        listarLocacoes();
                        break;

                    case 3:
                        atualizarLocacao(scanner);
                        break;

                    case 4:
                        excluirLocacao(scanner);
                        break;

                    case 0:
                        System.out.println("Voltando ao menu principal...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (NumberFormatException erro) {
                opcao = -1;
                System.out.println("Digite apenas números!");
            }

        } while (opcao != 0);
    }



    public static void cadastrarLocacao(Scanner scanner) {

        System.out.println("\n===== CADASTRO DE LOCAÇÃO =====");

        // Validação do ID do cliente
        int idCliente;

        while (true) {
            try {
                System.out.print("ID do cliente: ");
                idCliente = Integer.parseInt(scanner.nextLine());

                if (idCliente <= 0) {
                    System.out.println("Informe um ID válido!");
                    continue;
                }

                break;

            } catch (NumberFormatException erro) {
                System.out.println("Informe um número inteiro válido!");
            }
        }

        // Validação do ID do veículo
        int idVeiculo;

        while (true) {
            try {
                System.out.print("ID do veículo: ");
                idVeiculo = Integer.parseInt(scanner.nextLine());

                if (idVeiculo <= 0) {
                    System.out.println("Informe um ID válido!");
                    continue;
                }

                break;

            } catch (NumberFormatException erro) {
                System.out.println("Informe um número inteiro válido!");
            }
        }

        // Verifica se o cliente existe
        Cliente clienteEncontrado = null;

        for (Cliente cliente : clienteDAO.listarTodos()) {
            if (cliente.getIdCliente() == idCliente) {
                clienteEncontrado = cliente;
                break;
            }
        }

        if (clienteEncontrado == null) {
            System.out.println("Cliente não encontrado!");
            return;
        }

        // Verifica se o veículo existe
        Veiculo veiculoEncontrado = null;

        for (Veiculo veiculo : veiculoDAO.listarTodos()) {
            if (veiculo.getIdVeiculo() == idVeiculo) {
                veiculoEncontrado = veiculo;
                break;
            }
        }

        if (veiculoEncontrado == null) {
            System.out.println("Veículo não encontrado!");
            return;
        }

        // Verifica a disponibilidade do veículo
        if (!veiculoEncontrado.isDisponivel()) {
            System.out.println("Este veículo não está disponível para locação!");
            return;
        }

        // Validação da data de início
        LocalDate dataInicio;

        while (true) {
            try {
                System.out.print("Data de início (AAAA-MM-DD): ");
                dataInicio = LocalDate.parse(scanner.nextLine().trim());

                if (dataInicio.isBefore(LocalDate.now())) {
                    System.out.println("A data de início não pode estar no passado!");
                    continue;
                }

                break;

            } catch (java.time.format.DateTimeParseException erro) {
                System.out.println("Data inválida! Utilize o formato AAAA-MM-DD.");
            }
        }

        // Validação da data de término
        LocalDate dataFim;
        long quantidadeDias;
        BigDecimal valorTotal;

        while (true) {
            try {
                System.out.print("Data de término (AAAA-MM-DD): ");
                dataFim = LocalDate.parse(scanner.nextLine().trim());

                if (dataFim.isBefore(dataInicio)) {
                    System.out.println(
                            "A data de término não pode ser anterior à data de início!"
                    );
                    continue;
                }

                // Calcula a quantidade de dias
                quantidadeDias = ChronoUnit.DAYS.between(dataInicio, dataFim) + 1;

                // Calcula o valor total
                valorTotal = veiculoEncontrado.getValorDiaria()
                        .multiply(BigDecimal.valueOf(quantidadeDias));

                // Verifica o limite do banco de dados
                if (valorTotal.compareTo(VALOR_MAXIMO_DIARIA) > 0) {
                    System.out.println(
                            "O valor total da locação ultrapassa o limite permitido!"
                    );
                    System.out.println("Informe uma data de término menor.");
                    continue;
                }

                break;

            } catch (java.time.format.DateTimeParseException erro) {
                System.out.println("Data inválida! Utilize o formato AAAA-MM-DD.");
            }
        }

        // Exibe o resumo da locação
        System.out.println("\n===== RESUMO DA LOCAÇÃO =====");
        System.out.println("Cliente: " + clienteEncontrado.getNome());
        System.out.println("Veículo: " + veiculoEncontrado.getMarca()
                + " " + veiculoEncontrado.getModelo());
        System.out.println("Quantidade de dias: " + quantidadeDias);
        System.out.println("Valor da diária: R$ " + veiculoEncontrado.getValorDiaria());
        System.out.println("Valor total: R$ " + valorTotal);

        // Atualiza a disponibilidade do veículo
        veiculoEncontrado.setDisponivel(false);

        boolean veiculoAtualizado = veiculoDAO.atualizar(veiculoEncontrado);

        if (!veiculoAtualizado) {
            System.out.println("Erro ao atualizar a disponibilidade do veículo.");
            return;
        }

        // Cria e cadastra a locação
        Locacao locacao = new Locacao(
                idCliente,
                idVeiculo,
                dataInicio,
                dataFim,
                valorTotal
        );

        boolean sucesso = locacaoDAO.cadastrar(locacao);

        if (sucesso) {
            System.out.println("\nLocação cadastrada com sucesso!");
            System.out.println("O veículo agora está indisponível.");
        } else {

            // Devolve a disponibilidade caso o cadastro falhe
            veiculoEncontrado.setDisponivel(true);
            veiculoDAO.atualizar(veiculoEncontrado);

            System.out.println("\nNão foi possível cadastrar a locação.");
        }
    }



    public static void listarLocacoes() {

        System.out.println("\n===== LOCAÇÕES CADASTRADAS =====");

        for (Locacao locacao : locacaoDAO.listarTodos()) {

            System.out.println("ID da locação: " + locacao.getIdLocacao());
            System.out.println("ID do cliente: " + locacao.getIdCliente());
            System.out.println("ID do veículo: " + locacao.getIdVeiculo());
            System.out.println("Data de início: " + locacao.getDataInicio());
            System.out.println("Data de término: " + locacao.getDataFim());
            System.out.println("Valor total: R$ " + locacao.getValorTotal());
            System.out.println("Status: " + locacao.getStatus());

            System.out.println("-------------------------------");
        }
    }



    public static void atualizarLocacao(Scanner scanner) {

        System.out.println("\n===== ATUALIZAR LOCAÇÃO =====");

        // Validação do ID
        int id;

        while (true) {
            try {
                System.out.print("Digite o ID da locação: ");
                id = Integer.parseInt(scanner.nextLine());

                if (id <= 0) {
                    System.out.println("Informe um ID válido!");
                    continue;
                }

                break;

            } catch (NumberFormatException erro) {
                System.out.println("Informe um número inteiro válido!");
            }
        }

        // Busca a locação
        Locacao locacaoEncontrada = null;

        for (Locacao locacao : locacaoDAO.listarTodos()) {
            if (locacao.getIdLocacao() == id) {
                locacaoEncontrada = locacao;
                break;
            }
        }

        if (locacaoEncontrada == null) {
            System.out.println("Locação não encontrada!");
            return;
        }

        // Busca o veículo relacionado
        Veiculo veiculoEncontrado = null;

        for (Veiculo veiculo : veiculoDAO.listarTodos()) {
            if (veiculo.getIdVeiculo() == locacaoEncontrada.getIdVeiculo()) {
                veiculoEncontrado = veiculo;
                break;
            }
        }

        if (veiculoEncontrado == null) {
            System.out.println("Veículo da locação não encontrado!");
            return;
        }

        // Validação da data de início
        LocalDate dataInicio;

        while (true) {
            try {
                System.out.print("Nova data de início (AAAA-MM-DD): ");
                dataInicio = LocalDate.parse(scanner.nextLine().trim());

                if (dataInicio.isBefore(LocalDate.now())) {
                    System.out.println("A data de início não pode estar no passado!");
                    continue;
                }

                break;

            } catch (java.time.format.DateTimeParseException erro) {
                System.out.println("Data inválida! Utilize o formato AAAA-MM-DD.");
            }
        }

        // Validação da data de término e do valor total
        LocalDate dataFim;
        long dias;
        BigDecimal valorTotal;

        while (true) {
            try {
                System.out.print("Nova data de término (AAAA-MM-DD): ");
                dataFim = LocalDate.parse(scanner.nextLine().trim());

                if (dataFim.isBefore(dataInicio)) {
                    System.out.println(
                            "A data de término não pode ser anterior à data de início!"
                    );
                    continue;
                }

                // Calcula a quantidade de dias
                dias = ChronoUnit.DAYS.between(dataInicio, dataFim) + 1;

                // Calcula o valor total
                valorTotal = veiculoEncontrado.getValorDiaria()
                        .multiply(BigDecimal.valueOf(dias));

                // Verifica o limite do banco de dados
                if (valorTotal.compareTo(VALOR_MAXIMO_DIARIA) > 0) {
                    System.out.println(
                            "O valor total ultrapassa o limite permitido pelo banco de dados!"
                    );
                    System.out.println("Informe uma data de término menor.");
                    continue;
                }

                break;

            } catch (java.time.format.DateTimeParseException erro) {
                System.out.println("Data inválida! Utilize o formato AAAA-MM-DD.");
            }
        }

        // Atualiza os dados somente após todas as validações
        locacaoEncontrada.setDataInicio(dataInicio);
        locacaoEncontrada.setDataFim(dataFim);
        locacaoEncontrada.setValorTotal(valorTotal);

        // Atualização no banco de dados
        boolean sucesso = locacaoDAO.atualizar(locacaoEncontrada);

        if (sucesso) {
            System.out.println("\nLocação atualizada com sucesso!");
            System.out.println("Quantidade de dias: " + dias);
            System.out.println("Novo valor total: R$ " + valorTotal);
        } else {
            System.out.println("\nNão foi possível atualizar a locação.");
        }
    }




    public static void excluirLocacao(Scanner scanner) {

        System.out.println("\n===== EXCLUIR LOCAÇÃO =====");

        int id;
        while (true) {
            try {
                System.out.print("Digite o ID da locação: ");
                id = Integer.parseInt(scanner.nextLine());

                if (id <= 0) {
                    System.out.println("Informe um ID válido!");
                    continue;
                }
                break;

            } catch (NumberFormatException erro) {
                System.out.println("Informe um número inteiro válido!");
            }
        }

        Locacao locacaoEncontrada = null;

        for (Locacao locacao : locacaoDAO.listarTodos()) {
            if (locacao.getIdLocacao() == id) {
                locacaoEncontrada = locacao;
                break;
            }
        }

        if (locacaoEncontrada == null) {
            System.out.println("Locação não encontrada!");
            return;
        }

        Veiculo veiculoEncontrado = null;

        for (Veiculo veiculo : veiculoDAO.listarTodos()) {
            if (veiculo.getIdVeiculo() == locacaoEncontrada.getIdVeiculo()) {
                veiculoEncontrado = veiculo;
                break;
            }
        }

        if (veiculoEncontrado == null) {
            System.out.println("Veículo vinculado à locação não encontrado!");
            return;
        }

        boolean sucesso = locacaoDAO.excluir(id);

        if (sucesso) {

            veiculoEncontrado.setDisponivel(true);

            boolean veiculoAtualizado = veiculoDAO.atualizar(veiculoEncontrado);

            if (veiculoAtualizado) {
                System.out.println("Locação excluída com sucesso!");
                System.out.println("O veículo voltou a ficar disponível.");
            } else {
                System.out.println("Locação excluída, mas não foi possível atualizar a disponibilidade do veículo.");
            }

        } else {
            System.out.println("Não foi possível excluir a locação.");
        }
    }




    public static void cadastrarCliente(Scanner scanner) {

        System.out.println("\n===== CADASTRO DE CLIENTE =====");

        // Validação do nome
        String nome;

        do {
            System.out.print("Nome: ");
            nome = scanner.nextLine().trim();

            if (!validarNome(nome) || nome.length() > 100) {
                System.out.println("Nome inválido! Informe apenas letras e até 100 caracteres.");
            }

        } while (!validarNome(nome) || nome.length() > 100);

        // Validação do CPF
        String cpf;

        do {
            System.out.print("CPF (11 números): ");
            cpf = scanner.nextLine().replaceAll("\\D", "");

            if (!validarCPF(cpf)) {
                System.out.println("CPF inválido! Informe um CPF válido com 11 números.");
            }

        } while (!validarCPF(cpf));

        // Validação do telefone
        String telefone;

        do {
            System.out.print("Telefone (DDD + número): ");
            telefone = scanner.nextLine().replaceAll("\\D", "");

            if (!telefone.matches("\\d{10,11}")) {
                System.out.println("Telefone inválido! Informe 10 ou 11 números.");
            }

        } while (!telefone.matches("\\d{10,11}"));

        // Validação do CEP
        String cep;

        do {
            System.out.print("CEP (8 números): ");
            cep = scanner.nextLine().replaceAll("\\D", "");

            if (!cep.matches("\\d{8}")) {
                System.out.println("CEP inválido! Informe exatamente 8 números.");
            }

        } while (!cep.matches("\\d{8}"));

        Cliente cliente = new Cliente(nome, cpf, telefone, cep);

        System.out.println("\nConsultando endereço...");

        // Consulta o endereço pela API ViaCEP
        Cliente endereco = viaCep.consultarCep(cep);

        if (endereco == null) {
            System.out.println("Cadastro cancelado: não foi possível consultar o CEP.");
            return;
        }

        cliente.setLogradouro(endereco.getLogradouro());
        cliente.setBairro(endereco.getBairro());
        cliente.setCidade(endereco.getCidade());
        cliente.setUf(endereco.getUf());
        cliente.setComplemento(endereco.getComplemento());

        // Validação do número do endereço
        String numero;

        while (true) {
            System.out.print("Número do endereço: ");
            numero = scanner.nextLine().trim();

            if (numero.length() > 10) {
                System.out.println("O número deve ter no máximo 10 caracteres.");
            } else {
                break;
            }
        }

        cliente.setNumero(numero);

        // Cadastro no banco de dados
        boolean sucesso = clienteDAO.cadastrar(cliente);

        if (sucesso) {
            System.out.println("\nCliente cadastrado com sucesso!");
        } else {
            System.out.println("\nNão foi possível cadastrar o cliente.");
        }
    }



    public static void consultarCep(Scanner scanner) {

        System.out.println("\n===== CONSULTAR CEP =====");

        System.out.print("Digite o CEP: ");
        String cep = scanner.nextLine().trim();

        Cliente cliente = viaCep.consultarCep(cep);

        if (cliente != null) {

            System.out.println("\n===== ENDEREÇO ENCONTRADO =====");
            System.out.println("CEP: " + cliente.getCep());
            System.out.println("Logradouro: " + cliente.getLogradouro());
            System.out.println("Bairro: " + cliente.getBairro());
            System.out.println("Cidade: " + cliente.getCidade());
            System.out.println("UF: " + cliente.getUf());
            System.out.println("Complemento: " + cliente.getComplemento());

        } else {
            System.out.println("Não foi possível consultar o CEP.");
        }
    }

    public static void listarClientes() {

        System.out.println("\n===== CLIENTES CADASTRADOS =====");

        for (Cliente cliente : clienteDAO.listarTodos()) {

            System.out.println("ID: " + cliente.getIdCliente());
            System.out.println("Nome: " + cliente.getNome());
            System.out.println("CPF: " + cliente.getCpf());
            System.out.println("Telefone: " + cliente.getTelefone());
            System.out.println("CEP: " + cliente.getCep());
            System.out.println("Logradouro: " + cliente.getLogradouro());
            System.out.println("Número: " + cliente.getNumero());
            System.out.println("Bairro: " + cliente.getBairro());
            System.out.println("Cidade: " + cliente.getCidade());
            System.out.println("UF: " + cliente.getUf());

            System.out.println("-------------------------------");
        }
    }

    public static void atualizarCliente(Scanner scanner) {

        System.out.println("\n===== ATUALIZAR CLIENTE =====");

        // Validação do ID
        int id;

        while (true) {
            try {
                System.out.print("Digite o ID do cliente: ");
                id = Integer.parseInt(scanner.nextLine());

                if (id <= 0) {
                    System.out.println("Informe um ID válido!");
                    continue;
                }

                break;

            } catch (NumberFormatException erro) {
                System.out.println("Informe um número inteiro válido!");
            }
        }

        // Busca o cliente
        Cliente cliente = null;

        for (Cliente c : clienteDAO.listarTodos()) {
            if (c.getIdCliente() == id) {
                cliente = c;
                break;
            }
        }

        if (cliente == null) {
            System.out.println("Cliente não encontrado!");
            return;
        }

        // Validação do nome
        String nome;

        do {
            System.out.print("Nome: ");
            nome = scanner.nextLine().trim();

            if (!validarNome(nome) || nome.length() > 100) {
                System.out.println("Nome inválido! Informe apenas letras e até 100 caracteres.");
            }

        } while (!validarNome(nome) || nome.length() > 100);

        // Validação do CPF
        String cpf;

        do {
            System.out.print("Novo CPF (11 números): ");
            cpf = scanner.nextLine().replaceAll("\\D", "");

            if (!validarCPF(cpf)) {
                System.out.println("CPF inválido! Informe um CPF válido com 11 números.");
            }

        } while (!validarCPF(cpf));

        // Validação do telefone
        String telefone;

        do {
            System.out.print("Novo telefone (DDD + número): ");
            telefone = scanner.nextLine().replaceAll("\\D", "");

            if (!telefone.matches("\\d{10,11}")) {
                System.out.println("Telefone inválido! Informe 10 ou 11 números.");
            }

        } while (!telefone.matches("\\d{10,11}"));

        // Validação do CEP
        String cep;

        do {
            System.out.print("Novo CEP (8 números): ");
            cep = scanner.nextLine().replaceAll("\\D", "");

            if (!cep.matches("\\d{8}")) {
                System.out.println("CEP inválido! Informe exatamente 8 números.");
            }

        } while (!cep.matches("\\d{8}"));

        System.out.println("\nConsultando endereço...");

        // Consulta o endereço pela API ViaCEP
        Cliente endereco = viaCep.consultarCep(cep);

        if (endereco == null) {
            System.out.println("Atualização cancelada: CEP inválido ou não encontrado.");
            return;
        }

        // Validação do número
        String numero;

        while (true) {
            System.out.print("Novo número: ");
            numero = scanner.nextLine().trim();

            if (numero.length() > 10) {
                System.out.println("O número deve ter no máximo 10 caracteres.");
            } else {
                break;
            }
        }

        // Atualiza os dados somente após todas as validações
        cliente.setNome(nome);
        cliente.setCpf(cpf);
        cliente.setTelefone(telefone);
        cliente.setCep(cep);
        cliente.setLogradouro(endereco.getLogradouro());
        cliente.setBairro(endereco.getBairro());
        cliente.setCidade(endereco.getCidade());
        cliente.setUf(endereco.getUf());
        cliente.setComplemento(endereco.getComplemento());
        cliente.setNumero(numero);

        // Atualização no banco de dados
        boolean sucesso = clienteDAO.atualizar(cliente);

        if (sucesso) {
            System.out.println("Cliente atualizado com sucesso!");
        } else {
            System.out.println("Não foi possível atualizar o cliente.");
        }
    }




    public static void excluirCliente(Scanner scanner) {

        System.out.println("\n===== EXCLUIR CLIENTE =====");

        int id;
        while (true) {
            try {
                System.out.print("Digite o ID do cliente: ");
                id = Integer.parseInt(scanner.nextLine());

                if (id <= 0) {
                    System.out.println("Informe um ID válido!");
                    continue;
                }
                break;

            } catch (NumberFormatException erro) {
                System.out.println("Informe um número inteiro válido!");
            }
        }

        Cliente clienteEncontrado = null;

        for (Cliente cliente : clienteDAO.listarTodos()) {
            if (cliente.getIdCliente() == id) {
                clienteEncontrado = cliente;
                break;
            }
        }

        if (clienteEncontrado == null) {
            System.out.println("Cliente não encontrado!");
            return;
        }

        boolean sucesso = clienteDAO.excluir(id);

        if (sucesso) {
            System.out.println("Cliente excluído com sucesso!");
        } else {
            System.out.println("Não foi possível excluir o cliente.");
        }
    }





    public static void cadastrarVeiculo(Scanner scanner) {

        System.out.println("\n===== CADASTRO DE VEÍCULO =====");

        // Validação da marca
        String marca;

        do {
            System.out.print("Marca: ");
            marca = scanner.nextLine().trim();

            if (!validarTextoVeiculo(marca) || marca.length() > 50) {
                System.out.println("Marca inválida! Informe até 50 caracteres.");
            }

        } while (!validarTextoVeiculo(marca) || marca.length() > 50);

        // Validação do modelo
        String modelo;

        do {
            System.out.print("Modelo: ");
            modelo = scanner.nextLine().trim();

            if (!validarTextoVeiculo(modelo) || modelo.length() > 100) {
                System.out.println("Modelo inválido! Informe até 100 caracteres.");
            }

        } while (!validarTextoVeiculo(modelo) || modelo.length() > 100);

        // Validação do ano
        int ano;

        while (true) {
            try {
                System.out.print("Ano: ");
                ano = Integer.parseInt(scanner.nextLine());

                if (ano < 1886 || ano > java.time.LocalDate.now().getYear() + 1) {
                    System.out.println("Ano inválido!");
                    continue;
                }

                break;

            } catch (NumberFormatException erro) {
                System.out.println("Informe um ano válido!");
            }
        }

        // Validação da placa
        String placa;

        do {
            System.out.print("Placa: ");
            placa = scanner.nextLine()
                    .replaceAll("[^a-zA-Z0-9]", "")
                    .toUpperCase();

            if (!placa.matches("[A-Z]{3}[0-9][A-Z0-9][0-9]{2}")) {
                System.out.println(
                        "Placa inválida! Informe uma placa no formato ABC1234 ou ABC1D23."
                );
            }

        } while (!placa.matches("[A-Z]{3}[0-9][A-Z0-9][0-9]{2}"));

        // Validação da cor (opcional)
        String cor;

        while (true) {
            System.out.print("Cor: ");
            cor = scanner.nextLine().trim();

            if (cor.length() > 30) {
                System.out.println("A cor deve ter no máximo 30 caracteres.");
            } else {
                break;
            }
        }

        // Validação do valor da diária
        BigDecimal valorDiaria;

        while (true) {
            try {
                System.out.print("Valor da diária: R$ ");

                valorDiaria = new BigDecimal(
                        scanner.nextLine().trim().replace(",", ".")
                );

                if (!validarValorDiaria(valorDiaria)) {
                    System.out.println(
                            "Valor inválido! Informe um valor maior que zero, "
                                    + "até R$ 99.999.999,99 e com no máximo duas casas decimais."
                    );
                    continue;
                }

                break;

            } catch (NumberFormatException erro) {
                System.out.println("Informe um valor monetário válido!");
            }
        }

        // Criação do veículo
        Veiculo veiculo = new Veiculo(
                marca,
                modelo,
                ano,
                placa,
                cor,
                valorDiaria
        );

        // Cadastro no banco de dados
        boolean sucesso = veiculoDAO.cadastrar(veiculo);

        if (sucesso) {
            System.out.println("\nVeículo cadastrado com sucesso!");
        } else {
            System.out.println("\nNão foi possível cadastrar o veículo.");
        }
    }



    public static void listarVeiculos() {

        System.out.println("\n===== VEÍCULOS CADASTRADOS =====");

        for (Veiculo veiculo : veiculoDAO.listarTodos()) {

            System.out.println("ID: " + veiculo.getIdVeiculo());
            System.out.println("Marca: " + veiculo.getMarca());
            System.out.println("Modelo: " + veiculo.getModelo());
            System.out.println("Ano: " + veiculo.getAno());
            System.out.println("Placa: " + veiculo.getPlaca());
            System.out.println("Cor: " + veiculo.getCor());
            System.out.println("Diária: R$ " + veiculo.getValorDiaria());
            System.out.println("Disponível: " + veiculo.isDisponivel());
            System.out.println("-------------------------------");
        }
    }



    public static void atualizarVeiculo(Scanner scanner) {

        System.out.println("\n===== ATUALIZAR VEÍCULO =====");

        int id;

        while (true) {
            try {
                System.out.print("Digite o ID do veículo: ");
                id = Integer.parseInt(scanner.nextLine());

                if (id <= 0) {
                    System.out.println("Informe um ID válido!");
                    continue;
                }
                break;

            } catch (NumberFormatException erro) {
                System.out.println("Informe um número inteiro válido!");
            }
        }

        Veiculo veiculoEncontrado = null;

        for (Veiculo veiculo : veiculoDAO.listarTodos()) {
            if (veiculo.getIdVeiculo() == id) {
                veiculoEncontrado = veiculo;
                break;
            }
        }

        if (veiculoEncontrado == null) {
            System.out.println("Veículo não encontrado!");
            return;
        }

        // Validação da marca
        String marca;

        do {
            System.out.print("Nova marca: ");
            marca = scanner.nextLine().trim();

            if (!validarTextoVeiculo(marca) || marca.length() > 50) {
                System.out.println("Marca inválida! Verifique os dados.");
            }

        } while (!validarTextoVeiculo(marca));

        veiculoEncontrado.setMarca(marca);

        // Validação do modelo
        String modelo;

        do {
            System.out.print("Novo modelo: ");
            modelo = scanner.nextLine().trim();

            if (!validarTextoVeiculo(modelo) || modelo.length() > 100) {
                System.out.println("Modelo inválido! Verifique os dados.");
            }

        } while (!validarTextoVeiculo(modelo));

        veiculoEncontrado.setModelo(modelo);

        // Validação do ano
        int ano;

        while (true) {
            try {
                System.out.print("Novo ano: ");
                ano = Integer.parseInt(scanner.nextLine());

                if (ano < 1886 || ano > java.time.LocalDate.now().getYear() + 1) {
                    System.out.println("Ano inválido!");
                    continue;
                }

                break;

            } catch (NumberFormatException erro) {
                System.out.println("Informe um ano válido!");
            }
        }

        veiculoEncontrado.setAno(ano);

        // Validação da placa
        String placa;

        do {
            System.out.print("Nova placa: ");
            placa = scanner.nextLine()
                    .replaceAll("[^a-zA-Z0-9]", "")
                    .toUpperCase();

            if (!placa.matches("[A-Z]{3}[0-9][A-Z0-9][0-9]{2}")) {
                System.out.println("Placa inválida! Informe ABC1234 ou ABC1D23.");
            }

        } while (!placa.matches("[A-Z]{3}[0-9][A-Z0-9][0-9]{2}"));

        veiculoEncontrado.setPlaca(placa);

        // Atualização da cor
        String cor;

        do {
            System.out.print("Nova cor: ");
            cor = scanner.nextLine().trim();

            if (cor.length() > 30 || (!cor.isEmpty() && !validarTextoVeiculo(cor))) {
                System.out.println("Cor inválida! Use até 30 caracteres.");
            }

        } while (cor.length() > 30 || (!cor.isEmpty() && !validarTextoVeiculo(cor)));

        veiculoEncontrado.setCor(cor);

        // Validação do valor da diária
        BigDecimal valor;

        while (true) {
            try {
                System.out.print("Novo valor da diária: R$ ");

                valor = new BigDecimal(
                        scanner.nextLine().trim().replace(",", ".")
                );

                if (!validarValorDiaria(valor)) {
                    System.out.println(
                            "Valor inválido! Informe um valor maior que zero, "
                                    + "até R$ 99.999.999,99 e com no máximo duas casas decimais."
                    );
                    continue;
                }

                break;

            } catch (NumberFormatException erro) {
                System.out.println("Informe um valor monetário válido!");
            }
        }

        veiculoEncontrado.setValorDiaria(valor);

        // Atualização no banco de dados
        boolean sucesso = veiculoDAO.atualizar(veiculoEncontrado);

        if (sucesso) {
            System.out.println("\nVeículo atualizado com sucesso!");
        } else {
            System.out.println("\nNão foi possível atualizar o veículo.");
        }
    }




    public static void excluirVeiculo(Scanner scanner) {

        System.out.println("\n===== EXCLUIR VEÍCULO =====");

        int id;
        while (true) {
            try {
                System.out.print("Digite o ID do veículo: ");
                id = Integer.parseInt(scanner.nextLine());

                if (id <= 0) {
                    System.out.println("Informe um ID válido!");
                    continue;
                }
                break;

            } catch (NumberFormatException erro) {
                System.out.println("Informe um número inteiro válido!");
            }
        }

        Veiculo veiculoEncontrado = null;

        for (Veiculo veiculo : veiculoDAO.listarTodos()) {
            if (veiculo.getIdVeiculo() == id) {
                veiculoEncontrado = veiculo;
                break;
            }
        }

        if (veiculoEncontrado == null) {
            System.out.println("Veículo não encontrado!");
            return;
        }

        boolean sucesso = veiculoDAO.excluir(id);

        if (sucesso) {
            System.out.println("\nVeículo excluído com sucesso!");
        } else {
            System.out.println("\nNão foi possível excluir o veículo.");
            System.out.println("Verifique se há locações vinculadas.");
        }
    }

}