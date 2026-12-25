# Echoo — Firebase database setup

Echoo uses a separate Firebase project on the **Spark (no-cost) plan**.
Do not link a Cloud Billing account and do not switch to Blaze.

## Create the isolated backend
1. Open https://console.firebase.google.com/ and create a new project named `echoo-social`.
2. Keep the project on **Spark**. If the console asks to add billing, stop; do not add a card or billing account.
3. In Build → Authentication → Sign-in method, enable **Email/Password**.
4. In Authentication settings, require email verification in the app flow.
5. In Build → Firestore Database, create the database in production mode.
6. Register a Web app named `Echoo Web` and copy its Firebase web config. The web config is public client configuration; never share service-account JSON or private keys.
7. Send the Firebase project ID and web config to the developer so the app can be connected. Do not send passwords, private keys, or service-account files.

## Collections
- `profiles/{uid}`: public profile fields owned by the matching user.
- `posts/{postId}`: feed posts; optional `groupId` for group posts.
- `comments/{commentId}`, `reactions/{reactionId}`, `reposts/{repostId}`.
- `follows/{followId}`: follow relationships.
- `groups/{groupId}`, `group_members/{groupId_uid}`, `messages/{messageId}`.

## Security
The repository's `firestore.rules` denies access by default and requires verified email accounts.
Deploy rules from this repository with Firebase CLI after the Firebase project is created:
```sh
firebase deploy --only firestore:rules
```

## Free-tier guardrails
Spark has daily quotas. When a no-cost quota is reached, the affected service may stop until the quota resets; this setup must not upgrade the project automatically. Firestore media uploads and high-volume social feeds need separate quota review before launch.
