import sys

input = sys.stdin.readline

t = int(input())
count = 0

for i in range(t):
    vps = input().strip()
    stack = []
    is_valid = True

    for s in vps:
        if s == '(':
            stack.append(s)
        else:
            if stack:
                stack.pop()
            else:
                is_valid = False
                break

    if is_valid and not stack:
        print("YES")
    else:
        print("NO")