# Chawa Astha — Google Play listing draft

**App title:** Chawa Astha  
**Suggested category:** Game → Board  
**Short description (draft):** A colourful offline coin strategy board game for 2–4 local players.

## Full description (draft)

Play Chawa Astha, an original four-colour coin strategy board game. Choose 2, 3, or 4 players on one device, toss the coins, plan each move, use safe spaces wisely, capture opponents when the rules allow, and race all four pieces to the centre.

Features in the current product scope:
- Local pass-and-play for 2, 3, or 4 players.
- Offline gameplay on one device.
- Four original player colours and the custom 5×5 board.
- White/black coin toss results, movement choices, safe spaces, captures, home returns, and the inner route.
- Sound, music, volume, and motion preferences saved locally.
- In-app How to Play, Privacy, About, and match result screens.
- Portrait and landscape support.

## Source artwork
- App icon source: `icons/icon.svg`
- Feature graphic source: `play-store-assets/feature-graphic.svg`

The source artwork is not a substitute for required Play Console exports. Generate the final PNG assets at the exact Play Console dimensions and inspect them before upload. Capture phone screenshots from the final build on real devices after gameplay verification; do not submit mockups as gameplay screenshots.

## Publisher-only Play Console checklist
- Add the publisher's real name and monitored support email to the full privacy policy.
- Host the privacy policy at a public URL.
- Complete app access, ads, target-audience, content-rating, Data safety, and privacy declarations truthfully.
- Configure the publisher's own Play upload keystore in protected GitHub Actions secrets before building the signed AAB.
- Complete required internal/closed testing and production-access steps for the developer account.
- Upload a signed release AAB and confirm the listing, icon, screenshots, support contact, and privacy-policy URL.

## Current release status
The CI workflow builds a debug APK and a release AAB. The AAB is unsigned until the publisher configures the release keystore secrets. CI success verifies compilation and the scripted source checks; it does not replace real-device gameplay, compatibility, accessibility, or crash testing.
