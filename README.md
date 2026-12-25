# Öffi Sounds

[![License: GPL-3.0](https://img.shields.io/github/license/thrillfall/OeffiSounds)](https://www.gnu.org/licenses/gpl-3.0)
[![GitHub Release](https://img.shields.io/github/v/release/thrillfall/OeffiSounds)](https://github.com/thrillfall/OeffiSounds/releases)
[![Issues](https://img.shields.io/github/issues/thrillfall/OeffiSounds)](https://github.com/thrillfall/OeffiSounds/issues)
[![Translations on Weblate](https://hosted.weblate.org/widget/antennapod/app/svg-badge.svg?native=1)](https://hosted.weblate.org/engage/antennapod/)
[![IzzyOnDroid monthly downloads](https://img.shields.io/badge/dynamic/json?url=https://dlstats.izzyondroid.org/iod-stats-collector/stats/basic/monthly/rolling.json&query=$.['de.oeffisounds.app']&label=IzzyOnDroid%20monthly%20downloads)](https://apt.izzysoft.de/packages/de.oeffisounds.app)
[![IzzyOnDroid yearly downloads](https://img.shields.io/badge/dynamic/json?url=https://dlstats.izzyondroid.org/iod-stats-collector/stats/basic/yearly/rolling.json&query=$.['de.oeffisounds.app']&label=IzzyOnDroid%20yearly%20downloads)](https://apt.izzysoft.de/packages/de.oeffisounds.app)

Öffi Sounds is a fork of [AntennaPod](https://github.com/AntennaPod/AntennaPod), the free and open-source podcast manager for Android.

It focuses on discovering and listening to content from German public radio via **ARD Sounds** (formerly **ARD Audiothek**), while keeping the core AntennaPod podcast management and playback experience.

## Differences vs AntennaPod

- **ARD Sounds / ARD Audiothek integration**: included as a search provider, plus special home screen modules focused on public radio content.
- **BBC Sounds integration**: search and subscribe to BBC podcasts (opt-in via Settings → Search).
- **SRF Play integration**: search and discover Swiss public radio podcasts (opt-in via Settings → Search).
- **ORF Sound integration**: search and discover Austrian public radio podcasts (opt-in via Settings → Search).
- **Deutschlandfunk integration**: search and discover podcasts from Deutschlandfunk and Deutschlandfunk Kultur (opt-in via Settings → Search).
- **RTVE integration**: search and discover podcasts from Spain's public broadcaster (opt-in via Settings → Search).
- **Nextcloud SSO**: Nextcloud sync login via the Nextcloud app account chooser (no manual username/password entry).
- **Provider Choice**: user can select whoch podcast services to query (and which not).
<img src="fastlane/metadata/android/en-US/images/phoneScreenshots/01.png" alt="Screenshot" height="200">

## Downloads

APK releases are published on GitHub:
https://github.com/thrillfall/OeffiSounds/releases

### Latest Release (2.11.3)

- Fix: ARD Sounds episodes that are scheduled but not published yet are no longer listed as unplayable entries — they show up once ARD publishes them

### Previous Releases

#### 2.11.2

- Fix: podcasts listed with an `http://` address (e.g. many RTVE programmes) can be opened, subscribed to and played again — all `http://` requests are now upgraded to `https://`

#### 2.11.1

- Updated to AntennaPod 3.12.3, with upstream fixes for seeking, headset/media buttons, the widget, the playback history, the inbox and the listening statistics

#### 2.11.0

- Home screen: new "ARD Sounds: Highlights" section at the top with the large editorial banners from the ARD Sounds start page (e.g. "Krieg der Welten") as wide cards
- Home screen: larger tiles with up to three lines of title, so titles are cut off less often

#### 2.10.4

- Fix: the "ARD Sounds entdecken" section on the home screen was empty for the same reason as the rows fixed in 2.10.3 — it lists the ARD's current editorial rows again
- "ARD Sounds: Empfohlen" no longer repeats the podcasts shown right below it in "ARD Sounds entdecken"

#### 2.10.3

- Fix: the "Heute wichtig" and "ARD Sounds: Empfohlen" rows on the home screen were empty after ARD changed their APIs — both are filled again, and tapping an entry in "Heute wichtig" now opens the episode directly

#### 2.10.2

- Fix: the app no longer crashes on startup after installing or updating — the release build's code shrinker had stripped a constructor WorkManager creates by reflection and miscompiled the preferences class

#### 2.10.1

- Fix: ARD Sounds and SRF Play entries without audio are no longer imported — they showed up in the episode list without a play button

#### 2.10.0

- Rebased on AntennaPod 3.12.0: upstream's rewritten playback service, home screen and database improvements
- Fix: ARD Sounds and SRF Play feeds could crash while parsing on Android 6 and 7
- Minimum Android version is now 6 (was 5)

#### 2.9.0

- Player: optional volume slider that plays back more quietly than the lowest Android volume step allows (down to -30 dB), enabled via Settings → Playback

#### 2.8.4

- ARD Sounds: fixed the home-screen Podcast-Charts showing only a single tile with the rest black/flickering — the charts now load from the ARD Sounds home board via GraphQL and no longer re-flash placeholders on every update

#### 2.8.3

- Android Auto: restore the media-app descriptor that was dropped during the rebrand, so the app is discovered and shown in the car again

#### 2.8.2

- F-Droid listing: summary tagline no longer references the upstream fork; now leads with the app's actual features

#### 2.8.1

- Fix infinite sync loop: feeds whose refresh never recorded a timestamp (local feeds, cancelled downloads) no longer trap gpodder/Nextcloud sync in a perpetual loop

#### 2.8.0

- ARD Sounds: full episode shownotes (previously truncated)
- ARD Sounds: fix episodes showing "Medienadresse: null"
- ARD Sounds: fix crash when clicking show teasers on home screen

#### 2.7.5

- Fix infinite sync loop when non-subscribed feeds exist in the database

#### 2.7.1

- Fix Nextcloud sync: subscription upload no longer fails with "No value for update_urls" error (regression from SSO rewrite)

#### 2.7.0

- RTVE integration: search and discover podcasts from Spain's public broadcaster
- Home screen: new "RTVE: Podcasts" section

#### 2.6.0

- Deutschlandfunk integration: search and discover podcasts from Deutschlandfunk and Deutschlandfunk Kultur
- Home screen: new "Deutschlandfunk: Beliebte Podcasts" section

#### 2.5.0

- ORF Sound integration: search and discover Austrian public radio podcasts
- Home screen: new "ORF Sound: Podcasts" section
- Search provider settings: individual toggles instead of multi-select dialog
- Apple (iTunes) and Podcast Index disabled by default

#### 2.4.1

- "What's New" popup shown once after updating, highlighting new provider integrations

#### 2.4.0

- SRF Play integration: search and discover Swiss public radio podcasts (opt-in via Settings → Search)
- Home screen: new "SRF Play: Beliebte Podcasts" section showing popular SRF podcasts

#### 2.0.2

- BBC Sounds — filter out search results with no valid podcast RSS feed, reducing dead subscription links

#### 2.0.1

- ARD Sounds — renamed from ARD Audiothek

#### 2.0.0

- BBC Sounds — find and subscribe to BBC sounds podcasts (opt-in via Settings → Search)
- Search providers — user can now select which podcast services to query in settings
- ARD Audiothek — updated to new playout API for the "Was ist heute wichtig" section

## Support / Issues

Please report bugs and feature requests here:
https://github.com/thrillfall/OeffiSounds/issues

## License

Öffi Sounds (and upstream AntennaPod) is licensed under the GNU General Public License (GPL-3.0). You can find the license text in the `LICENSE` file.

## Translations

Translations are handled on Weblate:
https://hosted.weblate.org/projects/antennapod/

## Building

Build like a standard Android/Gradle project. The release artifact used for distribution is built via:

`./gradlew :app:assembleFreeRelease`

