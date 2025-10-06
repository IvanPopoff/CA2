package com.cct.project1.csv;

import com.opencsv.bean.CsvBindByName;

public class EmployeeCsvRecord {
    @CsvBindByName(column = "EMPLOYEE_ID")
    private Long employeeId;
    @CsvBindByName(column = "FIRST_NAME")
    private String firstName;
    @CsvBindByName(column = "LAST_NAME")
    private String lastName;
    @CsvBindByName(column = "EMAIL")
    private String email;
    @CsvBindByName(column = "PHONE_NUMBER")
    private String phoneNumber;
    @CsvBindByName(column = "HIRE_DATE")
    private String hireDate;
    @CsvBindByName(column = "JOB_ID")
    private String jobId;
    @CsvBindByName(column = "SALARY")
    private String salary;
    @CsvBindByName(column = "COMMISSION_PCT")
    private String commissionPct;
    @CsvBindByName(column = "MANAGER_ID")
    private String managerId;
    @CsvBindByName(column = "DEPARTMENT_ID")
    private String departmentId;

    
    public EmployeeCsvRecord() {}

   
    public Long getEmployeeId() { return employeeId; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getHireDate() { return hireDate; }
    public void setHireDate(String hireDate) { this.hireDate = hireDate; }

    public String getJobId() { return jobId; }
    public void setJobId(String jobId) { this.jobId = jobId; }

    public String getSalary() { return salary; }
    public void setSalary(String salary) { this.salary = salary; }

    public String getCommissionPct() { return commissionPct; }
    public void setCommissionPct(String commissionPct) { this.commissionPct = commissionPct; }

    public String getManagerId() { return managerId; }
    public void setManagerId(String managerId) { this.managerId = managerId; }

    public String getDepartmentId() { return departmentId; }
    public void setDepartmentId(String departmentId) { this.departmentId = departmentId; }
}

