package com.Coforge.Day6prj;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
@ToString
@EqualsAndHashCode(of = "empId") // ensures HashSet uniqueness by empId
public class Employee {
    private long empId;
    private String empName;
    private double salary;
}