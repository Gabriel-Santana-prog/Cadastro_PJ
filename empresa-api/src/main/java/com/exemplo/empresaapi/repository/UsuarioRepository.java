package com.exemplo.empresaapi.repository;

import com.exemplo.empresaapi.model.PerfilUsuario;
import com.exemplo.empresaapi.model.Usuario;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;


@Repository
public class UsuarioRepository {
    
    // Lista que simula a tabela de usuários no banco
    private final List<Usuario> usuarios = new ArrayList<>();
    
    // Gerador automático de IDs
    private final AtomicLong idGenerator = new AtomicLong(1);
    
    /**
     * Salva um novo usuário ou atualiza um existente
     */
    public Usuario save(Usuario usuario) {
        if (usuario.getId() == null) {
            // Novo usuário - gerar ID
            usuario.setId(idGenerator.getAndIncrement());
            usuarios.add(usuario);
        } else {
            // Atualizar usuário existente
            Optional<Usuario> usuarioExistente = findById(usuario.getId());
            if (usuarioExistente.isPresent()) {
                int index = usuarios.indexOf(usuarioExistente.get());
                usuarios.set(index, usuario);
            }
        }
        return usuario;
    }
    
    /**
     * Busca um usuário pelo ID
     */
    public Optional<Usuario> findById(Long id) {
        return usuarios.stream()
                .filter(usuario -> usuario.getId().equals(id))
                .findFirst();
    }
    
    /**
     * Busca um usuário pelo CPF
     */
    public Optional<Usuario> findByCpf(String cpf) {
        return usuarios.stream()
                .filter(usuario -> usuario.getCpf().equals(cpf))
                .findFirst();
    }
    
    /**
     * Busca um usuário pelo email
     */
    public Optional<Usuario> findByEmail(String email) {
        return usuarios.stream()
                .filter(usuario -> usuario.getEmail().equals(email))
                .findFirst();
    }
    
    /**
     * Lista todos os usuários
     */
    public List<Usuario> findAll() {
        return new ArrayList<>(usuarios);
    }
    
    /**
     * Lista apenas usuários ativos
     */
    public List<Usuario> findAllAtivos() {
        return usuarios.stream()
                .filter(Usuario::isAtivo)
                .collect(Collectors.toList());
    }
    
    /**
     * Lista usuários por empresa
     */
    public List<Usuario> findByEmpresaId(Long empresaId) {
        return usuarios.stream()
                .filter(usuario -> usuario.getEmpresaId().equals(empresaId))
                .collect(Collectors.toList());
    }
    
    /**
     * Lista usuários ativos por empresa
     */
    public List<Usuario> findByEmpresaIdAndAtivo(Long empresaId, boolean ativo) {
        return usuarios.stream()
                .filter(usuario -> usuario.getEmpresaId().equals(empresaId) && usuario.isAtivo() == ativo)
                .collect(Collectors.toList());
    }
    
    /**
     * Lista usuários por perfil
     */
    public List<Usuario> findByPerfil(PerfilUsuario perfil) {
        return usuarios.stream()
                .filter(usuario -> usuario.getPerfil() == perfil)
                .collect(Collectors.toList());
    }
    
    /**
     * Lista usuários ativos por perfil
     */
    public List<Usuario> findByPerfilAndAtivo(PerfilUsuario perfil, boolean ativo) {
        return usuarios.stream()
                .filter(usuario -> usuario.getPerfil() == perfil && usuario.isAtivo() == ativo)
                .collect(Collectors.toList());
    }
    
    /**
     * Lista usuários por empresa e perfil
     */
    public List<Usuario> findByEmpresaIdAndPerfil(Long empresaId, PerfilUsuario perfil) {
        return usuarios.stream()
                .filter(usuario -> usuario.getEmpresaId().equals(empresaId) && usuario.getPerfil() == perfil)
                .collect(Collectors.toList());
    }
    
    /**
     * Remove um usuário pelo ID
     */
    public boolean deleteById(Long id) {
        return usuarios.removeIf(usuario -> usuario.getId().equals(id));
    }
    
    /**
     * Verifica se existe um usuário com o CPF informado na empresa
     */
    public boolean existsByCpfAndEmpresaId(String cpf, Long empresaId) {
        return usuarios.stream()
                .anyMatch(usuario -> usuario.getCpf().equals(cpf) && usuario.getEmpresaId().equals(empresaId));
    }
    
    /**
     * Verifica se existe um usuário com o CPF informado na empresa, excluindo um usuário específico
     * (útil para validação durante atualização)
     */
    public boolean existsByCpfAndEmpresaIdAndIdNot(String cpf, Long empresaId, Long id) {
        return usuarios.stream()
                .anyMatch(usuario -> usuario.getCpf().equals(cpf) 
                         && usuario.getEmpresaId().equals(empresaId) 
                         && !usuario.getId().equals(id));
    }
    
    /**
     * Verifica se existe um usuário com o email informado
     */
    public boolean existsByEmail(String email) {
        return usuarios.stream()
                .anyMatch(usuario -> usuario.getEmail().equals(email));
    }
    
    /**
     * Verifica se existe um usuário com o email informado, excluindo um usuário específico
     */
    public boolean existsByEmailAndIdNot(String email, Long id) {
        return usuarios.stream()
                .anyMatch(usuario -> usuario.getEmail().equals(email) && !usuario.getId().equals(id));
    }
    
    /**
     * Conta o total de usuários
     */
    public long count() {
        return usuarios.size();
    }
    
    /**
     * Conta usuários ativos
     */
    public long countAtivos() {
        return usuarios.stream()
                .filter(Usuario::isAtivo)
                .count();
    }
    
    /**
     * Conta usuários por empresa
     */
    public long countByEmpresaId(Long empresaId) {
        return usuarios.stream()
                .filter(usuario -> usuario.getEmpresaId().equals(empresaId))
                .count();
    }
}

