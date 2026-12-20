# Glass GUI (Minecraft 26.3, Fabric)

CHUA duoc bien dich thu. Co the can sua vai ten ham (xem comment "LUU Y" trong code).

## Cach chay
1. Cach de nhat: vao https://fabricmc.net/develop/template , chon Minecraft 26.3,
   tai template ve, roi chep thu muc `src/` cua project nay de len `src/` cua template
   (giu nguyen gradlew, gradle wrapper cua template).
   Doi package trong fabric.mod.json neu ban doi ten.
2. Mo bang IntelliJ IDEA (2025.3+), dung JDK 25.
3. Chay task Gradle `runClient`.

Neu dung nguyen project nay: can them gradle wrapper (`gradle wrapper`) vi
ban zip khong kem file wrapper.

## Cau truc
- glass/Glass.java          : ve hop kinh bo goc + vien sang
- glass/GlassButton.java    : nut co hieu ung hover
- glass/GlassEditBox.java   : o nhap chu
- glass/GlassTitleScreen.java: menu chinh moi
- mixin/MinecraftMixin.java : thay menu chinh goc
