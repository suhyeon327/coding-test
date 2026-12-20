import sys

input = sys.stdin.readline

n = int(input())
score = list(map(int, input().split()))
result = [i / max(score) * 100 for i in score]
print(sum(result) / n)