package com.exemplo.empresaapi.controller;

import com.exemplo.empresaapi.model.PerfilUsuario;
import com.exemplo.empresaapi.model.Usuario;
import com.exemplo.empresaapi.repository.EmpresaRepository;
import com.exemplo.empresaapi.repository.UsuarioRepository;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*") // Permite acesso de qualquer origem
public class UsuarioController {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private EmpresaRepository empresaRepository;
    
    /**
     * Lista todos os usuários
     * GET /api/usuarios
     */
    @GetMapping
    public ResponseEntity<List<Usuario>> listarTodos() {
        List<Usuario> usuarios = usuarioRepository.findAll();
        return ResponseEntity.ok(usuarios);
    }
    
    /**
     * Lista apenas usuários ativos
     * GET /api/usuarios/ativos
     */
    @GetMapping("/ativos")
    public ResponseEntity<List<Usuario>> listarAtivos() {
        List<Usuario> usuarios = usuarioRepository.findAllAtivos();
        return ResponseEntity.ok(usuarios);
    }
    
    /**
     * Busca um usuário pelo ID
     * GET /api/usuarios/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscarPorId(@PathVariable Long id) {
        Optional<Usuario> usuario = usuarioRepository.findById(id);
        
        if (usuario.isPresent()) {
            return ResponseEntity.ok(usuario.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Lista usuários por empresa
     * GET /api/usuarios/empresa/{empresaId}
     */
    @GetMapping("/empresa/{empresaId}")
    public ResponseEntity<List<Usuario>> listarPorEmpresa(@PathVariable Long empresaId) {
        // Verificar se a empresa existe
        if (!empresaRepository.findById(empresaId).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        List<Usuario> usuarios = usuarioRepository.findByEmpresaId(empresaId);
        return ResponseEntity.ok(usuarios);
    }
    
    /**
     * Lista usuários ativos por empresa
     * GET /api/usuarios/empresa/{empresaId}/ativos
     */
    @GetMapping("/empresa/{empresaId}/ativos")
    public ResponseEntity<List<Usuario>> listarAtivosPorEmpresa(@PathVariable Long empresaId) {
        // Verificar se a empresa existe
        if (!empresaRepository.findById(empresaId).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        List<Usuario> usuarios = usuarioRepository.findByEmpresaIdAndAtivo(empresaId, true);
        return ResponseEntity.ok(usuarios);
    }
    
    /**
     * Lista usuários por perfil
     * GET /api/usuarios/perfil/{perfil}
     */
    @GetMapping("/perfil/{perfil}")
    public ResponseEntity<List<Usuario>> listarPorPerfil(@PathVariable PerfilUsuario perfil) {
        List<Usuario> usuarios = usuarioRepository.findByPerfil(perfil);
        return ResponseEntity.ok(usuarios);
    }
    
    /**
     * Lista usuários ativos por perfil
     * GET /api/usuarios/perfil/{perfil}/ativos
     */
    @GetMapping("/perfil/{perfil}/ativos")
    public ResponseEntity<List<Usuario>> listarAtivosPorPerfil(@PathVariable PerfilUsuario perfil) {
        List<Usuario> usuarios = usuarioRepository.findByPerfilAndAtivo(perfil, true);
        return ResponseEntity.ok(usuarios);
    }
    
    /**
     * Lista usuários por empresa e perfil
     * GET /api/usuarios/empresa/{empresaId}/perfil/{perfil}
     */
    @GetMapping("/empresa/{empresaId}/perfil/{perfil}")
    public ResponseEntity<List<Usuario>> listarPorEmpresaEPerfil(
            @PathVariable Long empresaId, 
            @PathVariable PerfilUsuario perfil) {
        
        // Verificar se a empresa existe
        if (!empresaRepository.findById(empresaId).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        List<Usuario> usuarios = usuarioRepository.findByEmpresaIdAndPerfil(empresaId, perfil);
        return ResponseEntity.ok(usuarios);
    }
    
    /**
     * Cria um novo usuário
     * POST /api/usuarios
     */
    @PostMapping
    public ResponseEntity<Usuario> criar(@Valid @RequestBody Usuario usuario) {
        // Verificar se a empresa existe
        if (!empresaRepository.findById(usuario.getEmpresaId()).isPresent()) {
            return ResponseEntity.badRequest().build(); // 400 Bad Request
        }
        
        // Verificar se já existe usuário com o mesmo CPF na empresa
        if (usuarioRepository.existsByCpfAndEmpresaId(usuario.getCpf(), usuario.getEmpresaId())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build(); // 409 Conflict
        }
        
        // Verificar se já existe usuário com o mesmo email
        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build(); // 409 Conflict
        }
        
        Usuario usuarioSalvo = usuarioRepository.save(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioSalvo); // 201 Created
    }
    
    /**
     * Atualiza um usuário existente
     * PUT /api/usuarios/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> atualizar(@PathVariable Long id, @Valid @RequestBody Usuario usuario) {
        Optional<Usuario> usuarioExistente = usuarioRepository.findById(id);
        
        if (!usuarioExistente.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        // Verificar se a empresa existe
        if (!empresaRepository.findById(usuario.getEmpresaId()).isPresent()) {
            return ResponseEntity.badRequest().build(); // 400 Bad Request
        }
        
        // Verificar se o CPF já existe em outro usuário da mesma empresa
        if (usuarioRepository.existsByCpfAndEmpresaIdAndIdNot(usuario.getCpf(), usuario.getEmpresaId(), id)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build(); // 409 Conflict
        }
        
        // Verificar se o email já existe em outro usuário
        if (usuarioRepository.existsByEmailAndIdNot(usuario.getEmail(), id)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build(); // 409 Conflict
        }
        
        usuario.setId(id);
        usuario.atualizarDataModificacao();
        Usuario usuarioAtualizado = usuarioRepository.save(usuario);
        
        return ResponseEntity.ok(usuarioAtualizado);
    }
    
    /**
     * Remove um usuário
     * DELETE /api/usuarios/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        Optional<Usuario> usuario = usuarioRepository.findById(id);
        
        if (!usuario.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        boolean removido = usuarioRepository.deleteById(id);
        
        if (removido) {
            return ResponseEntity.noContent().build(); // 204 No Content
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * Inativa um usuário (soft delete)
     * PATCH /api/usuarios/{id}/inativar
     */
    @PatchMapping("/{id}/inativar")
    public ResponseEntity<Usuario> inativar(@PathVariable Long id) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(id);
        
        if (!usuarioOpt.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        Usuario usuario = usuarioOpt.get();
        usuario.inativar();
        Usuario usuarioAtualizado = usuarioRepository.save(usuario);
        
        return ResponseEntity.ok(usuarioAtualizado);
    }
    
    /**
     * Ativa um usuário
     * PATCH /api/usuarios/{id}/ativar
     */
    @PatchMapping("/{id}/ativar")
    public ResponseEntity<Usuario> ativar(@PathVariable Long id) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(id);
        
        if (!usuarioOpt.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        Usuario usuario = usuarioOpt.get();
        usuario.ativar();
        Usuario usuarioAtualizado = usuarioRepository.save(usuario);
        
        return ResponseEntity.ok(usuarioAtualizado);
    }
    
    /**
     * Busca usuário por CPF
     * GET /api/usuarios/cpf/{cpf}
     */
    @GetMapping("/cpf/{cpf}")
    public ResponseEntity<Usuario> buscarPorCpf(@PathVariable String cpf) {
        Optional<Usuario> usuario = usuarioRepository.findByCpf(cpf);
        
        if (usuario.isPresent()) {
            return ResponseEntity.ok(usuario.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Busca usuário por email
     * GET /api/usuarios/email/{email}
     */
    @GetMapping("/email/{email}")
    public ResponseEntity<Usuario> buscarPorEmail(@PathVariable String email) {
        Optional<Usuario> usuario = usuarioRepository.findByEmail(email);
        
        if (usuario.isPresent()) {
            return ResponseEntity.ok(usuario.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Retorna estatísticas dos usuários
     * GET /api/usuarios/estatisticas
     */
    @GetMapping("/estatisticas")
    public ResponseEntity<EstatisticasUsuario> obterEstatisticas() {
        long total = usuarioRepository.count();
        long ativos = usuarioRepository.countAtivos();
        long inativos = total - ativos;
        
        EstatisticasUsuario stats = new EstatisticasUsuario(total, ativos, inativos);
        return ResponseEntity.ok(stats);
    }
    
    /**
     * Retorna estatísticas dos usuários por empresa
     * GET /api/usuarios/empresa/{empresaId}/estatisticas
     */
    @GetMapping("/empresa/{empresaId}/estatisticas")
    public ResponseEntity<EstatisticasUsuario> obterEstatisticasPorEmpresa(@PathVariable Long empresaId) {
        // Verificar se a empresa existe
        if (!empresaRepository.findById(empresaId).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        long total = usuarioRepository.countByEmpresaId(empresaId);
        long ativos = usuarioRepository.findByEmpresaIdAndAtivo(empresaId, true).size();
        long inativos = total - ativos;
        
        EstatisticasUsuario stats = new EstatisticasUsuario(total, ativos, inativos);
        return ResponseEntity.ok(stats);
    }
    
    /**
     * Classe interna para retornar estatísticas
     */
    public static class EstatisticasUsuario {
        private long total;
        private long ativos;
        private long inativos;
        
        public EstatisticasUsuario(long total, long ativos, long inativos) {
            this.total = total;
            this.ativos = ativos;
            this.inativos = inativos;
        }
        
        // Getters
        public long getTotal() { return total; }
        public long getAtivos() { return ativos; }
        public long getInativos() { return inativos; }
    }
}

