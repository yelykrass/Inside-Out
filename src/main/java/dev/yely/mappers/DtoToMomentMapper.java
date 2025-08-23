package dev.yely.mappers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import dev.yely.dtos.MomentRequestDTO;
import dev.yely.models.Moment;

public class DtoToMomentMapper {

    public static Moment toEntity(MomentRequestDTO dto) {
        String patternCodeDate = "dd/MM/yyyy";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(patternCodeDate);
        LocalDate datedto = LocalDate.parse(dto.date(), formatter);

        Moment moment = new Moment(dto.title(), datedto, dto.description(), dto.emotion());

        return moment;
    }

}
