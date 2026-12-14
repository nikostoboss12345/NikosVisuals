# NikosVisuals (Fabric 1.21.4)

Moduły: Color Saturation, Animations, View Model, Target HUD, Target Render, Hit Sound, Name Tag, Tracers.
Menu: Right Shift (zmienisz w Sterowaniu -> NikosVisuals).

## Budowanie
1. Zainstaluj JDK 21.
2. W folderze projektu: `gradle wrapper --gradle-version 8.12` (albo skopiuj gradlew/gradle/ z https://github.com/FabricMC/fabric-example-mod).
3. `./gradlew build` (Windows: `gradlew.bat build`)
4. Gotowy plik: `build/libs/nikosvisuals-1.0.0.jar` -> do folderu `mods` razem z Fabric API 0.119.2+1.21.4.
Do testów: `./gradlew runClient`.
