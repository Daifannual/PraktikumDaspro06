teks = input("Masukkan string: ")

n = len(teks)

faktorialN = 1
for i in range(1, n + 1):
    faktorialN = faktorialN * i

penyebut = 1
sudahDihitung = ""

for i in range(0, n):
    if teks[i] not in sudahDihitung:
        jumlahHuruf = 0
        for j in range(0, n):
            if teks[j] == teks[i]:
                jumlahHuruf = jumlahHuruf + 1

        faktorialHuruf = 1
        for j in range(1, jumlahHuruf + 1):
            faktorialHuruf = faktorialHuruf * j

        penyebut = penyebut * faktorialHuruf
        sudahDihitung = sudahDihitung + teks[i]

hasil = faktorialN // penyebut
print("Jumlah string berbeda yang bisa dibuat:", hasil)