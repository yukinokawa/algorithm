# Algorithm

알고리즘 문제를 Java로 풀고 정리하는 저장소입니다. 풀이 과정은 Velog에 작성했습니다.

## SWEA

직접 작성한 코드와 개선한 코드를 나누어 올렸습니다. 핵심은 개선 코드를 기준으로 적었습니다.

| 번호 | 문제 | 난이도 | 핵심 | 작성 코드 | 개선 코드 | 글 |
|:---:|:---|:---:|:---|:---:|:---:|:---:|
| 1936 | 1대1 가위바위보 | D1 | A가 이기는 세 가지 경우를 조건문 하나로 확인 | [Java](./swea/1936/Solution.java) | [Java](./swea/1936/improved/Solution.java) | [Velog](https://velog.io/@rmflsvheh/SWEA-1936-1%EB%8C%801-%EA%B0%80%EC%9C%84%EB%B0%94%EC%9C%84%EB%B3%B4-Java) |
| 1959 | 두 개의 숫자열 | D2 | 짧은 숫자열을 한 칸씩 옮기며 곱의 합을 구하고 최댓값을 갱신 | [Java](./swea/1959/Solution.java) | [Java](./swea/1959/improved/Solution.java) | [Velog](https://velog.io/@rmflsvheh/SWEA-1959-%EB%91%90-%EA%B0%9C%EC%9D%98-%EC%88%AB%EC%9E%90%EC%97%B4-Java) |
| 1961 | 숫자 배열 회전 | D2 | 90도 회전 메서드를 반복 호출해 180도와 270도를 구함 | [Java](./swea/1961/Solution.java) | [Java](./swea/1961/improved/Solution.java) | [Velog](https://velog.io/@rmflsvheh/SWEA-1961-%EC%88%AB%EC%9E%90-%EB%B0%B0%EC%97%B4-%ED%9A%8C%EC%A0%84-Java) |
| 2058 | 자릿수 더하기 | D1 | 남은 수가 0이 될 때까지 일의 자리를 더하고 제거 | - | [Java](./swea/2058/improved/Solution.java) | [Velog](https://velog.io/@rmflsvheh/SWEA-2058-%EC%9E%90%EB%A6%BF%EC%88%98-%EB%8D%94%ED%95%98%EA%B8%B0-Java) |
| 2063 | 중간값 찾기 | D1 | 정렬한 뒤 가운데 index인 n/2의 값을 출력 | [Java](./swea/2063/Solution.java) | [Java](./swea/2063/improved/Solution.java) | [Velog](https://velog.io/@rmflsvheh/SWEA-2063-%EC%A4%91%EA%B0%84%EA%B0%92-%EC%B0%BE%EA%B8%B0-Java) |
| 12712 | 파리퇴치3 | D2 | 모든 칸을 중심으로 두고 방향 배열로 +와 x 방향의 합을 구해 최댓값을 갱신 | [Java](./swea/12712/Solution.java) | [Java](./swea/12712/improved/Solution.java) | [Velog](https://velog.io/@rmflsvheh/SWEA-12712-%ED%8C%8C%EB%A6%AC%ED%87%B4%EC%B9%983-Java) |

## 폴더 구조

```text
algorithm/
└── swea/
    └── 문제 번호/
        ├── Solution.java        # 직접 작성한 코드
        └── improved/
            └── Solution.java    # 개선한 코드
```

2058번은 처음 작성한 코드가 0이 포함된 수에서 틀려 개선 코드만 올렸습니다. 틀린 이유는 Velog 글에 정리했습니다.
