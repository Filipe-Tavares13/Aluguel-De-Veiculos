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
    // Menu de gerenciamento de clientes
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
    // Menu de gerenciamento de veículos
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

        } while (opcao != 0);
    }
    public static void cadastrarLocacao(Scanner scanner) {


        System.out.println("\n===== CADASTRO DE LOCAÇÃO =====");

        System.out.print("ID do cliente: ");
        int idCliente = Integer.parseInt(scanner.nextLine());

        System.out.print("ID do veículo: ");
        int idVeiculo = Integer.parseInt(scanner.nextLine());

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

        if (!veiculoEncontrado.isDisponivel()) {
            System.out.println("Este veículo não está disponível para locação!");
            return;
        }

        System.out.print("Data de início (AAAA-MM-DD): ");
        LocalDate dataInicio = LocalDate.parse(scanner.nextLine());

        System.out.print("Data de término (AAAA-MM-DD): ");
        LocalDate dataFim = LocalDate.parse(scanner.nextLine());

        if (dataFim.isBefore(dataInicio)) {
            System.out.println("A data de término não pode ser anterior à data de início!");
            return;
        }

        long quantidadeDias = ChronoUnit.DAYS.between(dataInicio, dataFim) + 1;

        BigDecimal valorTotal = veiculoEncontrado.getValorDiaria()
                .multiply(BigDecimal.valueOf(quantidadeDias));

        System.out.println("\n===== RESUMO DA LOCAÇÃO =====");
        System.out.println("Cliente: " + clienteEncontrado.getNome());
        System.out.println("Veículo: " + veiculoEncontrado.getMarca()
                + " " + veiculoEncontrado.getModelo());
        System.out.println("Quantidade de dias: " + quantidadeDias);
        System.out.println("Valor da diária: R$ " + veiculoEncontrado.getValorDiaria());
        System.out.println("Valor total: R$ " + valorTotal);

        veiculoEncontrado.setDisponivel(false);

        boolean veiculoAtualizado = veiculoDAO.atualizar(veiculoEncontrado);

        if (!veiculoAtualizado) {
            System.out.println("Erro ao atualizar a disponibilidade do veículo.");
            return;
        }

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
            // Se o cadastro falhar, devolve a disponibilidade do veículo.
            veiculoEncontrado.setDisponivel(true);
            veiculoDAO.atualizar(veiculoEncontrado);

            System.out.println("\nNão foi possível cadastrar a locação.");
        }
    }
    // Lista todas as locações cadastradas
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
    // Atualiza os dados de uma locação
    public static void atualizarLocacao(Scanner scanner) {

        System.out.println("\n===== ATUALIZAR LOCAÇÃO =====");

        System.out.print("Digite o ID da locação: ");
        int id = Integer.parseInt(scanner.nextLine());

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

        System.out.print("Nova data de início (AAAA-MM-DD): ");
        LocalDate dataInicio = LocalDate.parse(scanner.nextLine());

        System.out.print("Nova data de término (AAAA-MM-DD): ");
        LocalDate dataFim = LocalDate.parse(scanner.nextLine());

        if (dataFim.isBefore(dataInicio)) {
            System.out.println("A data de término não pode ser anterior à data de início!");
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
            System.out.println("Veículo da locação não encontrado!");
            return;
        }

        long dias = ChronoUnit.DAYS.between(dataInicio, dataFim) + 1;

        BigDecimal valorTotal = veiculoEncontrado.getValorDiaria()
                .multiply(BigDecimal.valueOf(dias));

        locacaoEncontrada.setDataInicio(dataInicio);
        locacaoEncontrada.setDataFim(dataFim);
        locacaoEncontrada.setValorTotal(valorTotal);

        boolean sucesso = locacaoDAO.atualizar(locacaoEncontrada);

        if (sucesso) {
            System.out.println("Locação atualizada com sucesso!");
            System.out.println("Novo valor total: R$ " + valorTotal);
        } else {
            System.out.println("Não foi possível atualizar a locação.");
        }
    }
    // Exclui uma locação pelo ID
    public static void excluirLocacao(Scanner scanner) {

        System.out.println("\n===== EXCLUIR LOCAÇÃO =====");

        System.out.print("Digite o ID da locação: ");
        int id = Integer.parseInt(scanner.nextLine());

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

        boolean sucesso = locacaoDAO.excluir(id);

        if (sucesso) {

            if (veiculoEncontrado != null) {
                veiculoEncontrado.setDisponivel(true);
                veiculoDAO.atualizar(veiculoEncontrado);
            }

            System.out.println("Locação excluída com sucesso!");
            System.out.println("O veículo voltou a ficar disponível.");

        } else {
            System.out.println("Não foi possível excluir a locação.");
        }
    }
    // Cadastra um cliente pelo teclado
    public static void cadastrarCliente(Scanner scanner) {

        System.out.println("\n===== CADASTRO DE CLIENTE =====");

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("CPF (somente números): ");
        String cpf = scanner.nextLine();

        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();

        System.out.print("CEP: ");
        String cep = scanner.nextLine();

        // Cria o cliente com os dados informados
        Cliente cliente = new Cliente(nome, cpf, telefone, cep);

        // Consulta o endereço na ViaCEP
        System.out.println("\nConsultando endereço...");

        Cliente endereco = viaCep.consultarCep(cep);

        if (endereco == null) {
            System.out.println("Cadastro cancelado: não foi possível consultar o CEP.");
            return;
        }

        // Preenche automaticamente os dados do endereço
        cliente.setLogradouro(endereco.getLogradouro());
        cliente.setBairro(endereco.getBairro());
        cliente.setCidade(endereco.getCidade());
        cliente.setUf(endereco.getUf());
        cliente.setComplemento(endereco.getComplemento());

        System.out.print("Número do endereço: ");
        cliente.setNumero(scanner.nextLine());

        // Salva o cliente no banco de dados
        boolean sucesso = clienteDAO.cadastrar(cliente);

        if (sucesso) {
            System.out.println("\nCliente cadastrado com sucesso!");
        } else {
            System.out.println("\nNão foi possível cadastrar o cliente.");
        }
    }
    // Consulta um endereço através do CEP informado
    public static void consultarCep(Scanner scanner) {

        System.out.println("\n===== CONSULTAR CEP =====");

        System.out.print("Digite o CEP: ");
        String cep = scanner.nextLine();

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
    // Lista todos os clientes cadastrados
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
    // Atualiza os dados de um cliente
    public static void atualizarCliente(Scanner scanner) {

        System.out.println("\n===== ATUALIZAR CLIENTE =====");

        System.out.print("Digite o ID do cliente: ");
        int id = Integer.parseInt(scanner.nextLine());

        // Procura o cliente pelo ID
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

        System.out.print("Novo nome: ");
        cliente.setNome(scanner.nextLine());

        System.out.print("Novo CPF: ");
        cliente.setCpf(scanner.nextLine());

        System.out.print("Novo telefone: ");
        cliente.setTelefone(scanner.nextLine());

        System.out.print("Novo CEP: ");
        String cep = scanner.nextLine();

        // Consulta o novo endereço na ViaCEP
        Cliente endereco = viaCep.consultarCep(cep);

        if (endereco == null) {
            System.out.println("Atualização cancelada: CEP inválido ou não encontrado.");
            return;
        }

        cliente.setCep(cep);
        cliente.setLogradouro(endereco.getLogradouro());
        cliente.setBairro(endereco.getBairro());
        cliente.setCidade(endereco.getCidade());
        cliente.setUf(endereco.getUf());
        cliente.setComplemento(endereco.getComplemento());

        System.out.print("Novo número: ");
        cliente.setNumero(scanner.nextLine());

        boolean sucesso = clienteDAO.atualizar(cliente);

        if (sucesso) {
            System.out.println("Cliente atualizado com sucesso!");
        } else {
            System.out.println("Não foi possível atualizar o cliente.");
        }
    }
    // Exclui um cliente pelo ID
    public static void excluirCliente(Scanner scanner) {

        System.out.println("\n===== EXCLUIR CLIENTE =====");

        System.out.print("Digite o ID do cliente: ");
        int id = Integer.parseInt(scanner.nextLine());

        boolean sucesso = clienteDAO.excluir(id);

        if (sucesso) {
            System.out.println("Cliente excluído com sucesso!");
        } else {
            System.out.println("Não foi possível excluir o cliente.");
        }
    }
    // Cadastra um veículo pelo teclado
    public static void cadastrarVeiculo(Scanner scanner) {

        System.out.println("\n===== CADASTRO DE VEÍCULO =====");

        System.out.print("Marca: ");
        String marca = scanner.nextLine();

        System.out.print("Modelo: ");
        String modelo = scanner.nextLine();

        System.out.print("Ano: ");
        int ano = Integer.parseInt(scanner.nextLine());

        System.out.print("Placa: ");
        String placa = scanner.nextLine();

        System.out.print("Cor: ");
        String cor = scanner.nextLine();

        System.out.print("Valor da diária: ");
        BigDecimal valorDiaria = new BigDecimal(scanner.nextLine().replace(",", "."));

        Veiculo veiculo = new Veiculo(
                marca,
                modelo,
                ano,
                placa,
                cor,
                valorDiaria
        );

        boolean sucesso = veiculoDAO.cadastrar(veiculo);

        if (sucesso) {
            System.out.println("\nVeículo cadastrado com sucesso!");
        } else {
            System.out.println("\nNão foi possível cadastrar o veículo.");
        }
    }
    // Lista todos os veículos cadastrados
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
    // Atualiza os dados de um veículo cadastrado
    public static void atualizarVeiculo(Scanner scanner) {

        System.out.println("\n===== ATUALIZAR VEÍCULO =====");

        System.out.print("Digite o ID do veículo: ");
        int id = Integer.parseInt(scanner.nextLine());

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

        System.out.print("Nova marca: ");
        veiculoEncontrado.setMarca(scanner.nextLine());

        System.out.print("Novo modelo: ");
        veiculoEncontrado.setModelo(scanner.nextLine());

        System.out.print("Novo ano: ");
        veiculoEncontrado.setAno(Integer.parseInt(scanner.nextLine()));

        System.out.print("Nova placa: ");
        veiculoEncontrado.setPlaca(scanner.nextLine());

        System.out.print("Nova cor: ");
        veiculoEncontrado.setCor(scanner.nextLine());

        System.out.print("Novo valor da diária: ");
        BigDecimal valor = new BigDecimal(
                scanner.nextLine().replace(",", ".")
        );
        veiculoEncontrado.setValorDiaria(valor);

        boolean sucesso = veiculoDAO.atualizar(veiculoEncontrado);

        if (sucesso) {
            System.out.println("\nVeículo atualizado com sucesso!");
        } else {
            System.out.println("\nNão foi possível atualizar o veículo.");
        }
    }
    // Exclui um veículo pelo ID
    public static void excluirVeiculo(Scanner scanner) {

        System.out.println("\n===== EXCLUIR VEÍCULO =====");

        System.out.print("Digite o ID do veículo: ");
        int id = Integer.parseInt(scanner.nextLine());

        boolean sucesso = veiculoDAO.excluir(id);

        if (sucesso) {
            System.out.println("\nVeículo excluído com sucesso!");
        } else {
            System.out.println("\nNão foi possível excluir o veículo.");
            System.out.println("Verifique se o ID existe ou se há locações vinculadas.");
        }
    }
}