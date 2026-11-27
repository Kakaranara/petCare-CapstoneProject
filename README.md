# PetCare

PetCare merupakan sebuah aplikasi android yang memungkinkan pengguna untuk berinteraksi dengan dokter hewan untuk berkonsultasi terkait kendala dalam kesehatan hewan peliharaan kesayangan. Selain itu, pengguna juga dapat saling bertukar cerita dengan orang lain lewat fitur story. 

**Kekurangan** : Dengan terbatasnya sumber daya, maka kami menggunakan chatbot sebagai ganti dari konsultasi dengan dokter secara langsung. 

## Fitur 
* Chatbot   : Fitur untuk melakukan konsultasi hewan peliharaan melalui chatbot.
* Story     : Fitur untuk menambahkan, mengupload, dan melihat cerita mengenai hewan peliharaan. 
* Schedule  : Fitur penjadwalan kegiatan hewan peliharaan. Contohnya jadwal mandi, makan, jalan-jalan, dsb. 
* News      : Fitur untuk menampilkan berita terkait hewan / peliharaan. Berita ini disajikan dalam beberapa kategori.
* Nearest Petshop : Fitur untuk melihat titik lokasi pet shop terdekat dari lokasi pengguna sekarang. 

## Screenshot

<p align ="left" >
  <img src="https://user-images.githubusercontent.com/74239131/208044349-92abc712-04cc-4abe-9135-d149ec0f8d27.png" width="256" height="512"/>
  <img src="https://user-images.githubusercontent.com/74239131/208046512-69f3750d-7cd1-49e6-a31a-c0239480f524.png" width="256" height="512"/>
  <img src="https://user-images.githubusercontent.com/74239131/208046579-4669e45b-b3fd-4344-b7c8-d12b22fd629d.png" width="256" height="512"/>
  <img src="https://user-images.githubusercontent.com/74239131/208046597-84c67d90-d291-4c7b-9ed6-d56a56ace491.png" width="256" height="512"/>
</p>




## Build locally

Use JDK 17 and install Android SDK Platform 36 in Android Studio. Set
`ANDROID_HOME` or create an Android Studio `local.properties` with `sdk.dir`.
Download `google-services.json` from the Firebase project for
`com.example.petcare` and place it in `app/`. Enable the app's Firebase
providers and register the signing certificate fingerprints used for Google
Sign-In.

On Windows:

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest :app:lintRelease
```

Set these properties in your user-level Gradle `gradle.properties` or pass them
with `-P`:

- `PETCARE_MAPBOX_TOKEN` supplies a dedicated public Mapbox token for nearby pet
  shop search. Set it outside the repository. The token is packaged in the APK.
- `PETCARE_MAPS_API_KEY` supplies the Android-restricted Maps SDK key.
- `PETCARE_PRIVACY_POLICY_URL` adds a link to the public privacy policy in Profile.
- `PETCARE_ACCOUNT_DELETION_URL` adds a link to the public account and data
  deletion request form in Profile. The operator must verify and fulfill requests
  against the production data stores.

## Before submitting to Google Play

- Generate a signed Android App Bundle using Android Studio and the app's upload
  key. For an existing listing, verify the application ID and use a version code
  higher than every version previously uploaded.
- Publish the privacy policy and deletion request page, configure both URLs
  above, and enter them in Play Console. Complete Data safety using the actual
  production Firebase, Maps, and app data flows.
- The public Story and comment features require terms acceptance before
  posting, in-app reporting of people and content, user blocking, and an active
  moderation process. These still need to be implemented before publishing
  those features.
- Test sign-in, profile updates, stories, nearby shops, and reminders on an
  Android 16 device with production configuration. Reminders use inexact alarms
  and can arrive later than requested. Story sharing sends the story text
  through the share sheet. Shareable links would need a hosted HTTPS destination.
