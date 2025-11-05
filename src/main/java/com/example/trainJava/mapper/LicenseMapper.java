package com.example.trainJava.mapper;

import com.example.trainJava.model.lesson3.License;
import com.example.trainJava.model.lesson3.LicenseDto;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

@Mapper
public interface LicenseMapper {
    LicenseMapper INSTANCE = Mappers.getMapper(LicenseMapper.class);

    @Mapping(target = "startDate", expression = "java(mapStartDate(licenseDto))")
    @Mapping(target = "endDate", ignore = true)
    @Mapping(target = "active", expression = "java(mapActive(licenseDto))")
    @Mapping(target = "renewalRequired", expression = "java(mapRenewalRequired(licenseDto))")
    License licenseDtoToLicense(LicenseDto licenseDto);

    default OffsetDateTime mapStartDate(LicenseDto licenseDto) {
        return licenseDto.getStartDate() != null ?
                licenseDto.getStartDate().atOffset(ZoneOffset.UTC) : OffsetDateTime.now();
    }

    default OffsetDateTime mapEndDate(LicenseDto licenseDto) {
        return licenseDto.getEndDate() != null ?
                licenseDto.getEndDate().atOffset(ZoneOffset.UTC) : OffsetDateTime.now().plusYears(1);
    }

    default boolean mapActive(LicenseDto licenseDto) {
        return licenseDto.getEndDate().isAfter(LocalDateTime.now());
    }

    default boolean mapRenewalRequired(LicenseDto licenseDto) {
        return licenseDto.getEndDate().isBefore(LocalDateTime.now().plusWeeks(2));
    }

    @AfterMapping
    default void afterMapping(LicenseDto licenseDto, @MappingTarget License license) {
        OffsetDateTime endDate = licenseDto.getEndDate() != null ? licenseDto.getEndDate()
                .atOffset(ZoneOffset.UTC) : OffsetDateTime.now()
                .plusYears(1);
        license.setEndDate(endDate);
    }
}
