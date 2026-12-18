import sys

n = int(sys.stdin.readline())
a = str(sys.stdin.readline())
sum = 0

for i in range(n):
    sum += int(a[i])

print(sum)