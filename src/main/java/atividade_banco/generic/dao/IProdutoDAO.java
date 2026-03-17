package atividade_banco.generic.dao;

import java.util.List;

import atividade_banco.domin.Produto;

/**
 * @author rodrigo.pires
 *
 */
public interface IProdutoDAO {

	public Integer cadastrar(Produto cliente) throws Exception;
	
	public Integer atualizar(Produto cliente) throws Exception;
	
	public Produto buscar(String codigo) throws Exception;
	
	public List<Produto> buscarTodos() throws Exception;
	
	public Integer excluir(Produto cliente) throws Exception;
}
