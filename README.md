# Acceso Y Recreo — Digital Business Card

A static, accessible business card for Andreina Hidalgo.

## Publish with GitHub Pages

1. Open **Settings → Pages** in this repository.
2. Set the source to **Deploy from a branch**, select `main` and `/(root)`, then save.
3. GitHub Pages will show the published URL in the Pages settings when deployment is ready.

This repository is currently private. Pages availability and site visibility depend on the account plan and Pages settings. Do not change the repository to public unless you want all repository contents to be public.

## Edit the card

- `index.html`: name, role, description, contact links and social profile.
- `style.css`: colors, layout, typography and visual styling.
- `andreinahidalgo.vcf`: details saved into someone's contacts.

The QR code is generated with QRCode.js loaded from a public CDN, so it requires an internet connection. On compatible Android browsers over HTTPS, the **Write card to NFC tag** button writes this page's URL to a writable NFC tag. Writing replaces the tag's existing content; iPhones and unsupported browsers can continue to share the card using its QR code or link.