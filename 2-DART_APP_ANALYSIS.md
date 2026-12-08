# Dart / Flutter layer — reconstructed analysis

The app's Dart code ships compiled to native machine code (`lib/armeabi-v7a/libapp.so`, ~7.7 MB). The information below was recovered from that snapshot (embedded strings, log messages, source-file paths), the plugin registrant, and the bundled asset/license manifests. Strings marked with a trailing `r` in the raw extract are an artifact of extraction.

## Identity

- Play title: **Broker King: Real Estate Deals**
- Package: `com.orangeleaf.bn`, Dart package: `package:orange_leaf`
- Built on a developer machine under `Workspace/orange-leaf/broker-king-app`
- Own Dart file observed in the snapshot: `orange_leaf/core/services/fcm_service.dart` (push handling)

## Architecture

- **State management:** flutter_riverpod (Riverpod providers; strings reference `loginProvider`, StateNotifier, ProviderSubscription).
- **Networking:** dio. Base URLs come from bundled `.env` / `.env.production` via flutter_dotenv (excluded from this repo for safety).
- **Local storage:** sqflite (offline cache), shared_preferences, flutter_secure_storage (encrypted prefs), flutter_cache_manager (brochure/PDF caching).
- **Push:** firebase_core + firebase_messaging with a custom native service (`MyFirebaseMessagingService.java`) for full-screen match alerts, deep links on cold start/resume, and coin-balance updates.
- **Maps/locations:** flutter_map with OpenStreetMap tiles (`tile.openstreetmap.org`), plus proj4dart/mgrs_dart/polylabel/dart_earcut for geo math; launches Google Maps and WhatsApp externally (`google.com/maps/search`, `wa.me`).
- **UI/misc:** google_fonts, lottie/dotlottie_loader, octo_image, image_picker, share_plus, open_filex, url_launcher, package_info_plus, flutter_native_splash, flutter_launcher_icons, rename_app, logger, rxdart, equatable, uuid, intl, http, universal_io.
- **Native interop:** jni / jni_flutter (Dart ↔ Java), datastore preferences on the Android side.

Native plugins wired in (from `GeneratedPluginRegistrant.java`): firebase_core, firebase_messaging, flutter_plugin_android_lifecycle, flutter_secure_storage, image_picker_android, jni, jni_flutter, open_filex, package_info_plus, share_plus, shared_preferences_android, sqflite_android, url_launcher_android.

## Feature inventory (from embedded UI text and log messages)

### Auth & onboarding
- "Login as Broker", phone-number login with OTP ("Verify & Login", "Verify Phone", "Invalid OTP", "PHONE NUMBER").
- Registration/business credentials step: "Enter your business credentials to complete registration."
- Profile setup: "Complete your professional identity to begin.", "Edit Profile", "Profile Setup", profile sync on startup.

### Leads (broker-posted requirements)
- "CREATE LEAD", "MY LEADS", "NEW LOAN LEAD", "Direct Lead", "DIRECT LEADS".
- Lead form fields: Client Type, Name of Client, Phone Number of Client, BHK Type (incl. "4+ BHK", multiple select), PROPERTY TYPE, Carpet Area (min/max, sq. ft.), Expected Price, PREFERRED LOCATIONS, Parking Requirement, Additional notes ("Add any specific requirements or features...", "Any specific requirements or preferences?").
- Lead states: "Lead created successfully", "Incorrect Requirement", filters ("Filter Leads", "PROJECT LEAD FILTERS"), empty states ("No Matching Results", "Try adjusting or clearing your filters...").
- Loan leads: "NEW LOAN LEAD", "REQUIRED LOAN AMOUNT", "Please enter loan amount", "No Loan Leads", "You haven't added any loan leads yet. Anchor a new lead to get started."

### Inventory (supply side)
- "MY INVENTORY", "Post Inventory", "Post Requirement", "DIRECT INVENTORY", "Error fetching inventory", "No unlocked inventory yet".
- Access control: "You do not have access to direct inventory. Please contact your RM." (RM = relationship manager).

### Matching engine
- After posting: a waiting screen with progress lines — "ANALYZING MARKET DATA...", "MATCHING PARAMETERS...", "SCANNING INVENTORY...", "SYNCHRONIZING WITH BROKERS...", "OPTIMIZING MATCHES...", "Connecting to global network and computing optimal matches for your property..."
- Async completion: "Generation is taking longer than expected. You will receive a push notification shortly!", "Matches are taking a bit longer than expected..."
- Results: "MATCHES", "MATCHES FOR THIS POST", "New Match", "NEW MATCH ALERT", "Match Alert for", "Matches Ready", "Tap to view matches for your post", "% Match", "No Matches Found".
- FCM flows: message types `new_match` and `post_matches_ready`; full-screen intent alert on Android for new matches; deep link to profile/post on tap; pending deep links cached for cold start.

### Unlock with coins
- "UNLOCK", "UNLOCK (", "UNLOCK FOR FREE", "UNLOCKS LEFT", "Unlock Contact", "Are you sure you want to unlock this?"
- Coin economy: "You don't have enough coins to unlock this contact. Please contact your RM to add more.", "Failed to unlock contact", "Failed to unlock post", "FCM: Updating coin balance via loginProvider".
- Unlocked collections: "No unlocked direct leads yet", "No unlocked project leads yet".

### Projects (builder/developer side)
- "PROJECT LEADS", "PROJECT REPRESENTATIVE", "ABOUT PROJECT", "Project Location", "Leads for this Project", "No Matching Project Leads", "There are no active projects listed at the moment."
- Documents: "MASTER PLAN", "View Master Plan", "Project Layout (PDF)", "Floor Plan", "Share Brochure", "Share File"; background brochure downloads ("Background Download Completed/Failed/Rejected for Project", "Brochure already cached for Project").

### Team / workspace
- "Manage Team", "Invite Team Member", "SEND INVITATION", "Team Invite", "Invitation for", "Invitation sent to", "Pending Invitation", "Accept Invitation", "Cancel Invitation", "Decline this invitation and start fresh", "Invited by", "Orange Leaf Team".
- Roles: "ASSIGN ROLE", "Role Management", "Admins can manage members, settings, and view all workspace content.", "Members can access projects and contribute but cannot manage billing or workspace settings.", "'s role updated to", "Remove Member", "Remove from Team", "has been removed from the team."

### Localities & geo
- "ASSIGNED LOCALITIES" (brokers are assigned areas), "Add City", "Add Locality", "Search Localities", "Search for a locality...", "Search building name", "Search office building...", "At least one city must be selected.", "No assigned localities available for filtering."
- Area resolution: "Resolving area...", "Could not resolve this area. Try a more specific neighbourhood or pick a building.", "AREA_NOT_FOUND".

### Contact actions
- WhatsApp and dialer deep links: "Could not launch WhatsApp for", "Could not launch phone dialer for", "LaunchPhone".

### Monetization / gating
- "SUBSCRIPTION REQUIRED", coin-based unlocks, RM-mediated top-ups (see above).

## What is NOT recoverable

Exact Dart source code, widget tree code, and the backend API surface (endpoints live in the excluded `.env` files and in compiled code). Version 1.00.07 predates the current Play release (1.00.34), so newer features/fixes are not reflected here.
