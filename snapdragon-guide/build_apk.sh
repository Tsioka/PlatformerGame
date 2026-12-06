#!/bin/bash
set -e
SDK=/workspace/android-sdk
BT=$SDK/build-tools/34.0.0
PLATFORM=$SDK/platforms/android-34/android.jar
PROJ=/workspace/SnapdragonGuide
BUILD=$PROJ/build
export JAVA_HOME=/workspace/android-sdk/jdk17
export PATH=$JAVA_HOME/bin:$PATH

rm -rf "$BUILD"
mkdir -p "$BUILD/gen" "$BUILD/classes"

"$BT/aapt2" compile --dir "$PROJ/res" -o "$BUILD/res.zip"
"$BT/aapt2" link -o "$BUILD/app.unsigned.apk" \
  -I "$PLATFORM" \
  --manifest "$PROJ/AndroidManifest.xml" \
  --min-sdk-version 21 --target-sdk-version 34 \
  --version-code 1 --version-name 1.0 \
  "$BUILD/res.zip" \
  --java "$BUILD/gen" --auto-add-overlay

javac -source 11 -target 11 -cp "$PLATFORM" -d "$BUILD/classes" \
  "$BUILD/gen/com/snapguide/sd/R.java" \
  "$PROJ/src/com/snapguide/sd/Chip.java" \
  "$PROJ/src/com/snapguide/sd/ChipData.java" \
  "$PROJ/src/com/snapguide/sd/MainActivity.java"

"$BT/d8" --release --min-api 21 --lib "$PLATFORM" \
  --output "$BUILD" \
  $(find "$BUILD/classes" -name '*.class')

cd "$BUILD"
cp app.unsigned.apk app.final.apk
zip -qj app.final.apk classes.dex
"$BT/zipalign" -f 4 app.final.apk app.aligned.apk

if [ ! -f "$BUILD/keystore.jks" ]; then
  keytool -genkeypair -keystore "$BUILD/keystore.jks" -alias snapguide \
    -keyalg RSA -keysize 2048 -validity 10000 \
    -storepass snapguide123 -keypass snapguide123 \
    -dname "CN=Snapdragon Guide, O=SnapGuide, C=IN"
fi
"$BT/apksigner" sign --ks "$BUILD/keystore.jks" \
  --ks-pass pass:snapguide123 --key-pass pass:snapguide123 \
  --out "$PROJ/SnapdragonGuide.apk" app.aligned.apk

"$BT/apksigner" verify --verbose "$PROJ/SnapdragonGuide.apk" | head -5
ls -lh "$PROJ/SnapdragonGuide.apk"
