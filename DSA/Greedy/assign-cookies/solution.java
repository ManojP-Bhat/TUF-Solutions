class Solution {
    public int findMaximumCookieStudents(int[] Student, int[] Cookie) {
        int n=Student.length;
        int m=Cookie.length;
        int left=0,right=0;
        Arrays.sort(Student);
        Arrays.sort(Cookie);
        while(left<n&&right<m){
            if(Cookie[right]>=Student[left]){
                left++;
            }
            right++;
        }
        return left;
    }
}