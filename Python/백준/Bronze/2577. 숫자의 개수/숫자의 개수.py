import sys

input = sys.stdin.readline

a = int(input())
b = int(input())
c = int(input())
num = a * b * c
li = [0] * 10

while (num != 0):
    d = num % 10
    li[d] += 1
    num //= 10

print(*li, sep='\n')