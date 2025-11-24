package com.logturismo.database;

import com.logturismo.model.*;
import java.time.LocalDate;
import java.util.*;

public class DatabaseManager {
    private static DatabaseManager instance;
    private List<Usuario> usuarios;
    private List<OrcamentoFrete> orcamentos;
    private List<PacoteTuristico> pacotes;
    private List<Veiculo> veiculos;
    private List<Insumo> insumos;
    private List<OrdemServico> ordens;
    private List<Reserva> reservas;
    private List<Parceiro> parceiros;
    private List<ContaPagar> contasPagar;
    private List<Manutencao> manutencoes;

    private DatabaseManager() {
        usuarios = new ArrayList<>();
        orcamentos = new ArrayList<>();
        pacotes = new ArrayList<>();
        veiculos = new ArrayList<>();
        insumos = new ArrayList<>();
        ordens = new ArrayList<>();
        reservas = new ArrayList<>();
        parceiros = new ArrayList<>();
        contasPagar = new ArrayList<>();
        manutencoes = new ArrayList<>();
        inicializarDados();
    }

    public static DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    private void inicializarDados() {
        // ============ USUÁRIOS ============
        Usuario admin = new Usuario("Gerente Geral", "admin@logturismo.com", "123456", "ADMIN");
        admin.setId(1);
        admin.setCpf("12345678901");
        admin.setTelefone("(11) 3000-0001");
        admin.setEndereco("Av. Paulista, 1000 - São Paulo, SP");
        usuarios.add(admin);

        Usuario cliente1 = new Usuario("João Silva", "joao.silva@email.com", "123456", "CLIENTE");
        cliente1.setId(2);
        cliente1.setCpf("12345678900");
        cliente1.setTelefone("(11) 98765-4321");
        cliente1.setEndereco("Rua A, 100 - São Paulo, SP");
        usuarios.add(cliente1);

        Usuario cliente2 = new Usuario("Maria Santos", "maria.santos@empresa.com", "123456", "CLIENTE");
        cliente2.setId(3);
        cliente2.setCpf("98765432109");
        cliente2.setTelefone("(21) 99876-5432");
        cliente2.setEndereco("Av. Rio Branco, 500 - Rio de Janeiro, RJ");
        usuarios.add(cliente2);

        Usuario motorista1 = new Usuario("Carlos Oliveira", "carlos@logturismo.com", "123456", "MOTORISTA");
        motorista1.setId(4);
        motorista1.setCpf("11144455566");
        motorista1.setTelefone("(11) 99999-8888");
        usuarios.add(motorista1);

        Usuario motorista2 = new Usuario("Pedro Costa", "pedro@logturismo.com", "123456", "MOTORISTA");
        motorista2.setId(5);
        motorista2.setCpf("22255566677");
        motorista2.setTelefone("(11) 99999-7777");
        usuarios.add(motorista2);

        // ============ VEÍCULOS ============
        Veiculo v1 = new Veiculo("ABC1234", "Sprinter", "Mercedes-Benz", 2021);
        v1.setId(1);
        v1.setCapacidadePeso(5000);
        v1.setCapacidadeVolume(25);
        v1.setTipoVeiculo("CAMINHAO");
        v1.setCustoAquisicao(180000);
        v1.setDataAquisicao(LocalDate.of(2021, 3, 15));
        v1.setQuilometragem(45000);
        v1.setStatus("ATIVO");
        v1.setDataProximaManutencao(LocalDate.now().plusMonths(2));
        veiculos.add(v1);

        Veiculo v2 = new Veiculo("XYZ9876", "Boxer", "Peugeot", 2020);
        v2.setId(2);
        v2.setCapacidadePeso(3000);
        v2.setCapacidadeVolume(15);
        v2.setTipoVeiculo("CAMINHAO");
        v2.setCustoAquisicao(95000);
        v2.setDataAquisicao(LocalDate.of(2020, 6, 10));
        v2.setQuilometragem(78000);
        v2.setStatus("ATIVO");
        v2.setDataProximaManutencao(LocalDate.now().plusMonths(1));
        veiculos.add(v2);

        Veiculo v3 = new Veiculo("QWE5678", "VW Delivery", "Volkswagen", 2022);
        v3.setId(3);
        v3.setCapacidadePeso(2000);
        v3.setCapacidadeVolume(10);
        v3.setTipoVeiculo("CAMINHAO");
        v3.setCustoAquisicao(75000);
        v3.setDataAquisicao(LocalDate.of(2022, 1, 20));
        v3.setQuilometragem(32000);
        v3.setStatus("MANUTENCAO");
        v3.setDataProximaManutencao(LocalDate.now().minusDays(5));
        veiculos.add(v3);

        // ============ PACOTES TURÍSTICOS ============
        PacoteTuristico p1 = new PacoteTuristico("Praia Paradise Cancún", "Cancún", 
            LocalDate.of(2025, 12, 15), LocalDate.of(2025, 12, 22));
        p1.setId(1);
        p1.setDescricao("Pacote all-inclusive 7 dias em resort 5 estrelas com praia privada");
        p1.setTipo("LAZER");
        p1.setPrecoCusto(1800);
        p1.setPrecoVenda(4500);
        p1.setQuantidadeDisponivelLugar(50);
        p1.setQuantidadeReservada(8);
        pacotes.add(p1);

        PacoteTuristico p2 = new PacoteTuristico("Machu Picchu Experience", "Peru",
            LocalDate.of(2026, 1, 10), LocalDate.of(2026, 1, 15));
        p2.setId(2);
        p2.setDescricao("Aventura de 5 dias: Cusco, Vale Sagrado e Machu Picchu com guia especializado");
        p2.setTipo("AVENTURA");
        p2.setPrecoCusto(2200);
        p2.setPrecoVenda(5200);
        p2.setQuantidadeDisponivelLugar(25);
        p2.setQuantidadeReservada(12);
        pacotes.add(p2);

        PacoteTuristico p3 = new PacoteTuristico("Rio de Janeiro 5 Dias", "Rio de Janeiro",
            LocalDate.of(2025, 12, 20), LocalDate.of(2025, 12, 25));
        p3.setId(3);
        p3.setDescricao("Passeios: Cristo Redentor, Pão de Açúcar, Copacabana, Ipanema");
        p3.setTipo("LAZER");
        p3.setPrecoCusto(1400);
        p3.setPrecoVenda(3200);
        p3.setQuantidadeDisponivelLugar(40);
        p3.setQuantidadeReservada(5);
        pacotes.add(p3);

        PacoteTuristico p4 = new PacoteTuristico("Conferência Empresarial São Paulo", "São Paulo",
            LocalDate.of(2026, 2, 1), LocalDate.of(2026, 2, 4));
        p4.setId(4);
        p4.setDescricao("3 dias de negócios: hospedagem, café, almoço e eventos corporativos inclusos");
        p4.setTipo("NEGOCIOS");
        p4.setPrecoCusto(900);
        p4.setPrecoVenda(1800);
        p4.setQuantidadeDisponivelLugar(100);
        p4.setQuantidadeReservada(35);
        pacotes.add(p4);

        // ============ PARCEIROS ============
        Parceiro par1 = new Parceiro("Hotel Cancún Beach Resort", "HOTEL");
        par1.setId(1);
        par1.setCidade("Cancún");
        par1.setComissao(8.0);
        par1.setCondicoesPagamento("30 dias");
        par1.setEmail("reservas@hotelcancun.com");
        par1.setTelefone("(98) 3234-5000");
        par1.setCnpj("12345678000100");
        parceiros.add(par1);

        Parceiro par2 = new Parceiro("Azul Airlines", "AEREA");
        par2.setId(2);
        par2.setCidade("São Paulo");
        par2.setComissao(5.0);
        par2.setCondicoesPagamento("15 dias");
        par2.setEmail("b2b@voeazul.com");
        par2.setTelefone("(11) 3000-1111");
        par2.setCnpj("09235701000150");
        parceiros.add(par2);

        Parceiro par3 = new Parceiro("Receptivo Peru Tours", "RECEPTIVO");
        par3.setId(3);
        par3.setCidade("Cusco");
        par3.setComissao(12.0);
        par3.setCondicoesPagamento("45 dias");
        par3.setEmail("contato@perutours.com.pe");
        par3.setTelefone("(51) 2250-1000");
        par3.setCnpj("20123456789000");
        parceiros.add(par3);

        Parceiro par4 = new Parceiro("Transporte Rio Express", "OUTRO");
        par4.setId(4);
        par4.setCidade("Rio de Janeiro");
        par4.setComissao(6.0);
        par4.setCondicoesPagamento("7 dias");
        par4.setEmail("ops@rioexpress.com");
        par4.setTelefone("(21) 3333-4444");
        par4.setCnpj("56789012345000");
        parceiros.add(par4);

        // ============ INSUMOS ============
        Insumo i1 = new Insumo("Pneu 225/75 R16 LT", "PNEU");
        i1.setId(1);
        i1.setQuantidade(20);
        i1.setPontoMinimo(5);
        i1.setValorUnitario(480.00);
        i1.setUnidade("UN");
        i1.setLocalizacao("Rack A - Prateleira 1");
        i1.setDescricao("Pneu para caminhão leve, marca Michelin");
        insumos.add(i1);

        Insumo i2 = new Insumo("Óleo Motor 15W-40 Turbo", "OLEO");
        i2.setId(2);
        i2.setQuantidade(150);
        i2.setPontoMinimo(50);
        i2.setValorUnitario(28.50);
        i2.setUnidade("L");
        i2.setLocalizacao("Armário B - Seção Óleos");
        i2.setDescricao("Óleo semi-sintético para motores diesel");
        insumos.add(i2);

        Insumo i3 = new Insumo("Filtro de Ar HeavyDuty", "PECA");
        i3.setId(3);
        i3.setQuantidade(8);
        i3.setPontoMinimo(3);
        i3.setValorUnitario(156.00);
        i3.setUnidade("UN");
        i3.setLocalizacao("Rack C - Seção Filtros");
        i3.setDescricao("Filtro de ar para caminhões médios");
        insumos.add(i3);

        Insumo i4 = new Insumo("Combustível Diesel S500", "COMBUSTIVEL");
        i4.setId(4);
        i4.setQuantidade(2000);
        i4.setPontoMinimo(500);
        i4.setValorUnitario(4.85);
        i4.setUnidade("L");
        i4.setLocalizacao("Tanque Principal");
        i4.setDescricao("Diesel para abastecimento da frota");
        insumos.add(i4);

        // ============ ORÇAMENTOS DE FRETE ============
        OrcamentoFrete orc1 = new OrcamentoFrete(2, "São Paulo", "Rio de Janeiro");
        orc1.setId(1);
        orc1.setPeso(500);
        orc1.setComprimento(100);
        orc1.setLargura(80);
        orc1.setAltura(60);
        orc1.setUrgencia("NORMAL");
        orc1.setValor(850.00);
        orc1.setDiasPrazo(3);
        orc1.setStatus("ACEITO");
        orcamentos.add(orc1);

        OrcamentoFrete orc2 = new OrcamentoFrete(3, "Campinas", "Brasília");
        orc2.setId(2);
        orc2.setPeso(1200);
        orc2.setComprimento(200);
        orc2.setLargura(120);
        orc2.setAltura(100);
        orc2.setUrgencia("URGENTE");
        orc2.setValor(1800.00);
        orc2.setDiasPrazo(1);
        orc2.setStatus("PENDENTE");
        orc2.setDataSolicitacao(LocalDate.now().minusDays(2));
        orcamentos.add(orc2);

        // ============ ORDENS DE SERVIÇO ============
        OrdemServico ord1 = new OrdemServico(2, 1, "São Paulo", "Rio de Janeiro");
        ord1.setId(1);
        ord1.setVeiculoId(1);
        ord1.setMotoristaId(4);
        ord1.setStatus("ENTREGUE");
        ord1.setDataSolicitacao(LocalDate.now().minusDays(5));
        ord1.setDataEntregaPrevista(LocalDate.now().minusDays(2));
        ord1.setDataEntregaReal(LocalDate.now().minusDays(2));
        ord1.setValorfrete(850.00);
        ord1.setPesoTotal(500);
        ord1.setItensQuantidade(1);
        ordens.add(ord1);

        OrdemServico ord2 = new OrdemServico(3, 2, "Campinas", "Brasília");
        ord2.setId(2);
        ord2.setVeiculoId(2);
        ord2.setMotoristaId(5);
        ord2.setStatus("EM_TRANSITO");
        ord2.setDataSolicitacao(LocalDate.now().minusDays(1));
        ord2.setDataEntregaPrevista(LocalDate.now().plusDays(1));
        ord2.setValorfrete(1800.00);
        ord2.setPesoTotal(1200);
        ord2.setItensQuantidade(3);
        ordens.add(ord2);

        OrdemServico ord3 = new OrdemServico(2, 1, "Salvador", "Recife");
        ord3.setId(3);
        ord3.setStatus("CONFIRMADA");
        ord3.setDataSolicitacao(LocalDate.now());
        ord3.setDataEntregaPrevista(LocalDate.now().plusDays(5));
        ord3.setValorfrete(950.00);
        ord3.setPesoTotal(450);
        ord3.setItensQuantidade(2);
        ordens.add(ord3);

        // ============ RESERVAS TURÍSTICAS ============
        Reserva res1 = new Reserva(2, 1, 2);
        res1.setId(1);
        res1.setDataReserva(LocalDate.now().minusDays(10));
        res1.setDataConfirmacao(LocalDate.now().minusDays(8));
        res1.setValorTotal(9000.00);
        res1.setValorPago(9000.00);
        res1.setStatus("CONFIRMADA");
        res1.setVoucher("VOUCHER-001-75849302");
        reservas.add(res1);

        Reserva res2 = new Reserva(3, 2, 4);
        res2.setId(2);
        res2.setDataReserva(LocalDate.now().minusDays(5));
        res2.setDataConfirmacao(LocalDate.now().minusDays(4));
        res2.setValorTotal(20800.00);
        res2.setValorPago(10400.00);
        res2.setStatus("CONFIRMADA");
        res2.setVoucher("VOUCHER-002-94857301");
        reservas.add(res2);

        Reserva res3 = new Reserva(2, 3, 3);
        res3.setId(3);
        res3.setDataReserva(LocalDate.now());
        res3.setValorTotal(9600.00);
        res3.setValorPago(0);
        res3.setStatus("PENDENTE");
        reservas.add(res3);

        // ============ MANUTENÇÕES ============
        Manutencao manu1 = new Manutencao(1, "PREVENTIVA", "Troca de óleo e filtros");
        manu1.setId(1);
        manu1.setDataManutencao(LocalDate.now().minusDays(15));
        manu1.setCusto(450.00);
        manu1.setOficina("Oficina Mecânica Silva");
        manu1.setQuilometragem(45000);
        manu1.setStatus("REALIZADA");
        manutencoes.add(manu1);

        Manutencao manu2 = new Manutencao(3, "CORRETIVA", "Reparo no motor e correia");
        manu2.setId(2);
        manu2.setDataManutencao(LocalDate.now().minusDays(3));
        manu2.setCusto(1200.00);
        manu2.setOficina("Oficina Mecânica Silva");
        manu2.setQuilometragem(32000);
        manu2.setStatus("REALIZADA");
        manutencoes.add(manu2);

        Manutencao manu3 = new Manutencao(2, "PREVENTIVA", "Revisão completa e inspeção");
        manu3.setId(3);
        manu3.setDataManutencao(LocalDate.now().plusDays(10));
        manu3.setCusto(850.00);
        manu3.setOficina("Oficina Mecânica Silva");
        manu3.setStatus("AGENDADA");
        manutencoes.add(manu3);

        // ============ CONTAS A PAGAR ============
        ContaPagar cp1 = new ContaPagar(1, 4500.00, LocalDate.now().minusDays(10));
        cp1.setId(1);
        cp1.setPacoteTuristicoId(1);
        cp1.setTipoServico("HOTEL");
        cp1.setDescricao("Diárias Cancún - 7 noites para 50 hóspedes");
        cp1.setValorPago(4500.00);
        cp1.setDataPagamento(LocalDate.now().minusDays(5));
        cp1.setStatus("PAGO");
        contasPagar.add(cp1);

        ContaPagar cp2 = new ContaPagar(2, 2800.00, LocalDate.now().plusDays(5));
        cp2.setId(2);
        cp2.setPacoteTuristicoId(1);
        cp2.setTipoServico("PASSAGEM");
        cp2.setDescricao("Passagens aéreas São Paulo - Cancún para 50 passageiros");
        cp2.setValorPago(1400.00);
        cp2.setStatus("PARCIAL");
        contasPagar.add(cp2);

        ContaPagar cp3 = new ContaPagar(3, 2640.00, LocalDate.now().minusDays(5));
        cp3.setId(3);
        cp3.setPacoteTuristicoId(2);
        cp3.setTipoServico("RECEPTIVO");
        cp3.setDescricao("Guias, transporte e ingressos Machu Picchu");
        cp3.setValorPago(0);
        cp3.setStatus("PENDENTE");
        contasPagar.add(cp3);

        ContaPagar cp4 = new ContaPagar(4, 950.00, LocalDate.now().plusDays(20));
        cp4.setId(4);
        cp4.setTipoServico("TRANSPORTES");
        cp4.setDescricao("Serviços de transporte - diversas linhas");
        cp4.setValorPago(0);
        cp4.setStatus("PENDENTE");
        contasPagar.add(cp4);
    }

    // CRUD - Usuários
    public void adicionarUsuario(Usuario usuario) {
        usuario.setId(getNextId(usuarios));
        usuarios.add(usuario);
    }

    public Usuario buscarUsuarioPorId(int id) {
        return usuarios.stream().filter(u -> u.getId() == id).findFirst().orElse(null);
    }

    public Usuario buscarUsuarioPorEmail(String email) {
        return usuarios.stream().filter(u -> u.getEmail().equals(email)).findFirst().orElse(null);
    }

    public List<Usuario> listarUsuarios() {
        return new ArrayList<>(usuarios);
    }

    public void atualizarUsuario(Usuario usuario) {
        usuarios.replaceAll(u -> u.getId() == usuario.getId() ? usuario : u);
    }

    // CRUD - Orçamentos
    public void adicionarOrcamento(OrcamentoFrete orcamento) {
        orcamento.setId(getNextId(orcamentos));
        orcamentos.add(orcamento);
    }

    public OrcamentoFrete buscarOrcamentoPorId(int id) {
        return orcamentos.stream().filter(o -> o.getId() == id).findFirst().orElse(null);
    }

    public List<OrcamentoFrete> listarOrcamentosDoCliente(int clienteId) {
        return orcamentos.stream().filter(o -> o.getClienteId() == clienteId).toList();
    }

    public List<OrcamentoFrete> listarOrcamentos() {
        return new ArrayList<>(orcamentos);
    }

    public void atualizarOrcamento(OrcamentoFrete orcamento) {
        orcamentos.replaceAll(o -> o.getId() == orcamento.getId() ? orcamento : o);
    }

    // CRUD - Pacotes Turísticos
    public void adicionarPacote(PacoteTuristico pacote) {
        pacote.setId(getNextId(pacotes));
        pacotes.add(pacote);
    }

    public PacoteTuristico buscarPacotePorId(int id) {
        return pacotes.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }

    public List<PacoteTuristico> listarPacotesAtivos() {
        return pacotes.stream().filter(PacoteTuristico::isAtivo).toList();
    }

    public List<PacoteTuristico> listarPacotes() {
        return new ArrayList<>(pacotes);
    }

    public void atualizarPacote(PacoteTuristico pacote) {
        pacotes.replaceAll(p -> p.getId() == pacote.getId() ? pacote : p);
    }

    // CRUD - Veículos
    public void adicionarVeiculo(Veiculo veiculo) {
        veiculo.setId(getNextId(veiculos));
        veiculos.add(veiculo);
    }

    public Veiculo buscarVeiculoPorId(int id) {
        return veiculos.stream().filter(v -> v.getId() == id).findFirst().orElse(null);
    }

    public Veiculo buscarVeiculoPorPlaca(String placa) {
        return veiculos.stream().filter(v -> v.getPlaca().equals(placa)).findFirst().orElse(null);
    }

    public List<Veiculo> listarVeiculos() {
        return new ArrayList<>(veiculos);
    }

    public List<Veiculo> listarVeiculosAtivos() {
        return veiculos.stream().filter(v -> v.getStatus().equals("ATIVO")).toList();
    }

    public void atualizarVeiculo(Veiculo veiculo) {
        veiculos.replaceAll(v -> v.getId() == veiculo.getId() ? veiculo : v);
    }

    // CRUD - Insumos
    public void adicionarInsumo(Insumo insumo) {
        insumo.setId(getNextId(insumos));
        insumos.add(insumo);
    }

    public Insumo buscarInsumoPorId(int id) {
        return insumos.stream().filter(i -> i.getId() == id).findFirst().orElse(null);
    }

    public List<Insumo> listarInsumos() {
        return new ArrayList<>(insumos);
    }

    public List<Insumo> listarInsumosComBaixoEstoque() {
        return insumos.stream().filter(Insumo::precisaPedido).toList();
    }

    public void atualizarInsumo(Insumo insumo) {
        insumos.replaceAll(i -> i.getId() == insumo.getId() ? insumo : i);
    }

    // CRUD - Ordens de Serviço
    public void adicionarOrdem(OrdemServico ordem) {
        ordem.setId(getNextId(ordens));
        ordens.add(ordem);
    }

    public OrdemServico buscarOrdemPorId(int id) {
        return ordens.stream().filter(o -> o.getId() == id).findFirst().orElse(null);
    }

    public List<OrdemServico> listarOrdensDoCliente(int clienteId) {
        return ordens.stream().filter(o -> o.getClienteId() == clienteId).toList();
    }

    public List<OrdemServico> listarOrdens() {
        return new ArrayList<>(ordens);
    }

    public List<OrdemServico> listarOrdensPorStatus(String status) {
        return ordens.stream().filter(o -> o.getStatus().equals(status)).toList();
    }

    public void atualizarOrdem(OrdemServico ordem) {
        ordens.replaceAll(o -> o.getId() == ordem.getId() ? ordem : o);
    }

    // CRUD - Reservas
    public void adicionarReserva(Reserva reserva) {
        reserva.setId(getNextId(reservas));
        reserva.gerarVoucher();
        reservas.add(reserva);
    }

    public Reserva buscarReservaPorId(int id) {
        return reservas.stream().filter(r -> r.getId() == id).findFirst().orElse(null);
    }

    public List<Reserva> listarReservasDoCliente(int clienteId) {
        return reservas.stream().filter(r -> r.getClienteId() == clienteId).toList();
    }

    public List<Reserva> listarReservas() {
        return new ArrayList<>(reservas);
    }

    public void atualizarReserva(Reserva reserva) {
        reservas.replaceAll(r -> r.getId() == reserva.getId() ? reserva : r);
    }

    // CRUD - Parceiros
    public void adicionarParceiro(Parceiro parceiro) {
        parceiro.setId(getNextId(parceiros));
        parceiros.add(parceiro);
    }

    public Parceiro buscarParceiroaPorId(int id) {
        return parceiros.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }

    public List<Parceiro> listarParceiros() {
        return new ArrayList<>(parceiros);
    }

    public List<Parceiro> listarParceirosPorTipo(String tipo) {
        return parceiros.stream().filter(p -> p.getTipo().equals(tipo)).toList();
    }

    public void atualizarParceiro(Parceiro parceiro) {
        parceiros.replaceAll(p -> p.getId() == parceiro.getId() ? parceiro : p);
    }

    // CRUD - Contas a Pagar
    public void adicionarContaPagar(ContaPagar conta) {
        conta.setId(getNextId(contasPagar));
        contasPagar.add(conta);
    }

    public ContaPagar buscarContaPagarPorId(int id) {
        return contasPagar.stream().filter(c -> c.getId() == id).findFirst().orElse(null);
    }

    public List<ContaPagar> listarContasPagar() {
        return new ArrayList<>(contasPagar);
    }

    public List<ContaPagar> listarContasPagarPendentes() {
        return contasPagar.stream().filter(c -> !c.getStatus().equals("PAGO")).toList();
    }

    public List<ContaPagar> listarContasPagarVencidas() {
        return contasPagar.stream().filter(ContaPagar::estaVencida).toList();
    }

    public void atualizarContaPagar(ContaPagar conta) {
        contasPagar.replaceAll(c -> c.getId() == conta.getId() ? conta : c);
    }

    // CRUD - Manutenções
    public void adicionarManutencao(Manutencao manutencao) {
        manutencao.setId(getNextId(manutencoes));
        manutencoes.add(manutencao);
    }

    public Manutencao buscarManutencaoPorId(int id) {
        return manutencoes.stream().filter(m -> m.getId() == id).findFirst().orElse(null);
    }

    public List<Manutencao> listarManutencoes() {
        return new ArrayList<>(manutencoes);
    }

    public List<Manutencao> listarManutencoesPorVeiculo(int veiculoId) {
        return manutencoes.stream().filter(m -> m.getVeiculoId() == veiculoId).toList();
    }

    public void atualizarManutencao(Manutencao manutencao) {
        manutencoes.replaceAll(m -> m.getId() == manutencao.getId() ? manutencao : m);
    }

    // Utilitário
    private int getNextId(List<?> list) {
        return list.isEmpty() ? 1 : list.size() + 1;
    }

    // Métodos de Relatório
    public double calcularOTIF() {
        if (ordens.isEmpty()) return 0;
        long perfeitas = ordens.stream()
            .filter(o -> o.getStatus().equals("ENTREGUE") && o.estaNoTempo())
            .count();
        return (perfeitas * 100.0) / ordens.size();
    }

    public double calcularCustoPorKM() {
        // Calcula custo operacional por km
        double custosManutencao = manutencoes.stream().mapToDouble(Manutencao::getCusto).sum();
        double quilometragemTotal = veiculos.stream().mapToDouble(Veiculo::getQuilometragem).sum();
        return quilometragemTotal > 0 ? custosManutencao / quilometragemTotal : 0;
    }

    public double calcularVendasTotaisTurismo() {
        return reservas.stream()
            .filter(r -> r.getStatus().equals("CONFIRMADA") || r.getStatus().equals("REALIZADO"))
            .mapToDouble(Reserva::getValorTotal)
            .sum();
    }

    public double calcularCustoTotalTurismo() {
        return contasPagar.stream().mapToDouble(ContaPagar::getValorTotal).sum();
    }
}
