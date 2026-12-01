package programmers.lv0.p120802;

// 두 수의 합 - https://school.programmers.co.kr/learn/courses/30/lessons/120802
class Solution {
    public int solution(int num1, int num2) {
        // FIXME [리뷰] 제한사항은 입력 범위의 '보장'이라 검사할 필요 없음
        //   범위 밖일 때 0을 돌려주면 진짜 답 0(예: -3 + 3)과 구분이 안 됨
        //   실무에서 검사가 필요하면 0 대신 예외(IllegalArgumentException)를 던짐
        return valid(num1, num2) ? num1 + num2 : 0;
    }

    // TODO [리뷰] if (조건) return true; else return false; → return 조건; 한 줄로
    //   두 수의 차(120803)의 '? true : false'도 같은 패턴
    private boolean valid(int n1, int n2) {
        if (n1 >= -50000 && n1 <= 50000 && n2 >= -50000 && n2 <= 50000) return true;
        else return false;
    }

    // 로컬 테스트용 (제출 시 제외)
    // 실행: java src/programmers/lv0/p120802/Solution.java
    public static void main(String[] args) {
        int[][] cases = { // {num1, num2, 기대값}
            {2, 3, 5},
            {100, 2, 102},
        };
        Solution s = new Solution();
        for (int[] c : cases) {
            int got = s.solution(c[0], c[1]);
            System.out.printf("%s solution(%d, %d) = %d (expected %d)%n",
                got == c[2] ? "PASS" : "FAIL", c[0], c[1], got, c[2]);
        }
    }
}
