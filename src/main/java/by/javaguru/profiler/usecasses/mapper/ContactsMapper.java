package by.javaguru.profiler.usecasses.mapper;

import by.javaguru.profiler.persistence.model.Contacts;
import by.javaguru.profiler.persistence.model.PhoneCode;
import by.javaguru.profiler.usecasses.dto.ContactsRequestDto;
import by.javaguru.profiler.usecasses.dto.ContactsResponseDto;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;


@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        builder = @Builder(disableBuilder = true))
public interface ContactsMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "phoneCode.id", source = "phoneCodeId")
    Contacts fromDtoToEntity(ContactsRequestDto dto);

    @Mapping(target = "phoneCodeId", source = "phoneCode.id")
    @Mapping(target = "phoneCode", source = "phoneCode.code")
    ContactsResponseDto fromEntityToDto(Contacts recommendations);

    default void updateEntityFromDto(ContactsRequestDto requestDto, Contacts entity, PhoneCode phoneCode) {
        entity.setPhoneCode(phoneCode);
        entity.setPhoneNumber(requestDto.phoneNumber());
        entity.setEmail(requestDto.email());
        entity.setSkype(requestDto.skype());
        entity.setLinkedin(requestDto.linkedin());
        entity.setPortfolio(requestDto.portfolio());
    }

}
