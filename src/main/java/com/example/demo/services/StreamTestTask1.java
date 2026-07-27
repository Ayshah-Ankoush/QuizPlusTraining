package com.example.demo.services;
import com.example.demo.models.employee;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamTestTask1 {

    public static void main(String[] args){
        List<employee> emp = Arrays.asList(
                new employee(1,"ayshah","ankoush" ,employee.Position.QA ,new Date()),
                new employee(2,"asmaa","ankoush" ,employee.Position.BE ,new Date()),
                new employee(3,"maysaa","ankoush" ,employee.Position.FE ,new Date()),
                new employee(4,"ahmad","ankoush" ,employee.Position.HR ,new Date()),
                new employee(5,"ali","ankoush" ,employee.Position.BE ,new Date())

        );
//***************************************************************************************************************//

        String partA1 = emp.stream()
                        .map(employee -> String.valueOf(employee.getId()))
                        .collect(Collectors.joining(","));


        System.out.println(partA1);
//***************************************************************************************************************//
        Map<Long,employee > partA2 =emp.stream()
                .collect(Collectors.toMap(employee::getId , employee->employee));

        System.out.println(partA2);
//***************************************************************************************************************//
        Map<employee.Position , List<employee>> partA3 = emp.stream()
                .collect(Collectors.groupingBy(employee::getPosition));

        System.out.println(partA3);

    }

}
