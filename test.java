//string compression , implement a method that compressses a string using count of re[eated] characters. example "aaabbcccc" > "a3b3c4", if compressed string is not smaller, return priginal
//spiral  matrix  traversal given a 2d matrix print all elements in spiral order(clockwise ffeom out to in)
//water trapping problem, given an array representing height of bars calculate how much water can be trapped
//next  greater element , for each element in ana array find the next greatest 
//    longest substring without repeating characcters
// stock buy sell problem, given array find the max profit u can achieve buying once and se;;ing once
//first non repeating character, find first char in a string that doesnt repeat
// kadane's algo
// 


    
class test1 {
    public int maxi(int[] nums) {
        int currentSum=Integer.MIN_VALUE;
        int prevSum=0;
 
        for(int i=0;i<nums.length;i++){
            prevSum+=nums[i];
            if(prevSum>currentSum){
                currentSum=prevSum;
            }
            if(prevSum<0)prevSum=0;
        }
        return currentSum;
    } 
    public class test extends test1 {
 public static void main(String[] args) {
    test1 ob = new test1();
    int arr = {1,344,4,4,3,};
   int a= ob.maxi(arr);
    System.out.println();
 }
