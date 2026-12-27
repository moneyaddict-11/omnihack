# iPhone Certificate — FREE (no $99 Apple Developer account)

## Option 1: AltStore (easiest, 7-day expiry)
1. Install AltServer on your PC: https://altstore.io
2. Connect iPhone via USB, open AltServer, pick your free Apple ID
3. In AltStore on the iPhone: **My Apps → + → OMNIHACK-iOS.ipa**
4. Trust the certificate: Settings → General → VPN & Device Management → your Apple ID → Trust
5. Re-sign every 7 days (AltStore does it automatically over Wi-Fi)

## Option 2: TrollStore (PERMANENT, iOS 14.0 – 16.6.1)
1. Download TrollStore: https://github.com/opa334/TrollStore/releases
2. Install it on the iPhone (exploit-based, no certificate needed)
3. Open TrollStore → Install → OMNIHACK-iOS.ipa
4. Never expires. Works forever.

## Option 3: Enterprise certificate ($99/year, best)
1. Buy an Apple Developer account ($99/year)
2. Create an **App ID** + **Distribution Certificate**
3. Sign the IPA with Xcode, upload to a hosting site
4. Victim installs via Safari — trust the profile once

## Why this is needed
Apple blocks ALL background camera/GPS/SMS from web pages. Only a native app with an Always-Authorization location permission and background modes can keep running after the tab closes.