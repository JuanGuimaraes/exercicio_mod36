/**
 * 
 */
package br.com.juan.dao.jpa;

import br.com.juan.dao.generic.jpa.IGenericJapDAO;
import br.com.juan.domain.jpa.VendaJpa;
import br.com.juan.exceptions.DAOException;
import br.com.juan.exceptions.TipoChaveNaoEncontradaException;


public interface IVendaJpaDAO extends IGenericJapDAO<VendaJpa, Long>{

	public void finalizarVenda(VendaJpa venda) throws TipoChaveNaoEncontradaException, DAOException;
	
	public void cancelarVenda(VendaJpa venda) throws TipoChaveNaoEncontradaException, DAOException;
	
	public VendaJpa consultarComCollection(Long id);
}
