# Offline queue and sync for the exam hall door

## The problem

Invigilators check each candidate against their registration photo on the way into the hall. Queues build up fast at doors. Keep the frame gap short and show a clear pass or fail so nobody has to read the screen.

## What this does

Works with no signal at the exam hall door and syncs decision results to your server whenever a connection appears.

Each decision goes into a small SQLite outbox. A WorkManager `CoroutineWorker` posts pending rows to your endpoint when the network is available, backs off on failure, and deletes rows only after a 2xx. Only the result and ids are sent, never an image.

Face matching and liveness come from the FaceOnLive Android SDK, so the images never leave the phone: [Face-Recognition-SDK-Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android).

## Try it

- [ ] Download the Android SDK from the FaceOnLive repo (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and copy the aar files into `app/libs/`.
- [ ] Copy `local.properties.example` to `local.properties` and set `face.license`. Licences are issued against a machine code (see `FaceSdk.machineCode`).
- [ ] Import the project in Android Studio. It builds with compileSdk 34 and minSdk 24.
- [ ] Deploy to a phone, not an emulator.
- [ ] Identify a photo with airplane mode on, then turn it off and watch the queue drain.

## FAQ

**What if the registration photo is old?**
Run enrolment again from a fresh capture on the day. A stale photo is the most common cause of honest candidates failing.

**What if the same row is posted twice?**
It can happen. Every row has a stable id, so de-duplicate on the server.

## More from FaceOnLive

For the server-side version of this whole flow, see https://github.com/faceonlive/idv-agent. More on-device and server SDKs are at https://solutions.faceonlive.si.
