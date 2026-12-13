# algorithm

프로그래머스 풀이 기록 (Java)

## 구조

```
src/programmers/
└── lv0/
    └── p120803/          # p + 문제 번호 (URL 마지막 숫자)
        ├── Solution.java # 제출 코드 + 로컬 테스트용 main
        └── README.md     # 문제 링크, 접근법, 막힌 점
```

## 실행

JDK 11+ 단일 파일 실행 (컴파일 불필요, 레포 루트에서):

```
java src/programmers/lv0/p120803/Solution.java
```

## 새 문제 추가

1. `src/programmers/lv{레벨}/p{문제번호}/` 폴더 생성
2. `Solution.java` 첫 줄에 `package programmers.lv0.p{문제번호};`
3. 제출할 땐 `package` 줄과 `main`은 빼고 `class Solution`만 복붙
4. 커밋 메시지: `[Lv.0] 두 수의 차 (120803)`

## 풀이 목록

| 레벨 | 번호 | 문제 | 날짜 |
| --- | --- | --- | --- |
| Lv.0 | 120803 | [두 수의 차](src/programmers/lv0/p120803) | 2026-11-29 |
| Lv.0 | 120802 | [두 수의 합](src/programmers/lv0/p120802) | 2026-12-01 |
| Lv.0 | 120804 | [두 수의 곱 구하기](src/programmers/lv0/p120804) | 2026-12-04 |
| Lv.0 | 120805 | [몫 구하기](src/programmers/lv0/p120805) | 2026-12-08 |
| Lv.0 | 120806 | [두 수의 나눗셈](src/programmers/lv0/p120806) | 2026-12-10 |
