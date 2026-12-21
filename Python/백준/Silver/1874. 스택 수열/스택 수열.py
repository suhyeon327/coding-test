import sys

input = sys.stdin.readline

n = int(input())
stack = list()
result = list()
count = 0

for i in range(n):
    a = int(input())
    if not stack:
        for i in range(count + 1, a + 1):
            count += 1
            stack.append(i)
            result.append("+")
        stack.pop()
        result.append("-")
    elif stack[-1] > a:
        result.append("NO")
    elif stack[-1] != a:
        for i in range(count + 1, a + 1):
            count += 1
            stack.append(i)
            result.append("+")
        stack.pop()
        result.append("-")
    else:
        stack.pop()
        result.append("-")

if "NO" in result:
    print("NO")
else:
    print(*result, sep="\n")