package by.javaguru.profiler.usecasses.dto;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Builder;


@Builder(setterPrefix = "with")
public record ContactsResponseDto(
        Long phoneCodeId,
        Integer phoneCode,
        String phoneNumber,
        String email,
        String skype,
        String linkedin,
        String portfolio
) {

}
