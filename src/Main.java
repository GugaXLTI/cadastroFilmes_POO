	import java.util.Scanner;
	import java.util.Locale;
	import java.util.ArrayList;
	
	public class Main {
		public static void main(String[] args) {
			Locale.setDefault(Locale.US);
			Scanner sc = new Scanner(System.in);
	
			ArrayList<Filme> filmes = new ArrayList<>();
			
			int op;
			String usuario = "";
			String senha = "";
			String conta_usuario = "";
			String conta_senha = "";
			String remover_filme = "";
			boolean conta_criada = false;
			boolean login = false;
			
			System.out.println("Escolha uma das opções abaixo: ");
			System.out.println("");
			
			do {
				
			
			
			System.out.println("[1] - CRIAR CONTA");
			System.out.println("[2] - LOGIN");
			System.out.println("[3] - CADASTRAR FILME");
			System.out.println("[4] - BUSCAR FILME");
			System.out.println("[5] - REMOVER FILME");
			System.out.println("[6] - LISTAR FILMES");
			System.out.println("[7] - SAIR");
			op = sc.nextInt();
			sc.nextLine();
			
			switch(op) {
			
			case 1:
				
				if(conta_criada) {
					System.out.println("Conta já existente.");
				}
				else {
					System.out.println("### CRIAR CONTA ### ");
					System.out.println("");
					
					System.out.println("Crie seu usuário: ");
					usuario = sc.nextLine();
					
					System.out.println("Crie sua senha: ");
					senha = sc.nextLine();
					
					conta_criada = true;
					
					System.out.println("Conta criada com sucesso!");
				}
				break;
				
			case 2:
				
				if(!conta_criada) {
					System.out.println("Crie uma conta primeiro.");
				}
				else if(login) {
					System.out.println("Login já realizado.");
				}
				else {
					while(!login) {
						System.out.println("### LOGIN ###");
						System.out.println("");
						
						System.out.println("Digite seu usuário: ");
						conta_usuario = sc.nextLine();
						
						System.out.println("Digite sua senha: ");
						conta_senha = sc.nextLine();
						
						if(conta_usuario.equals(usuario) && conta_senha.equals(senha)) {
							login = true;
							System.out.println("Login realizado com sucesso!");
						}
						else {
							System.out.println("Usuário ou senha incorretos.");	
						}
					}
				}
				break;
				
			case 3:
				if(!conta_criada) {
					System.out.println("Crie uma conta primeiro.");
				}
				else if(!login) {
					System.out.println("Faça login para continuar.");
				}
				else {
					
					System.out.println("### CADASTRAR FILME ###");
					System.out.println("");
					
					Filme fml = new Filme();
					
					System.out.println("Nome: ");
					fml.nome = sc.nextLine();
					
					System.out.println("Diretor: ");
					fml.diretor = sc.nextLine();
					
					System.out.println("Gênero: ");
					fml.genero = sc.nextLine();
					
					System.out.println("Nota: ");
					fml.nota = sc.nextDouble();
					sc.nextLine();
					
					System.out.println("Filme adicionado com sucesso!");
					System.out.println("");
					
					filmes.add(fml);
					
				}
				break;
				
			case 4:
				
				if(!conta_criada) {
					System.out.println("Crie uma conta primeiro.");
				}
				else if(!login) {
					System.out.println("Faça login para continuar.");
				}
				else {
					
					System.out.println("### BUSCAR FILME ### ");
					System.out.println("");
					
					if(filmes.isEmpty()) {
						System.out.println("Lista vazia.");
					}
					else {
						System.out.println("Digite o nome do filme: ");
						String buscar_filme = sc.nextLine();
						boolean encontrado = false;
						for(Filme n : filmes) {
							if(buscar_filme.equalsIgnoreCase(n.nome)) {
								encontrado = true;
								
								System.out.println("");
								System.out.println("Filme encontrado!");
								System.out.println("");
								
								System.out.println("Nome: " + n.nome);
								System.out.println("Diretor: " + n.diretor);
								System.out.println("Gênero: " + n.genero);
								System.out.printf("Nota: %.2f", n.nota);
								System.out.println("");
							}
						}
						if(!encontrado) {
							System.out.println("Filme não encontrado.");
						}
						
					}
				}
				break;
				
			case 5:
				
				if(!conta_criada) {
					System.out.println("Crie uma conta primeiro.");
				}
				else if(!login) {
					System.out.println("Faça login para continuar.");
				}
				else {
					System.out.println("### REMOVER FILME ### ");
					System.out.println("");
					
					System.out.println("Digite o nome do filme: ");
					remover_filme = sc.nextLine();	
					int posicao = -1;
					
					for(int i = 0; i < filmes.size(); i++) {
						if(filmes.get(i).nome.equalsIgnoreCase(remover_filme)) {
							posicao = i;
							break;
						}
					}
					if(posicao != -1) {
						filmes.remove(posicao);
						System.out.println("Filme removido com sucesso!");
					}
					else {
						System.out.println("Filme não encontrado.");
					}
				}
				break;
				
			case 6:
				
				if(!conta_criada) {
					System.out.println("Crie uma conta primeiro.");
				}
				else if(!login) {
					System.out.println("Faça login para continuar.");
				}
				else {
					if(filmes.isEmpty()) {
						System.out.println("Nenhum filme cadastrado.");
					}
					else {
						System.out.println("### LISTAR FILMES ###");
						System.out.println("");
						
					for(Filme n : filmes) {
						System.out.println("Nome: " + n.nome);
						System.out.println("Diretor: " + n.diretor);
						System.out.println("Gênero: " + n.genero);
						System.out.printf("Nota: %.2f%n", n .nota);
						System.out.println(""); 
					}
						
					}
				}
				break;
				
			case 7:
				
				System.out.println("Programa encerrado.");
				break;
				
			default:
				
				System.out.println("Opção inválida.");
				break;
				
				
				
				
			} // chave Switch;
			
			
			
			
			}while(op != 7);
			
			
			sc.close();
		}
	}