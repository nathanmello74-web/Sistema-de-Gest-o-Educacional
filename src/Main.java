import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Aluno> alunos = new ArrayList<>();
        List<Professor> professores = new ArrayList<>();
        List<Curso> cursos = new ArrayList<>();
        List<Turma> turmas = new ArrayList<>();


        Aluno alunoBase = new Aluno("251353565", "ads", "nathan", "1234");
        Professor profBase = new Professor("EdmarSenne", "12345", "POO", "01");
        CursoPresencial cursoPres = new CursoPresencial("Sala B", "Engenharia de Software", 101, 60);
        CursoEAD cursoEad = new CursoEAD("Sistemas", 102, 40, "Studeo");
        Administrador admin = new Administrador("Admin", "admin", "Coordenador");

                alunos.add(alunoBase);
                professores.add(profBase);
                cursos.add(cursoPres);
                cursos.add(cursoEad);

                Turma turmaBase = new Turma(99, profBase, cursoPres);
                turmaBase.adicionarAluno(alunoBase);
                turmas.add(turmaBase);

                int opcao = -1;
                while (opcao != 0) {
                    System.out.println("\n=== SISTEMA DE GESTÃO EDUCACIONAL (SGE) ===");
                    System.out.println("1 - Cadastrar Aluno");
                    System.out.println("2 - Cadastrar Professor");
                    System.out.println("3 - Cadastrar Curso (Presencial / EAD)");
                    System.out.println("4 - Criar Turma e Matricular Aluno");
                    System.out.println("5 - Registrar Avaliação e Nota");
                    System.out.println("6 - Gerar Relatórios Gerais (Polimorfismo)");
                    System.out.println("7 - Testar Autenticação de Usuário");
                    System.out.println("0 - Sair");
                    System.out.print("Escolha uma opção: ");
                    opcao = sc.nextInt();
                    sc.nextLine(); // Limpa buffer

                    switch (opcao) {
                        case 1:
                            System.out.print("Nome do aluno: ");
                            String nomeAluno = sc.nextLine();
                            System.out.print("Senha: ");
                            String senhaAluno = sc.nextLine();
                            System.out.print("Matrícula: ");
                            String matricula = sc.nextLine();
                            System.out.print("Curso: ");
                            String nomeCursoAluno = sc.nextLine();
                            alunos.add(new Aluno(nomeAluno, senhaAluno, matricula, nomeCursoAluno));
                            System.out.println("Aluno cadastrado!");
                            break;

                        case 2:
                            System.out.print("Nome do professor: ");
                            String nomeProf = sc.nextLine();
                            System.out.print("Senha: ");
                            String senhaProf = sc.nextLine();
                            System.out.print("Especialidade: ");
                            String esp = sc.nextLine();
                            System.out.print("Registro: ");
                            String reg = sc.nextLine();
                            professores.add(new Professor(esp, reg, nomeProf, senhaProf));
                            System.out.println("Professor cadastrado!");
                            break;

                        case 3:
                            System.out.print("Tipo (1 - Presencial | 2 - EAD): ");
                            int tipo = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Nome do curso: ");
                            String nomeC = sc.nextLine();
                            System.out.print("Código (número): ");
                            int codC = sc.nextInt();
                            System.out.print("Carga horária: ");
                            double ch = sc.nextDouble();
                            sc.nextLine();
                            if (tipo == 1) {
                                System.out.print("Sala de aula: ");
                                String sala = sc.nextLine();
                                cursos.add(new CursoPresencial(sala, nomeC, codC, ch));
                            } else {
                                System.out.print("Plataforma virtual: ");
                                String plat = sc.nextLine();
                                cursos.add(new CursoEAD(nomeC, codC, ch, plat));
                            }
                            System.out.println("Curso cadastrado!");
                            break;

                        case 4:
                            if (professores.isEmpty() || cursos.isEmpty() || alunos.isEmpty()) {
                                System.out.println("Cadastre professor, curso e aluno primeiro.");
                                break;
                            }
                            System.out.print("Código da nova turma: ");
                            int codTurma = sc.nextInt();
                            sc.nextLine();
                            Turma novaTurma = new Turma(codTurma, professores.get(0), cursos.get(0));
                            novaTurma.adicionarAluno(alunos.get(alunos.size() - 1));
                            turmas.add(novaTurma);
                            System.out.println("Turma criada com o último aluno cadastrado!");
                            break;

                        case 5:
                            if (turmas.isEmpty() || alunos.isEmpty()) {
                                System.out.println("Nenhuma turma ou aluno disponível.");
                                break;
                            }
                            System.out.print("Descrição da avaliação (ex: Prova 1): ");
                            String desc = sc.nextLine();
                            System.out.print("Nota (0 a 10): ");
                            double nota = sc.nextDouble();
                            sc.nextLine();
                            Avaliacao av = new Avaliacao(desc);
                            av.atribuirNota(nota);
                            turmas.get(0).registrarAvaliacao(alunos.get(0), av);
                            System.out.println("Avaliação processada para " + alunos.get(0).getNome());
                            break;

                        case 6:
                            System.out.println("\n--- RELATÓRIOS CONSOLIDADOS ---");
                            for (Aluno a : alunos) a.gerarRelatorio();
                            for (Professor p : professores) p.gerarRelatorio();
                            System.out.println("=== RELATÓRIO DE CURSOS ===");
                            for (Curso c : cursos) c.gerarRelatorio();
                            break;

                        case 7:
                            System.out.print("Login: ");
                            String login = sc.nextLine();
                            System.out.print("Senha: ");
                            String senha = sc.nextLine();
                            boolean autenticado = admin.autenticar(login, senha);
                            for (Aluno a : alunos) if (a.autenticar(login, senha)) autenticado = true;
                            for (Professor p : professores) if (p.autenticar(login, senha)) autenticado = true;
                            System.out.println(autenticado ? "Acesso PERMITIDO!" : "Acesso NEGADO!");
                            break;

                        case 0:
                            System.out.println("Encerrando SGE...");
                            break;

                        default:
                            System.out.println("Opção inválida.");
                    }
                }
        sc.close();
    }
}

