import java.util.*;
import java.time.LocalDate;

public class TaskManager {
        private void addCommentToTask(Scanner scanner) {
            listTasks();
            System.out.print("Digite o título da tarefa para comentar: ");
            String title = scanner.nextLine();
            for (Task t : tasks) {
                if (t.getTitle().equals(title)) {
                    System.out.print("Comentário: ");
                    String comment = scanner.nextLine();
                    t.addComment(comment);
                    System.out.println("Comentário adicionado.");
                    return;
                }
            }
            System.out.println("Tarefa não encontrada.");
        }

        private void searchTasks(Scanner scanner) {
            System.out.print("Digite palavra-chave para buscar: ");
            String keyword = scanner.nextLine().toLowerCase();
            System.out.println("Resultados:");
            for (Task t : tasks) {
                if (t.getTitle().toLowerCase().contains(keyword) || t.getDescription().toLowerCase().contains(keyword)) {
                    System.out.printf("%s | %s | Prazo: %s | Responsável: %s | Status: %s | Prioridade: %d\n",
                        t.getTitle(), t.getDescription(), t.getDeadline(), t.getResponsible().getName(), t.getStatus(), t.getPriority());
                }
            }
        }
    private List<User> users = new ArrayList<>();
    private List<Task> tasks = new ArrayList<>();
    private User loggedUser = null;

    public void run() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Bem-vindo ao Gestor de Tarefas!");
        seedDemoUsers();
        login(scanner);
        int option;
        do {
            showMenu();
            option = scanner.nextInt();
            scanner.nextLine();
            switch(option) {
                case 1: createTask(scanner); break;
                case 2: listTasks(); break;
                case 3: updateTaskStatus(scanner); break;
                case 4: showTaskHistory(); break;
                case 5: registerUser(scanner); break;
                case 6: listTasksByUser(scanner); break;
                case 7: filterTasksByStatus(scanner); break;
                case 8: deleteTask(scanner); break;
                case 9: editTask(scanner); break;
                case 10: listOverdueTasks(); break;
                case 11: addCommentToTask(scanner); break;
                case 12: searchTasks(scanner); break;
                case 0: System.out.println("Saindo..."); break;
                default: System.out.println("Opção inválida.");
            }
        } while(option != 0);
    }

    private void seedDemoUsers() {
        users.add(new User("admin", "1234", "Administrador"));
        users.add(new User("joao", "abcd", "João Silva"));
        users.add(new User("maria", "pass", "Maria Souza"));
    }

    private void login(Scanner scanner) {
        while (loggedUser == null) {
            System.out.print("Usuário: ");
            String username = scanner.nextLine();
            System.out.print("Senha: ");
            String password = scanner.nextLine();
            for (User u : users) {
                if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                    loggedUser = u;
                    System.out.println("Login bem-sucedido! Bem-vindo, " + u.getName());
                    return;
                }
            }
            System.out.println("Usuário ou senha incorretos.");
        }
    }

    private void showMenu() {
        System.out.println("\nMenu:");
        System.out.println("1. Criar tarefa");
        System.out.println("2. Listar tarefas");
        System.out.println("3. Atualizar status de tarefa");
        System.out.println("4. Histórico de tarefas");
        System.out.println("5. Cadastrar novo usuário");
        System.out.println("6. Listar tarefas por responsável");
        System.out.println("7. Filtrar tarefas por status");
        System.out.println("8. Excluir tarefa");
        System.out.println("9. Editar tarefa");
        System.out.println("10. Listar tarefas atrasadas");
        System.out.println("11. Adicionar comentário em tarefa");
        System.out.println("12. Buscar tarefa por palavra-chave");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }
    private void filterTasksByStatus(Scanner scanner) {
        System.out.println("Selecione o status:");
        System.out.println("1. Pendente\n2. Em execução\n3. Concluída");
        int s = scanner.nextInt();
        scanner.nextLine();
        Task.Status status = Task.Status.PENDING;
        if (s == 2) status = Task.Status.IN_PROGRESS;
        else if (s == 3) status = Task.Status.COMPLETED;
        System.out.println("Tarefas com status " + status + ":");
        for (Task t : tasks) {
            if (t.getStatus() == status) {
                System.out.printf("%s | %s | Prazo: %s | Responsável: %s\n",
                    t.getTitle(), t.getDescription(), t.getDeadline(), t.getResponsible().getName());
            }
        }
    }

    private void deleteTask(Scanner scanner) {
        listTasks();
        System.out.print("Digite o título da tarefa para excluir: ");
        String title = scanner.nextLine();
        Iterator<Task> it = tasks.iterator();
        while (it.hasNext()) {
            Task t = it.next();
            if (t.getTitle().equals(title)) {
                it.remove();
                System.out.println("Tarefa removida.");
                return;
            }
        }
        System.out.println("Tarefa não encontrada.");
    }

    private void editTask(Scanner scanner) {
        listTasks();
        System.out.print("Digite o título da tarefa para editar: ");
        String title = scanner.nextLine();
        for (Task t : tasks) {
            if (t.getTitle().equals(title)) {
                System.out.print("Novo título (enter para manter): ");
                String newTitle = scanner.nextLine();
                if (!newTitle.isEmpty()) t.setTitle(newTitle);
                System.out.print("Nova descrição (enter para manter): ");
                String newDesc = scanner.nextLine();
                if (!newDesc.isEmpty()) t.setDescription(newDesc);
                System.out.print("Novo prazo (AAAA-MM-DD, enter para manter): ");
                String newDeadline = scanner.nextLine();
                if (!newDeadline.isEmpty()) t.setDeadline(java.time.LocalDate.parse(newDeadline));
                System.out.println("Selecione novo responsável (enter para manter):");
                for (int i = 0; i < users.size(); i++) {
                    System.out.printf("%d. %s\n", i + 1, users.get(i).getName());
                }
                String idxStr = scanner.nextLine();
                if (!idxStr.isEmpty()) {
                    int idx = Integer.parseInt(idxStr);
                    t.setResponsible(users.get(idx - 1));
                }
                System.out.println("Tarefa editada.");
                return;
            }
        }
        System.out.println("Tarefa não encontrada.");
    }

    private void listOverdueTasks() {
        System.out.println("Tarefas atrasadas:");
        java.time.LocalDate today = java.time.LocalDate.now();
        for (Task t : tasks) {
            if (t.getDeadline().isBefore(today) && t.getStatus() != Task.Status.COMPLETED) {
                System.out.printf("%s | %s | Prazo: %s | Responsável: %s | Status: %s\n",
                    t.getTitle(), t.getDescription(), t.getDeadline(), t.getResponsible().getName(), t.getStatus());
            }
        }
    }

    private void createTask(Scanner scanner) {
        System.out.print("Título: ");
        String title = scanner.nextLine();
        System.out.print("Descrição: ");
        String description = scanner.nextLine();
        System.out.print("Prazo (AAAA-MM-DD): ");
        LocalDate deadline = LocalDate.parse(scanner.nextLine());
        System.out.println("Selecione o responsável:");
        for (int i = 0; i < users.size(); i++) {
            System.out.printf("%d. %s\n", i + 1, users.get(i).getName());
        }
        int idx = scanner.nextInt();
        scanner.nextLine();
        User responsible = users.get(idx - 1);
        System.out.print("Prioridade (1=Alta, 2=Média, 3=Baixa): ");
        int priority = scanner.nextInt();
        scanner.nextLine();
        Task task = new Task(title, description, deadline, responsible, priority);
        tasks.add(task);
        System.out.println("Tarefa criada com sucesso!");
    }
    private void registerUser(Scanner scanner) {
        System.out.print("Novo usuário - username: ");
        String username = scanner.nextLine();
        System.out.print("Senha: ");
        String password = scanner.nextLine();
        System.out.print("Nome: ");
        String name = scanner.nextLine();
        users.add(new User(username, password, name));
        System.out.println("Usuário cadastrado com sucesso!");
    }

    private void listTasksByUser(Scanner scanner) {
        System.out.println("Selecione o responsável:");
        for (int i = 0; i < users.size(); i++) {
            System.out.printf("%d. %s\n", i + 1, users.get(i).getName());
        }
        int idx = scanner.nextInt();
        scanner.nextLine();
        User responsible = users.get(idx - 1);
        System.out.println("Tarefas de " + responsible.getName() + ":");
        for (Task t : tasks) {
            if (t.getResponsible().equals(responsible)) {
                System.out.printf("%s | %s | Prazo: %s | Status: %s\n",
                    t.getTitle(), t.getDescription(), t.getDeadline(), t.getStatus());
            }
        }
    }

    private void listTasks() {
        System.out.println("\nTarefas:");
        for (Task t : tasks) {
            System.out.printf("%s | %s | Prazo: %s | Responsável: %s | Status: %s\n",
                t.getTitle(), t.getDescription(), t.getDeadline(), t.getResponsible().getName(), t.getStatus());
        }
    }

    private void updateTaskStatus(Scanner scanner) {
        listTasks();
        System.out.print("Digite o título da tarefa para atualizar: ");
        String title = scanner.nextLine();
        for (Task t : tasks) {
            if (t.getTitle().equals(title)) {
                System.out.println("Status atual: " + t.getStatus());
                System.out.println("1. Em execução\n2. Concluída\n3. Pendente");
                int s = scanner.nextInt();
                scanner.nextLine();
                switch(s) {
                    case 1: t.setStatus(Task.Status.IN_PROGRESS); break;
                    case 2: t.setStatus(Task.Status.COMPLETED); break;
                    case 3: t.setStatus(Task.Status.PENDING); break;
                    default: System.out.println("Opção inválida.");
                }
                System.out.println("Status atualizado!");
                return;
            }
        }
        System.out.println("Tarefa não encontrada.");
    }

    private void showTaskHistory() {
        System.out.println("\nHistórico de tarefas:");
        int pend = 0, exec = 0, concl = 0;
        for (Task t : tasks) {
            switch(t.getStatus()) {
                case PENDING: pend++; break;
                case IN_PROGRESS: exec++; break;
                case COMPLETED: concl++; break;
            }
        }
        System.out.printf("Pendentes: %d | Em execução: %d | Concluídas: %d\n", pend, exec, concl);
        System.out.println("Gráfico (simples):");
        System.out.print("Pendentes: "); for(int i=0;i<pend;i++) System.out.print("*"); System.out.println();
        System.out.print("Em execução: "); for(int i=0;i<exec;i++) System.out.print("*"); System.out.println();
        System.out.print("Concluídas: "); for(int i=0;i<concl;i++) System.out.print("*"); System.out.println();
    }
}
