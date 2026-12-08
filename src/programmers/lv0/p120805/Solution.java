package programmers.lv0.p120805;

// 몫 구하기 - https://school.programmers.co.kr/learn/courses/30/lessons/120805
class Solution {
    public int solution(int num1, int num2) {
        // FIXME [리뷰] 120802·120804와 같은 지적: 제한사항은 입력 보장이라 검사 불필요
        //   이번엔 0을 진짜 답으로 받을 수 있음 (예: 1 / 2 = 0) → 범위 밖 0과 구분이 안 됨
        //   num2 == 0 나눗셈도 제한사항(0 < num2)이 이미 막아 줌 → return num1 / num2; 한 줄이면 충분
        // TODO [리뷰] result는 계산 결과처럼 읽힘 → boolean이면 isValid 같은 이름이 나음
        boolean result = valid(num1) && valid(num2);
        return result ? num1/num2 : 0;
    }

    private boolean valid(int number) {
        return number > 0 && number <= 100;
    }

    // 로컬 테스트용 (제출 시 제외)
    // 실행: java src/programmers/lv0/p120805/Solution.java
    public static void main(String[] args) {
        int[][] cases = { // {num1, num2, 기대값}
            {10, 5, 2},
            {7, 2, 3},
        };
        Solution s = new Solution();
        for (int[] c : cases) {
            int got = s.solution(c[0], c[1]);
            System.out.printf("%s solution(%d, %d) = %d (expected %d)%n",
                got == c[2] ? "PASS" : "FAIL", c[0], c[1], got, c[2]);
        }
    }
}
