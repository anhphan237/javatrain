package com.example.trainJava.mapper;

import com.example.trainJava.model.lesson1.Division;
import com.example.trainJava.model.lesson1.DivisionDTO;
import com.example.trainJava.model.lesson1.Employee;
import com.example.trainJava.model.lesson1.EmployeeDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface EmployeeMapper {
    EmployeeMapper INSTANCE = Mappers.getMapper(EmployeeMapper.class);

    @Mapping(target = "employeeId", source = "id")
    @Mapping(target = "employeeName", source = "name")
    @Mapping(target="employeeStartDt", source = "startDt",
            dateFormat = "dd-MM-yyyy HH:mm:ss")
    EmployeeDTO employeeToEmployeeDTO(Employee entity);

    @Mapping(target = "id", source = "employeeId")
    @Mapping(target = "name", source = "employeeName")
    @Mapping(target="startDt", source = "employeeStartDt",
            dateFormat = "dd-MM-yyyy HH:mm:ss")
    Employee employeeDTOtoEmployee(EmployeeDTO dto);

    @Mapping(target = "divisionId", source = "id")
    @Mapping(target = "divisionName", source = "name")
    DivisionDTO divisionToDivisionDTO(Division entity);

    @Mapping(target = "id", source = "divisionId")
    @Mapping(target = "name", source = "divisionName")
    Division divisionDTOtoDivision(DivisionDTO dto);
}
