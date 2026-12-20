import sys

input = sys.stdin.readline

str = input().strip()
if str == '':
    print(0)
else:
    print(len(list(str.split(" "))))