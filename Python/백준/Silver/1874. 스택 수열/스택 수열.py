import sys

input = sys.stdin.readline

n = int(input())
stack = []
result = []
count = 1

for i in range(n):
    a = int(input())

    if not stack or stack[-1] < a:
        for i in range(count, a + 1):
            stack.append(i)
            result.append("+")
        count = a + 1
    
    if stack[-1] == a:
        stack.pop()
        result.append("-")
    else:
        result = ["NO"]
        break

print(*result, sep="\n")