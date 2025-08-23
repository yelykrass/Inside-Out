package dev.yely.controllers;

import dev.yely.dtos.MomentRequestDTO;
import dev.yely.mappers.DtoToMomentMapper;
import dev.yely.models.Moment;
import dev.yely.repositories.MomentRepository;
import dev.yely.singletons.MomentRepositorySingleton;

public class MomentController {

    private MomentRepository repository;

    public MomentController() {
        this.repository = MomentRepositorySingleton.getInstance();
    }

    public void StoreMoment(MomentRequestDTO momentDTO) {
        Moment momentToSave = DtoToMomentMapper.toEntity(momentDTO);
        repository.StoreMoment(momentToSave);
    }
}
