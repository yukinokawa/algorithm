# Algorithm

SWEA 문제를 Java로 풀고, 직접 작성한 코드와 개선한 코드를 나누어 올린 저장소입니다. 자세한 개선 과정은 [Velog](https://velog.io/@rmflsvheh/series/SWEA)에 정리했습니다.

## 풀이 목록

| 번호 | 문제 | 난이도 | 핵심 개념 | 작성 코드 | 개선 코드 | 글 |
|:---:|:---|:---:|:---|:---:|:---:|:---:|
| 1486 | 장훈이의 높은 선반 | D4 | 부분집합, 재귀, 가지치기 | [Java](./swea/1486/Solution.java) | [Java](./swea/1486/improved/Solution.java) | [Velog](https://velog.io/@rmflsvheh/SWEA-1486-%EC%9E%A5%ED%9B%88%EC%9D%B4%EC%9D%98-%EB%86%92%EC%9D%80-%EC%84%A0%EB%B0%98-Java-%EB%B6%80%EB%B6%84%EC%A7%91%ED%95%A9%EA%B3%BC-%EA%B0%80%EC%A7%80%EC%B9%98%EA%B8%B0) |
| 1936 | 1대1 가위바위보 | D1 | 조건문 단순화 | [Java](./swea/1936/Solution.java) | [Java](./swea/1936/improved/Solution.java) | [Velog](https://velog.io/@rmflsvheh/SWEA-1936-1%EB%8C%801-%EA%B0%80%EC%9C%84%EB%B0%94%EC%9C%84%EB%B3%B4-Java) |
| 1959 | 두 개의 숫자열 | D2 | 배열 탐색, 참조 교환 | [Java](./swea/1959/Solution.java) | [Java](./swea/1959/improved/Solution.java) | [Velog](https://velog.io/@rmflsvheh/SWEA-1959-%EB%91%90-%EA%B0%9C%EC%9D%98-%EC%88%AB%EC%9E%90%EC%97%B4-Java) |
| 1961 | 숫자 배열 회전 | D2 | 2차원 배열, 인덱스 변환 | [Java](./swea/1961/Solution.java) | [Java](./swea/1961/improved/Solution.java) | [Velog](https://velog.io/@rmflsvheh/SWEA-1961-%EC%88%AB%EC%9E%90-%EB%B0%B0%EC%97%B4-%ED%9A%8C%EC%A0%84-Java) |
| 2058 | 자릿수 더하기 | D1 | 반복문의 종료 조건 | [Java](./swea/2058/Solution.java) | [Java](./swea/2058/improved/Solution.java) | [Velog](https://velog.io/@rmflsvheh/SWEA-2058-%EC%9E%90%EB%A6%BF%EC%88%98-%EB%8D%94%ED%95%98%EA%B8%B0-Java) |
| 2063 | 중간값 찾기 | D1 | 정렬 | [Java](./swea/2063/Solution.java) | [Java](./swea/2063/improved/Solution.java) | [Velog](https://velog.io/@rmflsvheh/SWEA-2063-%EC%A4%91%EA%B0%84%EA%B0%92-%EC%B0%BE%EA%B8%B0-Java) |
| 12712 | 파리퇴치3 | D2 | 완전 탐색, 방향 배열 | [Java](./swea/12712/Solution.java) | [Java](./swea/12712/improved/Solution.java) | [Velog](https://velog.io/@rmflsvheh/SWEA-12712-%ED%8C%8C%EB%A6%AC%ED%87%B4%EC%B9%983-Java) |

개선 코드는 AI를 활용하여 코드를 검토하고 작성했습니다. 


## 실행 방법

JDK 21을 기준으로 확인했습니다. 문제마다 파일이 독립적이어서 하나씩 바로 실행할 수 있습니다.

```bash
git clone https://github.com/yukinokawa/algorithm.git
cd algorithm

# 1961번에 3×3 배열 하나를 입력
printf '1\n3\n1 2 3\n4 5 6\n7 8 9\n' | java swea/1961/Solution.java
```

```text
#1
741 987 369
852 654 258
963 321 147
```

## 폴더 구조

```text
algorithm/
└── swea/
    └── 문제 번호/
        ├── Solution.java        # 직접 작성한 코드
        └── improved/
            └── Solution.java    # 개선한 코드
```
