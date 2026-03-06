package com.example.beans;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;

@ManagedBean
@RequestScoped
public class CalculatorBean {

    private int operand1;
    private int operand2;
    private int result;
    private String operator;

    public int getOperand1() { return operand1; }
    public void setOperand1(int operand1) { this.operand1 = operand1; }

    public int getOperand2() { return operand2; }
    public void setOperand2(int operand2) { this.operand2 = operand2; }

    public int getResult() { return result; }

    public String getOperator() { return operator; }
    public void setOperator(String operator) { this.operator = operator; }

    public void calculate(){

        switch(operator){

            case "+":
                result = operand1 + operand2;
                break;

            case "-":
                result = operand1 - operand2;
                break;

            case "*":
                result = operand1 * operand2;
                break;

            case "/":
                if(operand2 != 0)
                    result = operand1 / operand2;
                else
                    result = 0;
                break;
        }
    }
}