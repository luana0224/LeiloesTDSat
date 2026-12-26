/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */



import java.sql.PreparedStatement;
import java.sql.Connection;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.SQLException;


public class ProdutosDAO {
    
    Connection conn;
    PreparedStatement prep;
    ResultSet resultset;
    ArrayList<ProdutosDTO> listagem = new ArrayList<>();
    
    public void cadastrarProduto (ProdutosDTO produto){
        String sql  = "INSERT INTO produtos (nome, valor, status) VALUES (?,?,?)";
        conn = new conectaDAO().connectDB();
        
        if (conn == null) {
            JOptionPane.showMessageDialog(null, "Erro ao conectar com banco de dado)");
        return;
        }
        //conn = new conectaDAO().connectDB();
        
        try {
            prep = conn.prepareStatement(sql);
            prep.setString(1, produto.getNome());
            prep.setInt(2, produto.getValor());
            prep.setString(3, produto.getStatus());
            prep.executeUpdate();
            JOptionPane.showMessageDialog(null, "Cadastro realizado!");
   
        }catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar o item" + erro.getMessage());
 
        }finally {
            fecharRecursos();
        }
        
    }
    
    public ArrayList<ProdutosDTO> listarProdutos(){
         String sql  = "SELECT id, nome, valor, status FROM produtos";
         listagem.clear();
         conn = new conectaDAO().connectDB();
         
         if (conn == null) {
             return listagem;
    }
    
         try {
             prep = conn.prepareStatement(sql);
             resultset = prep.executeQuery();
             
             while (resultset.next()) {
                 ProdutosDTO p = new ProdutosDTO();
                 p.setId(resultset.getInt("id"));
                 p.setNome(resultset.getString("nome"));
                 p.setValor(resultset.getInt("valor"));
                 p.setStatus(resultset.getString("status"));
                 listagem.add(p);
             }
         }catch (SQLException erro)  {
         JOptionPane.showMessageDialog(null,  "Erro ao listar os produtos" + erro.getMessage());   
         }  finally {
             fecharRecursos();
         } 
             return listagem;
             
         }
    
    public boolean venderProduto(int idProduto) {
        String sql  = "UPDATE produtos SET status = ? WHERE id = ?";
        conn = new conectaDAO().connectDB();
        
        if (conn == null) {
             JOptionPane.showMessageDialog(null,  "Erro ao conectar com banco" );   
             return false;
        }
    
        try {
            prep = conn.prepareStatement(sql);
            prep.setString(1, "Vendido");
            prep.setInt(2, idProduto);
            int linhasAfetadas =  prep.executeUpdate();
            return linhasAfetadas > 0;
              
        }catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ao vender o produto" + erro.getMessage());
            return false;
        }finally {
            fecharRecursos();
        }
        
    }
         public ArrayList<ProdutosDTO> listarProdutosVendidos(){
         String sql  = "SELECT id, nome, valor, status FROM produtos WHERE status = ? ORDER BY id";
         ArrayList<ProdutosDTO> vendidos = new ArrayList<>();
         
         conn = new conectaDAO().connectDB();
         
         if (conn == null) {
             return vendidos;
    }
        try {
            prep = conn.prepareStatement(sql);
            prep.setString(1, "Vendido");
           resultset =  prep.executeQuery();
           
           while (resultset.next()) {
               ProdutosDTO p = new ProdutosDTO();
                p.setId(resultset.getInt("id"));
                p.setNome(resultset.getString("nome"));
                p.setValor(resultset.getInt("valor"));
                p.setStatus(resultset.getString("status"));
                vendidos.add(p);
           }
         }catch (SQLException erro) {
            JOptionPane.showMessageDialog(null, "Erro ao listar produtos vendidos" + erro.getMessage());
         }finally {
            fecharRecursos();
        }  
           return vendidos;
         }       
        
    private void fecharRecursos() {
        try {
            if (resultset != null) resultset.close();
            if (prep != null) prep.close();
            if (conn != null) conn.close();
            
        }catch (SQLException e) {
            System.out.println("Erro ao fechar recursos" + e.getMessage());
        }
    }
    
        
}

