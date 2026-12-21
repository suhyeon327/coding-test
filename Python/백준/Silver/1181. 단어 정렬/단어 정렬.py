import sys

input = sys.stdin.readline

n = int(input())
li = set()

for i in range(n):
    li.add(input().strip())

li = list(li)
li.sort(key=lambda x : (len(x), x))

print(*li, sep="\n")