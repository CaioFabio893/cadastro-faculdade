package com.example.senac.cadastroFaculdade.config;

import java.util.Arrays;
import java.util.Date;

import com.example.senac.cadastroFaculdade.entities.Aluno;
import com.example.senac.cadastroFaculdade.entities.Fornecedor;
import com.example.senac.cadastroFaculdade.entities.Professor;
import com.example.senac.cadastroFaculdade.repository.AlunoRepository;
import com.example.senac.cadastroFaculdade.repository.FornecedorRepository;
import com.example.senac.cadastroFaculdade.repository.ProfessorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;



@Configuration
@Profile("test") // Só roda quando o profile "test" estiver ativo
public class TestConfig implements CommandLineRunner {

    @Autowired
    private AlunoRepository alunoRepository;

    @Autowired
    private ProfessorRepository professorRepository;

    @Autowired
    private FornecedorRepository fornecedorRepository;

    @Override
    public void run(String... args) throws Exception {

        Aluno a1 = new Aluno(new Date(), "Rua das Flores, 123", null, "Maria Silva", "F", "11999999999", "12345678900", "MG123456", "2023001", "ADS");
        Aluno a2 = new Aluno(new Date(), "Av. Paulista, 1000", null, "João Oliveira", "M", "11888888888", "98765432100", "SP654321", "2023002", "Engenharia");
        Aluno a3 = new Aluno(new Date(), "Rua das Laranjeiras, 50", null, "Ana Souza", "F", "11777777777", "11122233344", "RJ111222", "2023003", "Medicina");
        Aluno a4 = new Aluno(new Date(), "Rua Bahia, 20", null, "Carlos Pereira", "M", "11666666666", "55566677788", "MG222333", "2023004", "Direito");
        Aluno a5 = new Aluno(new Date(), "Rua Goiás, 10", null, "Juliana Lima", "F", "11555555555", "99900011122", "SP333444", "2023005", "Arquitetura");
        Aluno a6 = new Aluno(new Date(), "Rua Ceará, 15", null, "Pedro Henrique", "M", "11444444444", "44455566677", "BA444555", "2023006", "Engenharia Civil");
        Aluno a7 = new Aluno(new Date(), "Rua Pará, 60", null, "Lucas Almeida", "M", "11333333333", "88899900011", "PE555666", "2023007", "História");
        Aluno a8 = new Aluno(new Date(), "Rua Amazonas, 70", null, "Fernanda Costa", "F", "11222222222", "22233344455", "RS666777", "2023008", "Biologia");
        Aluno a9 = new Aluno(new Date(), "Rua Paraná, 80", null, "Marcos Vinicius", "M", "11111111111", "66677788899", "SC777888", "2023009", "Física");
        Aluno a10 = new Aluno(new Date(), "Rua Tocantins, 90", null, "Patrícia Gomes", "F", "11000000000", "33344455566", "PR888999", "2023010", "Química");

        alunoRepository.saveAll(java.util.List.of(a1,a2,a3,a4,a5,a6,a7,a8,a9,a10));


        Professor p1 = new Professor(new Date(), "Rua A, 50", null, "Carlos Souza", "M", "11777777777", "12312312312", "RG12345", "SIAPE001", "Computação", 8000.0);
        Professor p2 = new Professor(new Date(), "Rua B, 80", null, "Fernanda Lima", "F", "11666666666", "32132132132", "RG54321", "SIAPE002", "Matemática", 7500.0);
        Professor p3 = new Professor(new Date(), "Rua C, 90", null, "Ricardo Alves", "M", "11555555555", "55544433322", "RG67890", "SIAPE003", "Física", 7000.0);
        Professor p4 = new Professor(new Date(), "Rua D, 120", null, "Mariana Santos", "F", "11444444444", "22233344455", "RG09876", "SIAPE004", "Química", 7200.0);
        Professor p5 = new Professor(new Date(), "Rua E, 10", null, "José Pereira", "M", "11333333333", "11122233344", "RG11223", "SIAPE005", "História", 6800.0);
        Professor p6 = new Professor(new Date(), "Rua F, 15", null, "Cláudia Mendes", "F", "11222222222", "99988877766", "RG44556", "SIAPE006", "Geografia", 6900.0);
        Professor p7 = new Professor(new Date(), "Rua G, 18", null, "André Silva", "M", "11111111111", "66655544433", "RG77889", "SIAPE007", "Engenharia", 8500.0);
        Professor p8 = new Professor(new Date(), "Rua H, 22", null, "Roberta Oliveira", "F", "11000000000", "44433322211", "RG99001", "SIAPE008", "Medicina", 12000.0);
        Professor p9 = new Professor(new Date(), "Rua I, 30", null, "Paulo Gomes", "M", "11987654321", "12398745632", "RG33445", "SIAPE009", "Direito", 9300.0);
        Professor p10 = new Professor(new Date(), "Rua J, 40", null, "Tatiana Rocha", "F", "11876543210", "78945612398", "RG55667", "SIAPE010", "Arquitetura", 9100.0);

        professorRepository.saveAll(java.util.List.of(p1,p2,p3,p4,p5,p6,p7,p8,p9,p10));


        Fornecedor f1 = new Fornecedor(new Date(), "Rua C, 200", null, "Livraria Central", "M", "11555555555", "11222333000144", "IS123456", "Livros LTDA", "FORN001", "Material Didático");
        Fornecedor f2 = new Fornecedor(new Date(), "Rua D, 300", null, "Cia Tecnologia", "M", "11444444444", "22333444000155", "IS654321", "Tech SA", "FORN002", "Equipamentos de TI");
        Fornecedor f3 = new Fornecedor(new Date(), "Rua E, 400", null, "Papelaria Brasil", "M", "11333333333", "33444555000166", "IS112233", "Papelaria ME", "FORN003", "Material de Escritório");
        Fornecedor f4 = new Fornecedor(new Date(), "Rua F, 500", null, "Alimentos Gomes", "M", "11222222222", "44555666000177", "IS445566", "Gomes LTDA", "FORN004", "Alimentos");
        Fornecedor f5 = new Fornecedor(new Date(), "Rua G, 600", null, "Limpeza Total", "M", "11111111111", "55666777000188", "IS778899", "Total SA", "FORN005", "Produtos de Limpeza");
        Fornecedor f6 = new Fornecedor(new Date(), "Rua H, 700", null, "Construtora Alpha", "M", "11987654321", "66777888000199", "IS990011", "Alpha Construções", "FORN006", "Materiais de Construção");
        Fornecedor f7 = new Fornecedor(new Date(), "Rua I, 800", null, "Uniformes Beta", "M", "11876543210", "77888999000100", "IS223344", "Beta Confecções", "FORN007", "Uniformes");
        Fornecedor f8 = new Fornecedor(new Date(), "Rua J, 900", null, "Editora Delta", "M", "11765432109", "88999000111211", "IS556677", "Delta Editora", "FORN008", "Livros");
        Fornecedor f9 = new Fornecedor(new Date(), "Rua K, 1000", null, "Transportes Omega", "M", "11654321098", "99000111222322", "IS889900", "Omega Transportes", "FORN009", "Logística");
        Fornecedor f10 = new Fornecedor(new Date(), "Rua L, 1100", null, "Café Bom Sabor", "M", "11543210987", "11122233344455", "IS334455", "Bom Sabor Ltda", "FORN010", "Bebidas");

        fornecedorRepository.saveAll(java.util.List.of(f1,f2,f3,f4,f5,f6,f7,f8,f9,f10));


        System.out.println("✅ Dados iniciais inseridos com sucesso!");
    }
}