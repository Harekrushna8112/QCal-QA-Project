package com.crio.qcalc;

public class StandardCalculator {

    private int result;

    public static void getVersion(){
        System.out.println("Standard Calculator 1.0");
    }

    public void clearResult() {

        result = 0;
    
    }

    public void printResult(){

        System.out.println("Standard Calculator Result:"+ getResult());
    
    }
    
        
    public int getResult() {
        return result;
    
    }
    
    
    private void setResult(int value){
        this.result  = value;
    
    }
    
    
    
        public int add(int num1, int num2){
               int sum = num1+num2;
               setResult(sum);
               return sum;
        }
    
    
        public int subtract(int num1, int num2){
            int sub = num1-num2;
            setResult(sub);
            return sub;
        }




}
