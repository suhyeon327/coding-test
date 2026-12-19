import sys

input = sys.stdin.readline

t = int(input())
count = 0

for i in range(t):
    vps = input()
    count = 0

    for s in vps:
        if (s == '('):
            count += 1
        elif (s == ')'):
            count -= 1
            if count < 0:
                break
    if count == 0:
        print("YES")
    else:
        print("NO")