//SPDX-License-Identifier:MIT
pragma solidity ^0.8.34;

contract Bank{
    mapping(address => uint) public balances;

    function deposit() public payable{
        require(msg.value>0,"Enter some ether ");
        balances[msg.sender]+=msg.value;  
    }
function withdraw(uint amount) public {
    require(amount > 0, "Enter valid amount");

    require(
        balances[msg.sender] >= amount,
        "Insufficient Balance"
    );

    balances[msg.sender] -= amount;

    (bool success, ) = payable(msg.sender).call{value: amount}("");

    require(success, "Transaction failed");
}
    function checkbalance() public view returns(uint){
        return balances[msg.sender];
    }
}
