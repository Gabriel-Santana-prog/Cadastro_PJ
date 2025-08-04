package com.exemplo.empresaapi.controller;

import com.exemplo.empresaapi.model.Empresa;
import com.exemplo.empresaapi.model.TipoEmpresa;
import com.exemplo.empresaapi.repository.EmpresaRepository;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controlador REST para gerenciar empresas
 * 
 * Este controlador expõe endpoints HTTP para realizar operações CRUD
 * (Create, Read, Update, Delete) em empresas.
 * 
 * Endpoints disponíveis:
 * - GET /api/empresas - Lista todas as empresas
 * - GET /api/empresas/{id} - Busca empresa por ID
 * - GET /api/empresas/tipo/{tipo} - Lista empresas por tipo
 * - POST /api/empresas - Cria nova empresa
 * - PUT /api/empresas/{id} - Atualiza empresa existente
 * - DELETE /api/empresas/{id} - Remove empresa
 * - PATCH /api/empresas/{id}/inativar - Inativa empresa
 * - PATCH /api/empresas/{id}/ativar - Ativa empresa
 */
@RestController
@RequestMapping("/api/empresas")
@CrossOrigin(origins = "*") // Permite acesso de qualquer origem
public class EmpresaController {
    
    @Autowired
    private EmpresaRepository empresaRepository;
    
    /**
     * Lista todas as empresas
     * GET /api/empresas
     */
    @GetMapping
    public ResponseEntity<List<Empresa>> listarTodas() {
        List<Empresa> empresas = empresaRepository.findAll();
        return ResponseEntity.ok(empresas);
    }
    
    /**
     * Lista apenas empresas ativas
     * GET /api/empresas/ativas
     */
    @GetMapping("/ativas")
    public ResponseEntity<List<Empresa>> listarAtivas() {
        List<Empresa> empresas = empresaRepository.findAllAtivas();
        return ResponseEntity.ok(empresas);
    }
    
    /**
     * Busca uma empresa pelo ID
     * GET /api/empresas/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Empresa> buscarPorId(@PathVariable Long id) {
        Optional<Empresa> empresa = empresaRepository.findById(id);
        
        if (empresa.isPresent()) {
            return ResponseEntity.ok(empresa.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Lista empresas por tipo
     * GET /api/empresas/tipo/{tipo}
     */
    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<Empresa>> listarPorTipo(@PathVariable TipoEmpresa tipo) {
        List<Empresa> empresas = empresaRepository.findByTipoEmpresa(tipo);
        return ResponseEntity.ok(empresas);
    }
    
    /**
     * Lista empresas ativas por tipo
     * GET /api/empresas/tipo/{tipo}/ativas
     */
    @GetMapping("/tipo/{tipo}/ativas")
    public ResponseEntity<List<Empresa>> listarAtivasPorTipo(@PathVariable TipoEmpresa tipo) {
        List<Empresa> empresas = empresaRepository.findByTipoEmpresaAndAtiva(tipo, true);
        return ResponseEntity.ok(empresas);
    }
    
    /**
     * Cria uma nova empresa
     * POST /api/empresas
     */
    @PostMapping
    public ResponseEntity<Empresa> criar(@Valid @RequestBody Empresa empresa) {
        // Verificar se já existe empresa com o mesmo CNPJ
        if (empresaRepository.existsByCnpj(empresa.getCnpj())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build(); // 409 Conflict
        }
        
        Empresa empresaSalva = empresaRepository.save(empresa);
        return ResponseEntity.status(HttpStatus.CREATED).body(empresaSalva); // 201 Created
    }
    
    /**
     * Atualiza uma empresa existente
     * PUT /api/empresas/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Empresa> atualizar(@PathVariable Long id, @Valid @RequestBody Empresa empresa) {
        Optional<Empresa> empresaExistente = empresaRepository.findById(id);
        
        if (!empresaExistente.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        // Verificar se o CNPJ já existe em outra empresa
        if (empresaRepository.existsByCnpjAndIdNot(empresa.getCnpj(), id)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build(); // 409 Conflict
        }
        
        empresa.setId(id);
        empresa.atualizarDataModificacao();
        Empresa empresaAtualizada = empresaRepository.save(empresa);
        
        return ResponseEntity.ok(empresaAtualizada);
    }
    
    /**
     * Remove uma empresa
     * DELETE /api/empresas/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        Optional<Empresa> empresa = empresaRepository.findById(id);
        
        if (!empresa.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        boolean removida = empresaRepository.deleteById(id);
        
        if (removida) {
            return ResponseEntity.noContent().build(); // 204 No Content
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    /**
     * Inativa uma empresa (soft delete)
     * PATCH /api/empresas/{id}/inativar
     */
    @PatchMapping("/{id}/inativar")
    public ResponseEntity<Empresa> inativar(@PathVariable Long id) {
        Optional<Empresa> empresaOpt = empresaRepository.findById(id);
        
        if (!empresaOpt.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        Empresa empresa = empresaOpt.get();
        empresa.inativar();
        Empresa empresaAtualizada = empresaRepository.save(empresa);
        
        return ResponseEntity.ok(empresaAtualizada);
    }
    
    /**
     * Ativa uma empresa
     * PATCH /api/empresas/{id}/ativar
     */
    @PatchMapping("/{id}/ativar")
    public ResponseEntity<Empresa> ativar(@PathVariable Long id) {
        Optional<Empresa> empresaOpt = empresaRepository.findById(id);
        
        if (!empresaOpt.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        
        Empresa empresa = empresaOpt.get();
        empresa.ativar();
        Empresa empresaAtualizada = empresaRepository.save(empresa);
        
        return ResponseEntity.ok(empresaAtualizada);
    }
    
    /**
     * Busca empresa por CNPJ
     * GET /api/empresas/cnpj/{cnpj}
     */
    @GetMapping("/cnpj/{cnpj}")
    public ResponseEntity<Empresa> buscarPorCnpj(@PathVariable String cnpj) {
        Optional<Empresa> empresa = empresaRepository.findByCnpj(cnpj);
        
        if (empresa.isPresent()) {
            return ResponseEntity.ok(empresa.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Retorna estatísticas das empresas
     * GET /api/empresas/estatisticas
     */
    @GetMapping("/estatisticas")
    public ResponseEntity<EstatisticasEmpresa> obterEstatisticas() {
        long total = empresaRepository.count();
        long ativas = empresaRepository.countAtivas();
        long inativas = total - ativas;
        
        EstatisticasEmpresa stats = new EstatisticasEmpresa(total, ativas, inativas);
        return ResponseEntity.ok(stats);
    }
    
    /**
     * Classe interna para retornar estatísticas
     */
    public static class EstatisticasEmpresa {
        private long total;
        private long ativas;
        private long inativas;
        
        public EstatisticasEmpresa(long total, long ativas, long inativas) {
            this.total = total;
            this.ativas = ativas;
            this.inativas = inativas;
        }
        
        // Getters
        public long getTotal() { return total; }
        public long getAtivas() { return ativas; }
        public long getInativas() { return inativas; }
    }
}

