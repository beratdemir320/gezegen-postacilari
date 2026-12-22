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
