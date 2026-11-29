import random

N = 10**4
numeri = random.sample(range(1, N+1), N)

for i in range(len(numeri)):
    min_i = i
    for j in range(i + 1, len(numeri)):
        if numeri[j] < numeri[min_i]:
            min_i = j
        
    numeri[i], numeri[min_i] = numeri[min_i], numeri[i]

print(numeri)
if numeri == sorted(numeri):
    print("ordinato")
else:
    print("disordinato")
