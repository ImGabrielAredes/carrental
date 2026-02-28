package com.carrentalsystem.app.repository;
import com.carrentalsystem.app.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository <Usuario, Long>{
    Optional<Usuario> findByEmail(String email);
    long countByTipoUsuario(com.carrentalsystem.app.model.TipoUsuario tipoUsuario);
    

    @Query(value = "select * from carrental_db.usuario where email = :email and senha = :senha", nativeQuery = true)
    public Usuario login(@Param("email") String email, @Param("senha") String senha);

    Usuario findByEmailAndSenha(String email, String senha);
}