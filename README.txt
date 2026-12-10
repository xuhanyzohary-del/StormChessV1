STORM CHESS V1
==============

Features:
- Offline chess against a computer opponent
- Easy / Normal / Hard / Extreme bot levels
- Legal moves, check, checkmate, stalemate, castling, en-passant and promotion
- Undo, restart and board flip
- Dark red Storm theme

AUTO APK BUILD (GitHub Actions)
-------------------------------
1. Extract this ZIP on a computer or in Termux with Python 3.
2. Run: python 1.py
3. Paste a GitHub Personal Access Token when prompted.
   The token needs repository access (classic token: repo scope).
4. The script creates/pushes the project to a GitHub repository and waits for
   GitHub Actions to build the APK. The APK is saved in this folder as
   Storm-Chess-V1.apk when the workflow completes.

If GitHub asks for additional permissions, allow Actions to run.
Build output is a debug APK, suitable for testing/sideloading. It is not a
Play Store release-signed APK.
