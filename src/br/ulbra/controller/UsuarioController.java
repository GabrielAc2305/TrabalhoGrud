
package br.ulbra.controller;

import br.ulbra.dao.UsuarioDAO;
import br.ulbra.model.Usuario;
import java.sql.SQLException;
import static sun.security.jgss.GSSUtil.login;


public class UsuarioController {
    private UsuarioDAO dao=new UsuarioDAO();
    
    public void salvar(Usuario u) throws SQLException {
       dao.salvar(u);
    }
    public void buscarPorId(Usuario u)throws SQLException {
        dao.buscarPorId(0);
    }
   public void listar(Usuario u)throws SQLException {
    dao.listar();
   }
   public void atualizar(Usuario u)throws SQLException {
       dao.atualizar(u);
   }
   public void autenticar(Usuario u)throws SQLException {
       dao.autenticar(login, senha);
       
   }
   public void remover(Usuario u)throws SQLException {
       dao.remover(0);
   }
   public void existeLogin(Usuario u)throws SQLException {
       dao.existeLogin(login);
       
   }
}
