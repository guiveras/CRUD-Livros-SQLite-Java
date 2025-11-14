package Atividade_Avaliativa;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LivroDAO {

    public void criarTabelaSeNaoExistir() {
        String sql = """
        CREATE TABLE IF NOT EXISTS livros (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            titulo TEXT NOT NULL,
            autor TEXT,
            ano INTEGER,
            preco REAL
        );
        """;
        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void inserir(Livro c) {
        String sql = "INSERT INTO livros (titulo, autor, ano, preco) VALUES (?, ?, ?, ?);";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getTitulo());
            ps.setString(2, c.getAutor());
            ps.setInt(3, c.getAno());
            ps.setDouble(4, c.getPreco());
            ps.executeUpdate();
            System.out.println("Livro cadastrado com sucesso!");
        } catch (SQLException e) {
            System.out.println("Erro ao inserir livro: " + e.getMessage());
        }
    }

    public List<Livro> listar() {
        List<Livro> lista = new ArrayList<>();
        String sql = "SELECT id, titulo, autor, ano, preco FROM livros";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Livro c = new Livro(
                    rs.getInt("id"),
                    rs.getString("titulo"),
                    rs.getString("autor"),
                    rs.getInt("ano"),
                    rs.getDouble("preco")
                );
                lista.add(c);
            }
        } catch (SQLException e) {
            System.out.println("Erro ao listar livros: " + e.getMessage());
        }
        return lista;
    }

    public void atualizar(Livro c) {
        String sql = "UPDATE livros SET titulo = ?, autor = ?, ano = ?, preco = ? WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getTitulo());
            ps.setString(2, c.getAutor());
            ps.setInt(3, c.getAno());
            ps.setDouble(4, c.getPreco());
            ps.setInt(5, c.getId());
            int linhas = ps.executeUpdate();
            if (linhas > 0) {
                System.out.println("Livro atualizado com sucesso!"); 
            } else {
                System.out.println("Nenhum livro encontrado com esse ID."); 
            }
        } catch (SQLException e) {
            System.out.println("Erro ao atualizar livro: " + e.getMessage());
        }
    }

    public void excluir(int id) {
        String sql = "DELETE FROM livros WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int linhas = ps.executeUpdate();
            if (linhas > 0) {
                System.out.println("Livro excluído com sucesso!"); 
            } else {
                System.out.println("Nenhum livro encontrado com esse ID."); 
            }
        } catch (SQLException e) {
            System.out.println("Erro ao excluir livro: " + e.getMessage());
        }
    }
}