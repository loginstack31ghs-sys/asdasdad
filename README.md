# LobiPlugin

Spigot **1.21.11** için lobi plugini.

## Özellikler
- Oyuncu nerede olursa olsun girişte ve ölünce lobi spawn'ına ışınlanır (`371.452 -10.0 103.567`)
- `/register` ve `/login` sistemi (şifreler PBKDF2 ile hash'lenir)
- Sadece `lobi` dünyasında görünen scoreboard
- Multiverse ile birlikte çalışır

## Derleme
JDK 21 ve Maven gerekir.

```
mvn clean package
```

`target/LobiPlugin-1.0.0.jar` dosyasını sunucunun `plugins/` klasörüne at.

## Komutlar
| Komut | Açıklama | Yetki |
|---|---|---|
| `/register <şifre> <şifre>` | Kayıt ol | herkes |
| `/login <şifre>` | Giriş yap | herkes |
| `/lobi reload` | Config'i yeniler | `lobi.admin` |

## Ayarlar
`plugins/LobiPlugin/config.yml`: dünya adı, spawn koordinatı, giriş süresi ve scoreboard satırları.
