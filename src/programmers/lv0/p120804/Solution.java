package programmers.lv0.p120804;

// 두 수의 곱 구하기 - https://school.programmers.co.kr/learn/courses/30/lessons/120804
class Solution {
    // TODO [리뷰] 클래스 안에서만 쓰는 메서드는 private
    public boolean between(int start,int end, int value) {
        return start <= value && value <= end;
    }

    public int solution(int num1, int num2) {
        // FIXME [리뷰] 두 수의 합(120802)과 같은 지적: 제한사항은 입력 보장이라 검사 불필요
        //   범위 밖일 때 0을 돌려주면 진짜 답 0(예: 0 * 5)과 구분이 안 됨
        if(!(between(0,100, num1) && between(0,100, num2))) return 0;

        return num1 * num2;
    }

    // 로컬 테스트용 (제출 시 제외)
    // 실행: java src/programmers/lv0/p120804/Solution.java
    public static void main(String[] args) {
        int[][] cases = { // {num1, num2, 기대값}
            {3, 4, 12},
            {27, 19, 513},
        };
        Solution s = new Solution();
        for (int[] c : cases) {
            int got = s.solution(c[0], c[1]);
            System.out.printf("%s solution(%d, %d) = %d (expected %d)%n",
                got == c[2] ? "PASS" : "FAIL", c[0], c[1], got, c[2]);
        }
    }
}
