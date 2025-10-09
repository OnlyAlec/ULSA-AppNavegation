# UI/UX Visual Mockup Description

This document describes the visual appearance of each screen after the minimalist dark mode redesign.

## Main Menu Screen

```
┌─────────────────────────────────────┐
│         Dark Background (#0F0F0F)   │
│                                     │
│              [NNCA Logo]            │ ← 120x120dp, centered
│                                     │
│                 NNCA                │ ← 32sp, bold, white text
│                                     │
│          Selecciona un perfil       │ ← 14sp, gray text
│                                     │
│                                     │
│                                     │
│   ┌───────────────────────────┐   │
│   │   Eduardo Carreño         │   │ ← Purple button (#6B5B95)
│   │                           │   │   12dp rounded corners, 56dp height
│   └───────────────────────────┘   │
│                                     │
│   ┌───────────────────────────┐   │
│   │   Alexis Chacon           │   │ ← Teal button (#018786)
│   │                           │   │   12dp rounded corners, 56dp height
│   └───────────────────────────┘   │
│                                     │
│                                     │
└─────────────────────────────────────┘
```

### Key Features:
- Clean, centered layout
- Logo at top with generous spacing
- Modern MaterialButtons with ripple effects
- Distinct colors for each profile button
- Subtle subtitle for guidance
- 24dp padding around entire screen

---

## Eduardo Profile Screen

```
┌─────────────────────────────────────┐
│         Dark Background (#0F0F0F)   │
│                                     │
│     ┌─────────────────────┐        │
│     │                     │        │ ← Profile image in card
│     │   [Profile Image]   │        │   160x190dp, 16dp rounded
│     │                     │        │   corners, bordered
│     │                     │        │
│     └─────────────────────┘        │
│                                     │
│        Eduardo Carreño              │ ← 26sp, bold, white text
│                                     │
│          ━━━━━━━                   │ ← Purple accent divider
│                                     │
│   ┌───────────────────────────┐   │
│   │                           │   │
│   │  [Bio text content...]    │   │ ← Dark surface card (#1A1A1A)
│   │  Ella es una devota...    │   │   12dp rounded corners
│   │  ...multiple lines...     │   │   20dp padding
│   │                           │   │   1.4x line spacing
│   │                           │   │
│   └───────────────────────────┘   │
│                                     │
│    (Scrollable if needed)          │
│                                     │
└─────────────────────────────────────┘
```

### Key Features:
- Profile image elevated in MaterialCardView
- Decorative accent line matching button color
- Bio text in readable card container
- Left-aligned text for better readability
- ScrollView for content overflow
- Professional, clean layout

---

## Alexis Profile Screen

```
┌─────────────────────────────────────┐
│         Dark Background (#0F0F0F)   │
│                                     │
│     ┌─────────────────────┐        │
│     │                     │        │ ← Profile image in card
│     │   [Profile Image]   │        │   160x160dp, 16dp rounded
│     │                     │        │   corners, bordered
│     └─────────────────────┘        │
│                                     │
│         Alexis Chacon               │ ← 26sp, bold, white text
│                                     │
│          ━━━━━━━                   │ ← Teal accent divider
│                                     │
│   ┌───────────────────────────┐   │
│   │                           │   │
│   │  [Bio text content...]    │   │ ← Dark surface card (#1A1A1A)
│   │  Soy Alexis Chacon...     │   │   12dp rounded corners
│   │  ...multiple lines...     │   │   20dp padding
│   │                           │   │   1.4x line spacing
│   │                           │   │
│   └───────────────────────────┘   │
│                                     │
│    (Scrollable if needed)          │
│                                     │
└─────────────────────────────────────┘
```

### Key Features:
- Square profile image for variety
- Teal accent line matching button color
- Consistent layout with Eduardo's profile
- Same professional styling and spacing
- Optimized for readability

---

## Color Usage Summary

### Background Layers:
1. **Main background** (#0F0F0F) - Nearly black, base layer
2. **Surface/Cards** (#1A1A1A) - Slightly lighter, content containers
3. **Dividers** (#2E2E2E) - Subtle borders

### Text Hierarchy:
1. **Primary text** (#E5E5E5) - Names, titles, important content
2. **Secondary text** (#B3B3B3) - Bio text, descriptions, subtitles

### Accent Colors:
1. **Purple** (#6B5B95, #BB86FC) - Eduardo's theme
2. **Teal** (#018786, #03DAC6) - Alexis's theme

### Interactive Elements:
- Buttons have 12dp corner radius
- Cards have 16dp corner radius
- All have subtle 1dp borders for definition
- Ripple effects on buttons for feedback

---

## Design Principles Applied

1. **Minimalism**
   - Removed unnecessary decorative elements
   - Focused on content and functionality
   - Clean lines and simple shapes

2. **Dark Mode**
   - Very dark backgrounds to reduce eye strain
   - High contrast text for readability
   - Subtle use of accent colors

3. **Material Design 3**
   - Modern Material components
   - Appropriate elevation and layering
   - Consistent spacing (8dp grid)

4. **Typography**
   - Clear hierarchy through size and weight
   - Adequate line spacing for comfort
   - Letter spacing for modern look

5. **Accessibility**
   - High contrast ratios
   - Proper touch target sizes
   - Content descriptions on images
   - Scrollable content for all screen sizes

---

## Comparison with Original Design

### Before:
- Light/colored backgrounds (#EBEBEB, #D4B3DC, #BA98E2)
- Flat buttons without modern styling
- Basic layouts without cards
- Center-aligned text (harder to read in paragraphs)
- No visual hierarchy or sophisticated spacing

### After:
- Consistent dark theme (#0F0F0F)
- Modern MaterialButtons with rounded corners
- Card-based content organization
- Left-aligned text in bio sections
- Clear visual hierarchy with proper spacing
- Professional, cohesive design language
