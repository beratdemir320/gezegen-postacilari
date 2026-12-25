# Gezegen Postacıları

Kargo robotlarının bir gezegen haritasında paketlerini teslim rampasına taşımasını simüle eden Java konsol uygulaması. Bütün robotlar aynı komutları alır; sonuç, robotun gövdesine ve girdiği zemine göre değişir.

Kocaeli Üniversitesi Bilgisayar Mühendisliği, Programlama Laboratuvarı 1 dersinin 2. projesi.

## Öne çıkanlar

- Gövde, zemin ve komutlar soyut sınıflardan türetilir.
- Zemin kuralları gövdenin sınıfına değil, `Ucabilir`, `Atlayabilir` ve `Kayabilir` yeteneklerine bakar.
- Yeni gövde, zemin ve komut türleri fabrika sınıflarına kaydedilerek eklenir.
- Hatalı dosya satırları satır numarasıyla bildirilir.

## Çalıştırma

```bash
javac -encoding UTF-8 -d out src/gezegenpostacilari/*.java
java -cp out gezegenpostacilari.Main harita.txt komutlar.txt
```

## Örnek çıktı

Depodaki `harita.txt`:

```text
BOYUT 12 8
ENERJI 20
ROBOT 1 KIZAKLI
ROBOT 2 PALETLI
ROBOT 3 HAVALI
ROBOT 4 SICRAYAN
HARITA
1.I.TTTT.IIH
..IK.......H
2.IK.IIX...H
..I.K......H
3...K..III.H
.........T.H
4.~~~~IIII.H
..KKKK...T.H
```

`komutlar.txt` içindeki komutlar: `ILERI 6`, `SAG`, `ILERI 2`, `SOL`, `ILERI 11`

Sonuç:

```text
ROBOT 1 KIZAKLI KONUM 11 1 YON E ENERJI 5 DURUM TESLIM
ROBOT 2 PALETLI KONUM 11 3 YON E ENERJI 3 DURUM TESLIM
ROBOT 3 HAVALI KONUM 11 6 YON E ENERJI 7 DURUM TESLIM
ROBOT 4 SICRAYAN KONUM 1 7 YON E ENERJI 18 DURUM AKTIF
TESLIM 3
KALAN_ENERJI 33
```

Dört robottan üçü paketini teslim eder. 4 numaralı robot ise rampaya ulaşamaz.

## Harita sembolleri

| Sembol | Zemin |
|---|---|
| `.` | Düz zemin |
| `T` | Toz fırtınası |
| `K` | Kraterli kaya |
| `~` | Metan gölü |
| `I` | Buz kabuğu |
| `X` | Engel |
| `L` | Lav |
| `H` | Teslim rampası |
| `1`-`9` | Robotun başlangıç noktası |

Gövdeler: `PALETLI`, `SICRAYAN`, `HAVALI`, `KIZAKLI`, `YUZEN`

Komutlar: `ILERI n` (1-99), `SAG`, `SOL`. `#` işaretinden sonrası açıklama sayılır.
