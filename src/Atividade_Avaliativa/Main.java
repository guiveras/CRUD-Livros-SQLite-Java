package Atividade_Avaliativa;

import java.util.List;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        LivroDAO dao = new LivroDAO();
        dao.criarTabelaSeNaoExistir();

        int opcao = -1;
        do {
            try {
                String menu = "Sistema CRUD de Livros \n\n" +
                              "1. Cadastrar livro\n" +
                              "2. Listar livros\n" +
                              "3. Atualizar livro\n" +
                              "4. Excluir livro\n" +
                              "5. Sair\n\n" +
                              "Escolha uma opção:";
                
                String input = JOptionPane.showInputDialog(null, menu, "Menu Principal", JOptionPane.PLAIN_MESSAGE);
                
                if (input == null) { 
                    opcao = 5; 
                } else {
                    opcao = Integer.parseInt(input);
                }

                switch (opcao) {
                    case 1 -> cadastrarLivro(dao);
                    case 2 -> listarLivros(dao);
                    case 3 -> atualizarLivro(dao);
                    case 4 -> excluirLivro(dao);
                    case 5 -> JOptionPane.showMessageDialog(null, "Saindo do sistema.", "Sair", JOptionPane.INFORMATION_MESSAGE);
                    default -> JOptionPane.showMessageDialog(null, "Opção inválida. Tente novamente.", "Erro", JOptionPane.ERROR_MESSAGE);
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Entrada inválida. Digite um número para a opção.", "Erro de Entrada", JOptionPane.ERROR_MESSAGE);
                opcao = 0; 
            }
        } while (opcao != 5);
    }
    
    private static void cadastrarLivro(LivroDAO dao) {
        try {
            String titulo = JOptionPane.showInputDialog("Título:");
            if (titulo == null) return;
            String autor = JOptionPane.showInputDialog("Autor:");
            if (autor == null) return;
            
            int ano = Integer.parseInt(JOptionPane.showInputDialog("Ano de publicação (Número Inteiro):"));
            double preco = Double.parseDouble(JOptionPane.showInputDialog("Preço (ex: 45.99):"));

            Livro novoLivro = new Livro(titulo, autor, ano, preco);
            dao.inserir(novoLivro);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Erro: Ano ou Preço devem ser valores numéricos válidos.", "Erro de Cadastro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void listarLivros(LivroDAO dao) {
        List<Livro> livros = dao.listar();
        
        if (livros.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nenhum livro cadastrado.", "Lista Vazia", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder sb = new StringBuilder("Lista de Livros Cadastrados:\n\n");
        for (Livro livro : livros) { 
            sb.append(livro.toString()).append("\n"); 
        }

        JOptionPane.showMessageDialog(null, sb.toString(), "Listagem de Livros", JOptionPane.PLAIN_MESSAGE);
    }

    private static void atualizarLivro(LivroDAO dao) {
        try {
            String idInput = JOptionPane.showInputDialog("ID do livro a ser atualizado (Número Inteiro):");
            if (idInput == null) return;
            int id = Integer.parseInt(idInput);
            
            String titulo = JOptionPane.showInputDialog("Novo Título:");
            if (titulo == null) return;
            String autor = JOptionPane.showInputDialog("Novo Autor:");
            if (autor == null) return;
            
            int ano = Integer.parseInt(JOptionPane.showInputDialog("Novo Ano de publicação (Número Inteiro):"));
            double preco = Double.parseDouble(JOptionPane.showInputDialog("Novo Preço (ex: 45.99):"));
            
            // CORREÇÃO: Usa o construtor completo com ID
            Livro livroAtualizado = new Livro(id, titulo, autor, ano, preco); 
            
            dao.atualizar(livroAtualizado);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Erro: ID, Ano ou Preço devem ser valores numéricos válidos.", "Erro de Atualização", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void excluirLivro(LivroDAO dao) {
        try {
            String idInput = JOptionPane.showInputDialog("ID do livro a ser excluído (Número Inteiro):");
            if (idInput == null) return;
            int id = Integer.parseInt(idInput);
            
            int confirmacao = JOptionPane.showConfirmDialog(null, "Tem certeza que deseja excluir o Livro ID " + id + "?", "Confirmação", JOptionPane.YES_NO_OPTION);
            
            if (confirmacao == JOptionPane.YES_OPTION) {
                dao.excluir(id);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Erro: O ID deve ser um valor numérico válido.", "Erro de Exclusão", JOptionPane.ERROR_MESSAGE);
        }
    }
}