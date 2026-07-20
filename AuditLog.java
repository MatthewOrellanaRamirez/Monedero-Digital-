package com.monedero.digital.dao;

import com.monedero.digital.model.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserDaoImpl implements UserDao {

    private final EntityManager entityManager;

    public UserDaoImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public User saveUser(User user) {
        // Llamada al procedimiento almacenado sp_register_user
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_register_user");
        query.registerStoredProcedureParameter("p_name", String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_email", String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_password", String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_role", String.class, ParameterMode.IN);

        query.setParameter("p_name", user.getName());
        query.setParameter("p_email", user.getEmail());
        query.setParameter("p_password", user.getPassword());
        query.setParameter("p_role", user.getRole());

        query.execute();
        return user;
    }

    @Override
    public User findByEmail(String email) {
        // Llamada al procedimiento almacenado sp_get_user_by_email
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_get_user_by_email", User.class);
        query.registerStoredProcedureParameter("p_email", String.class, ParameterMode.IN);
        query.setParameter("p_email", email);

        query.execute();
        
        List<?> result = query.getResultList();
        if (result.isEmpty()) {
            return null;
        }
        return (User) result.get(0);
    }
}