/**
 * 
 */
package br.com.juan.dao.jpa;

import br.com.juan.dao.generic.jpa.GenericJpaDB1DAO;
import br.com.juan.domain.jpa.ProdutoJpa;


public class ProdutoJpaDAO extends GenericJpaDB1DAO<ProdutoJpa, Long> implements IProdutoJpaDAO {

	public ProdutoJpaDAO() {
		super(ProdutoJpa.class);
	}

}
