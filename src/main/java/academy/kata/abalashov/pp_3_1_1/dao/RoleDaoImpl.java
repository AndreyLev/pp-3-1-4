package academy.kata.abalashov.pp_3_1_1.dao;

import academy.kata.abalashov.pp_3_1_1.model.Role;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class RoleDaoImpl implements RoleDao {
    
    @PersistenceContext
    private EntityManager entityManager;
    
    @Override
    public List<Role> getAll() {
        return entityManager.createQuery("SELECT r FROM Role r", Role.class).getResultList();
    }
    
    @Override
    public void addRole(Role role) {
        entityManager.persist(role);
    }
    
    @Override
    
    public Role findByName(String name) {
        TypedQuery<Role> role = entityManager.createQuery("SELECT r FROM Role r WHERE r.name = :name", Role.class);
        role.setParameter("name", name);
        return role.getSingleResult();
    }
}
