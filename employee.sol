// SPDX-License-Identifier: MIT
pragma solidity ^0.8.20;

contract EmployeeData {

    // Structure to store employee details
    struct Employee {
        uint id;
        string name;
        uint salary;
        string joiningDate;
    }

    // Store employee information
    Employee public employee;

    // Function to set employee details
    function setEmployee(
        uint _id,
        string memory _name,
        uint _salary,
        string memory _joiningDate
    ) public {
        employee = Employee(
            _id,
            _name,
            _salary,
            _joiningDate
        );
    }

    // Function to display employee details
    function getEmployee()
        public view
        returns (uint, string memory, uint, string memory)
    {
        return (
            employee.id,
            employee.name,
            employee.salary,
            employee.joiningDate
        );
    }
}