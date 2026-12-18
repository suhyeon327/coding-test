import sys
from collections import Counter

input = sys.stdin.readline

n = int(input())
nli = list(map(int, input().split()))
m = int(input())
mli = list(map(int, input().split()))

count = Counter(nli)

for num in mli:
    print(count[num], end = ' ')