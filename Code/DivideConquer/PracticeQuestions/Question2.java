package PracticeQuestions;

public class Question2 {
    //approach1 -brute force TC =O(n^2)
    public static int majorityElementApp1(int []num){
        int majorityCount = num.length/2;
        for (int i = 0; i < num.length; i++) {
            int count =0;
            for (int j = 0; j < num.length; j++) {
                if (num[i]==num[j]){
                    count++;
                }
            }
            if (count>majorityCount){
                return num[i];
            }
        }
        return -1;

    }
//approach 2 TC-O(n)
public static int majorityElementApp2(int []num){
    int majorityElement = num[0];
    int leads =1;
    for (int i = 0; i < num.length; i++) {
        if (num[i] ==majorityElement){
            leads++;
        }
        //if different majority element
        else if (leads>0) {
            leads--;
        }//if lead =0 or less than  it will assign new element and make leads =1;
        else {
            majorityElement =num[i];
            leads =1;
        }
    }
    return majorityElement;

}
    public static void main(String[] args) {
        int nums[] = {2,2,1,1,1,2,2};
        System.out.println(majorityElementApp2(nums));
    }
}
