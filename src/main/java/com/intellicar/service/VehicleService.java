package com.intellicar.service;

import com.intellicar.dto.VehicleDTO;
import com.intellicar.model.Vehicle;
import com.intellicar.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository repository;

    public VehicleService(VehicleRepository repository) {
        this.repository = repository;
    }

    public List<Vehicle> listarTodos() {
        return repository.findAll();
    }

    public Vehicle buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Veículo não encontrado"));
    }

    public Vehicle criar(VehicleDTO dto) {
        Vehicle veiculo = new Vehicle();
        copiarDtoParaEntidade(dto, veiculo);
        return repository.save(veiculo);
    }

    public Vehicle atualizar(Long id, VehicleDTO dto) {
        Vehicle veiculo = buscarPorId(id);
        atualizarCampos(dto, veiculo);
        return repository.save(veiculo);
    }

    public void deletar(Long id) {
        Vehicle veiculo = buscarPorId(id);
        repository.delete(veiculo);
    }

    private void copiarDtoParaEntidade(VehicleDTO dto, Vehicle veiculo) {
        veiculo.setMarca(dto.getMarca());
        veiculo.setModelo(dto.getModelo());
        veiculo.setVersao(dto.getVersao());
        veiculo.setAnoModelo(dto.getAnoModelo());
        veiculo.setPreco(dto.getPreco());

        veiculo.setMotor(dto.getMotor());
        veiculo.setPotencia(dto.getPotencia());
        veiculo.setTorque(dto.getTorque());
        veiculo.setTransmissao(dto.getTransmissao());
        veiculo.setTracao(dto.getTracao());
        veiculo.setCombustivel(dto.getCombustivel());
        veiculo.setAceleracao(dto.getAceleracao());
        veiculo.setRodasPneus(dto.getRodasPneus());
        veiculo.setFarois(dto.getFarois());

        veiculo.setFonteUrl(dto.getFonteUrl());
        veiculo.setStatus(dto.getStatus());
        veiculo.setObservacao(dto.getObservacao());
    }

    private void atualizarCampos(VehicleDTO dto, Vehicle veiculo) {

        if (dto.getMarca() != null) {
            veiculo.setMarca(dto.getMarca());
        }

        if (dto.getModelo() != null) {
            veiculo.setModelo(dto.getModelo());
        }

        if (dto.getVersao() != null) {
            veiculo.setVersao(dto.getVersao());
        }

        if (dto.getAnoModelo() != null) {
            veiculo.setAnoModelo(dto.getAnoModelo());
        }

        if (dto.getPreco() != null) {
            veiculo.setPreco(dto.getPreco());
        }

        if (dto.getMotor() != null) {
            veiculo.setMotor(dto.getMotor());
        }

        if (dto.getPotencia() != null) {
            veiculo.setPotencia(dto.getPotencia());
        }

        if (dto.getTorque() != null) {
            veiculo.setTorque(dto.getTorque());
        }

        if (dto.getTransmissao() != null) {
            veiculo.setTransmissao(dto.getTransmissao());
        }

        if (dto.getTracao() != null) {
            veiculo.setTracao(dto.getTracao());
        }

        if (dto.getCombustivel() != null) {
            veiculo.setCombustivel(dto.getCombustivel());
        }

        if (dto.getAceleracao() != null) {
            veiculo.setAceleracao(dto.getAceleracao());
        }

        if (dto.getRodasPneus() != null) {
            veiculo.setRodasPneus(dto.getRodasPneus());
        }

        if (dto.getFarois() != null) {
            veiculo.setFarois(dto.getFarois());
        }

        if (dto.getFonteUrl() != null) {
            veiculo.setFonteUrl(dto.getFonteUrl());
        }

        if (dto.getStatus() != null) {
            veiculo.setStatus(dto.getStatus());
        }

        if (dto.getObservacao() != null) {
            veiculo.setObservacao(dto.getObservacao());
        }
    }
}