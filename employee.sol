
// SPDX-License-Identifier: MIT
pragma solidity ^0.8.20;

contract EmployeeData {

    struct Employee {
        uint id;
        string name;
        uint salary;
        string joiningDate;
    }

    // Store multiple employees using ID as key
    mapping(uint => Employee) public employees;

    // Add employee
    function setEmployee(
        uint _id,
        string memory _name,
        uint _salary,
        string memory _joiningDate
    ) public {

        employees[_id] = Employee(
            _id,
            _name,
            _salary,
            _joiningDate
        );
    }

    // Retrieve employee using ID
    function getEmployee(uint _id)
        public view
        returns (uint, string memory, uint, string memory)
    {
        Employee memory emp = employees[_id];

        return (
            emp.id,
            emp.name,
            emp.salary,
            emp.joiningDate
        );
    }
}
