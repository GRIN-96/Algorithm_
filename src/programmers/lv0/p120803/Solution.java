package programmers.lv0.p120803;

// 두 수의 차 - https://school.programmers.co.kr/learn/courses/30/lessons/120803
class Solution {
    public int solution(int num1, int num2) {
        return valid(num1, num2) ? num1 - num2 : 0;
    }

    // 제한 사항
    private boolean valid(int a, int b) {
        return (a >= -50000 && a <= 50000 && b >= -50000 && b <= 50000) ? true : false;
    }

    // 로컬 테스트용 (제출 시 제외)
    // 실행: java src/programmers/lv0/p120803/Solution.java
    public static void main(String[] args) {
        int[][] cases = { // {num1, num2, 기대값}
            {2, 3, -1},
            {100, 2, 98},
        };
        Solution s = new Solution();
        for (int[] c : cases) {
            int got = s.solution(c[0], c[1]);
            System.out.printf("%s solution(%d, %d) = %d (expected %d)%n",
                got == c[2] ? "PASS" : "FAIL", c[0], c[1], got, c[2]);
        }
    }
}
