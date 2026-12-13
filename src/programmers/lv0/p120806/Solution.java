package programmers.lv0.p120806;

// 두 수의 나눗셈 - https://school.programmers.co.kr/learn/courses/30/lessons/120806
class Solution {
    public int solution(int num1, int num2) {
        int answer = num1 * 1000 / num2;
        return answer;
    }

    // 로컬 테스트용 (제출 시 제외)
    // 실행: java src/programmers/lv0/p120806/Solution.java
    public static void main(String[] args) {
        int[][] cases = { // {num1, num2, 기대값}
            {3, 2, 1500},
            {7, 3, 2333},
            {1, 16, 62},
        };
        Solution s = new Solution();
        for (int[] c : cases) {
            int got = s.solution(c[0], c[1]);
            System.out.printf("%s solution(%d, %d) = %d (expected %d)%n",
                got == c[2] ? "PASS" : "FAIL", c[0], c[1], got, c[2]);
        }
    }
}
