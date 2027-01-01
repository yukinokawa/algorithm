# Algorithm

SWEA 문제를 Java로 풀고, 직접 작성한 코드와 개선한 코드를 나누어 올린 저장소입니다. 자세한 개선 과정은 [Velog](https://velog.io/@rmflsvheh/series/SWEA)에 정리했습니다.

## 풀이 목록

| 번호 | 문제 | 난이도 | 핵심 개념 | 작성 코드 | 개선 코드 | 글 |
|:---:|:---|:---:|:---|:---:|:---:|:---:|
| 1936 | 1대1 가위바위보 | D1 | 조건문 단순화 | [Java](./swea/1936/Solution.java) | [Java](./swea/1936/improved/Solution.java) | [Velog](https://velog.io/@rmflsvheh/SWEA-1936-1%EB%8C%801-%EA%B0%80%EC%9C%84%EB%B0%94%EC%9C%84%EB%B3%B4-Java) |
| 1959 | 두 개의 숫자열 | D2 | 배열 탐색, 참조 교환 | [Java](./swea/1959/Solution.java) | [Java](./swea/1959/improved/Solution.java) | [Velog](https://velog.io/@rmflsvheh/SWEA-1959-%EB%91%90-%EA%B0%9C%EC%9D%98-%EC%88%AB%EC%9E%90%EC%97%B4-Java) |
| 1961 | 숫자 배열 회전 | D2 | 2차원 배열, 인덱스 변환 | [Java](./swea/1961/Solution.java) | [Java](./swea/1961/improved/Solution.java) | [Velog](https://velog.io/@rmflsvheh/SWEA-1961-%EC%88%AB%EC%9E%90-%EB%B0%B0%EC%97%B4-%ED%9A%8C%EC%A0%84-Java) |
| 2058 | 자릿수 더하기 | D1 | 반복문의 종료 조건 | [Java](./swea/2058/Solution.java) | [Java](./swea/2058/improved/Solution.java) | [Velog](https://velog.io/@rmflsvheh/SWEA-2058-%EC%9E%90%EB%A6%BF%EC%88%98-%EB%8D%94%ED%95%98%EA%B8%B0-Java) |
| 2063 | 중간값 찾기 | D1 | 정렬 | [Java](./swea/2063/Solution.java) | [Java](./swea/2063/improved/Solution.java) | [Velog](https://velog.io/@rmflsvheh/SWEA-2063-%EC%A4%91%EA%B0%84%EA%B0%92-%EC%B0%BE%EA%B8%B0-Java) |
| 12712 | 파리퇴치3 | D2 | 완전 탐색, 방향 배열 | [Java](./swea/12712/Solution.java) | [Java](./swea/12712/improved/Solution.java) | [Velog](https://velog.io/@rmflsvheh/SWEA-12712-%ED%8C%8C%EB%A6%AC%ED%87%B4%EC%B9%983-Java) |

개선 코드는 AI의 코드 리뷰를 참고해 작성했습니다. 2058번의 작성 코드는 105처럼 중간에 0이 있는 수에서 틀리며, 개선 코드에서 종료 조건을 고쳤습니다.

## 대표 풀이

### 12712. 파리퇴치3

N×N 배열에서 한 칸을 중심으로 `+` 또는 `x` 모양의 칸을 더했을 때 나올 수 있는 최댓값을 구합니다. 각 방향의 길이는 중심을 포함해 M칸입니다. N이 15 이하여서 모든 칸을 중심으로 두는 완전 탐색으로 풀었습니다.

- **작성 코드:** 8방향을 조건문 8개로 나누어 더했습니다. 답은 맞지만 부호를 하나 잘못 써도 찾기 어려운 구조였습니다.
- **개선 코드:** 방향별 좌표 변화를 배열에 저장하고 경계 검사를 한 곳으로 모았습니다.

```java
// 0~3: + 방향, 4~7: x 방향
static final int[] DX = {1, -1, 0, 0, 1, 1, -1, -1};
static final int[] DY = {0, 0, 1, -1, 1, -1, 1, -1};
```

시간 복잡도는 두 코드 모두 O(N²M)입니다.

### 1961. 숫자 배열 회전

N×N 배열을 시계 방향으로 90도, 180도, 270도 회전한 결과를 나란히 출력합니다. 90도 회전만 메서드로 만들고, 반복 호출해 나머지 두 각도를 구했습니다.

```java
b[y][n - 1 - x] = a[x][y]; // a: 원본, b: 90도 회전한 결과
```

- **작성 코드:** 한 행을 출력하는 반복문이 세 번 나옵니다.
- **개선 코드:** 반복되는 부분을 `appendRow` 메서드로 분리하고, `StringBuilder`에 모아 한 번에 출력했습니다.

### 1959. 두 개의 숫자열

짧은 숫자열을 긴 숫자열 안에서 한 칸씩 옮기며, 마주 보는 수를 곱해 더한 값의 최댓값을 구합니다. 모든 합이 음수일 수 있어 최댓값을 `Integer.MIN_VALUE`에서 시작했습니다.

- **작성 코드:** 어느 쪽이 짧은지에 따라 같은 계산을 두 번 썼습니다.
- **개선 코드:** `a`가 항상 짧은 쪽이 되도록 먼저 교환해 반복문을 하나로 줄였습니다. 배열의 참조만 바꾸므로 교환 비용은 O(1)입니다.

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
