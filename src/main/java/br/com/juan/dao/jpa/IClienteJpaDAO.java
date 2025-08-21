/**
 * 
 */
package br.com.juan.dao.jpa;

import br.com.juan.dao.generic.jpa.IGenericJapDAO;
import br.com.juan.domain.jpa.Persistente;

public interface IClienteJpaDAO<T extends Persistente> extends IGenericJapDAO<T, Long>{

}
