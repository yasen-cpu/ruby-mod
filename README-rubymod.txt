مود الياقوت - Minecraft 1.20.1 Forge
=====================================
1) نزّل Forge 1.20.1 MDK (47.2.0) وفك ضغطه في مجلد.
2) انسخ محتوى هذا الـZIP فوق مجلد MDK (ادمج المجلدات، استبدل build.gradle و settings.gradle و gradle.properties).
3) تأكد من وجود gradlew و gradlew.bat و مجلد gradle/wrapper من MDK.
4) ثبّت JDK 17 وتحقق: java -version
5) شغّل: gradlew runClient      (أول مرة تستغرق وقتاً طويلاً)
6) للإنتاج النهائي: gradlew build  ثم خذ build/libs/rubymod-1.0.0.jar

ملاحظة: صور الدرع ruby_layer_1.png و ruby_layer_2.png مولّدة بشكل مبدئي بسيط،
استبدلها بتصميمك لو أردت شكلاً أدق على جسم اللاعب.

اختبار داخل اللعبة:
/give @s rubymod:ruby 64
/tp @s 0 -59 0
أنشئ عالماً جديداً دائماً لاختبار توليد الخام.