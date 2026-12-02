# Combined Feature List: Blazify + Resso 3.7.1 (audited APK)

**Sources**
- **Resso 3.7.1** (`com.moonvideo.android.resso`, 87.4 MB, 80k classes, 89 native libs) — inferred from APK audit: `AndroidManifest.xml` strings, component names, `res/navigation`, layout/asset/drawable names, native libs. (No decompiled source; some items are inferred from naming.)
- **Blazify** (`com.blazify.music`, https://github.com/VIKASH1060/blazify / rajendra7169/blazify) — from README/repo. GPL-3.0.

---

## 1) Playback & Audio

| Feature | Resso 3.7.1 | Blazify | Combined / Notes |
|---|:---:|:---:|---|
| Streaming playback | ✅ (`PlayerService`, media/browser) | ✅ (YouTube Music catalogue) | Core streaming player |
| Gapless playback | ⚠️ likely | ✅ (Media3/ExoPlayer) | Gapless queue |
| Queue: reorder/drag, swipe remove, add next | ✅ (playing layouts) | ✅ | Full queue management |
| Shuffle / Repeat (one/all/off) | ✅ (exo/repeat icons in res) | ✅ | Standard modes |
| Radio / autoplay / station | ✅ (`radio_station_lottie`, radio collect) | ✅ (Radio & autoplay) | Keep playing after queue ends |
| Offline downloads | ✅ (`download_*` assets/layouts, DownloadService/import) | ✅ | Save for offline; Wi-Fi-only option |
| Smart download / download sync | ✅ (`user_smart_download_*`, download sync favorites) | ⚠️ partial | Resso smart-download UX |
| Local device music / import | ✅ (`LocalTrackService`, `ImportSongService`, local scan) | ✅ (own music, folder browse, tag fix) | Local + cloud library |
| Audio quality selection | ⚠️ (quality dialog layouts) | ✅ | Selectable streaming quality |
| Equalizer / sound effects | ✅ (`audio_effect/*.json`: bass/electronic/hiphop/pop/rock/sertanejo/vocal/baile_funk/forro, `libaudioeffect.so`, sound effect UI) | ✅ (10-band EQ, 13 presets, preamp, AutoEQ, bass/surround/reverb) | **Merge:** Resso preset styles + Blazify full parametric EQ/AutoEQ |
| Volume normalization / loudness | ⚠️ possible | ✅ | Normalize volume |
| Tempo / pitch / speed | ⚠️ (exo speed icon present) | ✅ | Playback speed & pitch control |
| Skip silence | ❓ | ✅ | Podcast/music option |
| Sleep timer | ✅ (`user_me_tab_sleep_*` drawables) | ✅ (countdown + end-of-song) | Sleep timer |
| Song recognition / identify | ✅ (`IdentifyNotificationService`, `playing_identify_*`) | ✅ (Song recognition) | Identify music around you |
| Chromecast / cast | ✅ (`ChromeCastOptionsProvider`, ActiveChromeCast, cast lottie) | ⚠️ (F-Droid build no cast; desktop/mobile varies) | TV casting |
| Lock screen player | ✅ (`LockScreenActivity`) | ✅ | Lock screen controls |
| Media notification / controls | ✅ (`PlayerService`, notification router, media button receiver) | ✅ | Notification playback |
| Android Auto | ⚠️ (media browse/service present) | ✅ | In-car playback |
| Widgets | ✅ (`BigMostPlayedWidgetProvider`, `SmallMostPlayedWidgetProvider`, WidgetProvider) | ✅ | Home screen widgets |
| Audio output switching | ⚠️ | ✅ | Speaker/wired/USB/Bluetooth picker |
| Double-tap seek | ❓ | ✅ | Configurable seek |

## 2) Discovery, Library & Content

| Feature | Resso 3.7.1 | Blazify | Combined / Notes |
|---|:---:|:---:|---|
| Home / For You / discovery feed | ✅ (`feed`, `explore_main`, `for_you_spot_*`, discovery assets) | ✅ (Home, For you, Quick picks) | Personalized home |
| Search (songs, artists, albums, playlists, podcasts) | ✅ (`search` nav/layouts, sug/search UI) | ✅ | Unified search |
| Charts / trending / new releases | ✅ (`feed_chart_*`, chart layouts) | ✅ (Charts & new releases) | Charts tab |
| Playlists (create/edit/reorder/share) | ✅ (`playlist` nav, playlist layouts, sync anim) | ✅ | Full playlist management |
| Albums / Artists / Tracks | ✅ (`album`, `artist` nav) | ✅ | Core catalog entities |
| Podcasts / shows / episodes | ✅ (`podcast` nav, podcast collection/marked episodes sync) | ✅ (Podcasts, per-show speed) | Podcast support |
| Radio stations | ✅ (`radio_station_lottie`, radio collect) | ✅ | Radio |
| Snippets / short-form music video clips | ✅ (`snippets` nav, `SnippetsMVActivity`, snippet lottie/layouts) | ❌ | Resso-distinctive short video/snippet feed |
| Vibe / mood / music reactions | ✅ (`vibe` layouts, `playing_music_reaction_*` chill/energetic/happy/romantic/sad) | ❌ | Mood/reaction layer |
| Taste builder / onboarding personalization | ✅ (`TasteBuilderActivity`, artist/langs taste) | ⚠️ | Onboarding taste selection |
| Posters / visual sharing / video cut | ✅ (`poster` nav, `PosterCutVideoActivity`, poster effects) | ❌ | Visual poster/story creation |
| Comments / hashtags / social feed | ✅ (`comment` nav, comment/hashtag layouts) | ❌ | Social comments |
| Social graph / follow / friends | ✅ (`social_graph` nav, follow/friends layouts, user profile) | ❌ | Follow artists/users/friends |
| Messaging / IM | ✅ (`im` nav) | ❌ | In-app messaging |
| Listen Together / shared room sync | ⚠️ (ws/channel infra present) | ✅ (room code, in sync) | Real-time co-listening |
| Playlist import (file/link) | ✅ (`playlist_importing`, import song) | ✅ | Import from external sources |
| Backup / restore | ❓ | ✅ | Library backup |

## 3) Lyrics & Visuals

| Feature | Resso 3.7.1 | Blazify | Combined / Notes |
|---|:---:|:---:|---|
| Synced lyrics | ✅ (`anim_lyric_more`, lyrics layouts/drawables) | ✅ (word-by-word) | Time-synced lyrics |
| Floating lyrics / overlay | ✅ (`playing_floatlyrics_*`, lock/open/close) | ⚠️ | Floating desktop-like overlay |
| Lyrics poster / share lyrics | ✅ (`bg_lyrics_poster_panel`, share lyrics) | ⚠️ | Shareable lyric cards |
| Lyrics translation | ⚠️ | ✅ | Translate lyrics |
| Romanization | ⚠️ | ✅ | Sing along in any script |
| Lyrics provider priority | ❌ | ✅ (multi-provider) | Multiple lyrics sources |
| Player designs / themes | ✅ (Resso UI style, dark) | ✅ (6 designs: Classic/Ring/Full Art/Record/Cassette/Video Art) | Multiple player skins |
| Dynamic theming from artwork | ⚠️ | ✅ | Album-art color extraction |
| Seekbar styles | ⚠️ | ✅ (Capsule/Wavy/Slim) | Seekbar customization |
| Pure black / OLED | ⚠️ | ✅ | AMOLED mode |

## 4) Account, Social Login & Sharing

| Feature | Resso 3.7.1 | Blazify | Combined / Notes |
|---|:---:|:---:|---|
| Google sign-in / library sync | ✅ (Google auth libs) | ✅ (optional) | Sync library/playlists |
| TikTok / TT login & sync | ✅ (`TTLoginCallbackActivity`, TT liked sync, TT auth) | ❌ | Resso/TikTok ecosystem |
| Facebook login/share | ✅ (Facebook SDK, CustomTabActivity) | ❌ | Social login |
| Share (tracks/playlists/posters/lyrics) | ✅ (`share_navigation`, share layouts, UgShare) | ✅ | Rich sharing |
| User profile / avatar / vibe profile | ✅ (user/profile/vibe/avatar layouts) | ❌ | Profile customization |
| Follow artists/users, friends | ✅ (follow layouts, social graph) | ❌ | Social graph |

## 5) Monetization & Premium

| Feature | Resso 3.7.1 | Blazify | Combined / Notes |
|---|:---:|:---:|---|
| Free + Premium/VIP tiers | ✅ (`vip` nav, paywall layouts, `RedeemSuccessActivity`, family plan) | ❌ (free/open-source) | Optional premium |
| Paywall / trials / redeem | ✅ (paywall anim, redeem, family manage) | ❌ | Subscription flows |
| Ads / mediation | ✅ (AdMob, AppLovin MAX, Pangle/Bytedance) | ❌ (no own ads) | Ad-supported tier |

## 6) Platform / Infra / Quality

| Feature | Resso 3.7.1 | Blazify | Combined / Notes |
|---|:---:|:---:|---|
| Android 8.0+ support | ✅ (min/target varies) | ✅ (API 26+) | Modern Android |
| In-app updates | ⚠️ (update meta) | ✅ | Self-update / Obtainium/F-Droid |
| Backup/restore | ❓ | ✅ | Data portability |
| Multi-language / localization | ✅ (i18n resources implied) | ✅ (Weblate) | Localization |
| Privacy / no tracking option | ❌ (heavy analytics/ads SDKs) | ✅ (no tracking, no account needed) | Privacy-first mode |
| Desktop/iOS versions | ❌ | ✅ (separate repos) | Cross-platform roadmap |

---

## Implementation status in current `RessoLike-Blazify` scaffold

| Area | Current status | Next to build |
|---|---|---|
| Resso-style dark UI shell | ✅ done | Polish to match Resso spacing/typography |
| Bottom nav + play bar + track list/detail | ✅ done | Mini-player sync, full player screen |
| ExoPlayer streaming from URL | ✅ done | Queue, repeat/shuffle, notification media session |
| Blazify catalog hook | ✅ placeholder | Real resolver/backend for Blazify stream URLs |
| Downloads/offline | ❌ | ExoPlayer download manager / local cache |
| Lyrics | ❌ | LRC/synced lyrics view + floating lyrics |
| EQ/sound effects | ❌ | AudioEffect/Equalizer integration |
| Search/discovery/charts | ❌ | API + UI |
| Podcasts/snippets/vibe | ❌ | Content models + dedicated screens |
| Login/social/share | ❌ | Auth + share intents |
| Cast/widgets/Android Auto | ❌ | Media session extensions |

**Licensing caution:** Blazify is GPL-3.0. If you copy Blazify code into this app, the combined distributed work must comply with GPL-3.0 (keep license/notices, provide corresponding source). Using Blazify only as a link/source reference is different from embedding its code.
