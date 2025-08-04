package com.exemplo.empresaapi.repository;

import com.exemplo.empresaapi.model.Empresa;
import com.exemplo.empresaapi.model.TipoEmpresa;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;


@Repository
public class EmpresaRepository {
    
    // Lista que simula a tabela de empresas no banco
    private final List<Empresa> empresas = new ArrayList<>();
    
    // Gerador automático de IDs
    private final AtomicLong idGenerator = new AtomicLong(1);
    
    /**
     * Salva uma nova empresa ou atualiza uma existente
     */
    public Empresa save(Empresa empresa) {
        if (empresa.getId() == null) {
            // Nova empresa - gerar ID
            empresa.setId(idGenerator.getAndIncrement());
            empresas.add(empresa);
        } else {
            // Atualizar empresa existente
            Optional<Empresa> empresaExistente = findById(empresa.getId());
            if (empresaExistente.isPresent()) {
                int index = empresas.indexOf(empresaExistente.get());
                empresas.set(index, empresa);
            }
        }
        return empresa;
    }
    
    /**
     * Busca uma empresa pelo ID
     */
    public Optional<Empresa> findById(Long id) {
        return empresas.stream()
                .filter(empresa -> empresa.getId().equals(id))
                .findFirst();
    }
    
    /**
     * Busca uma empresa pelo CNPJ
     */
    public Optional<Empresa> findByCnpj(String cnpj) {
        return empresas.stream()
                .filter(empresa -> empresa.getCnpj().equals(cnpj))
                .findFirst();
    }
    
    /**
     * Lista todas as empresas
     */
    public List<Empresa> findAll() {
        return new ArrayList<>(empresas);
    }
    
    /**
     * Lista apenas empresas ativas
     */
    public List<Empresa> findAllAtivas() {
        return empresas.stream()
                .filter(Empresa::isAtiva)
                .collect(Collectors.toList());
    }
    
    /**
     * Lista empresas por tipo
     */
    public List<Empresa> findByTipoEmpresa(TipoEmpresa tipo) {
        return empresas.stream()
                .filter(empresa -> empresa.getTipoEmpresa() == tipo)
                .collect(Collectors.toList());
    }
    
    /**
     * Lista empresas ativas por tipo
     */
    public List<Empresa> findByTipoEmpresaAndAtiva(TipoEmpresa tipo, boolean ativa) {
        return empresas.stream()
                .filter(empresa -> empresa.getTipoEmpresa() == tipo && empresa.isAtiva() == ativa)
                .collect(Collectors.toList());
    }
    
    /**
     * Remove uma empresa pelo ID
     */
    public boolean deleteById(Long id) {
        return empresas.removeIf(empresa -> empresa.getId().equals(id));
    }
    
    /**
     * Verifica se existe uma empresa com o CNPJ informado
     */
    public boolean existsByCnpj(String cnpj) {
        return empresas.stream()
                .anyMatch(empresa -> empresa.getCnpj().equals(cnpj));
    }
    
    /**
     * Verifica se existe uma empresa com o CNPJ informado, excluindo uma empresa específica
     * (útil para validação durante atualização)
     */
    public boolean existsByCnpjAndIdNot(String cnpj, Long id) {
        return empresas.stream()
                .anyMatch(empresa -> empresa.getCnpj().equals(cnpj) && !empresa.getId().equals(id));
    }
    
    /**
     * Conta o total de empresas
     */
    public long count() {
        return empresas.size();
    }
    
    /**
     * Conta empresas ativas
     */
    public long countAtivas() {
        return empresas.stream()
                .filter(Empresa::isAtiva)
                .count();
    }
}

