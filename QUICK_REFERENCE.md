# Quick Reference Guide

## 🎨 Color Palette Quick Reference

### Background Colors
```kotlin
val darkBackground = "#0F0F0F"      // Main background
val darkSurface = "#1A1A1A"         // Cards and surfaces
val darkSurfaceVariant = "#242424"  // Alternative surface
val darkDivider = "#2E2E2E"         // Borders and dividers
```

### Accent Colors
```kotlin
val darkPrimary = "#BB86FC"         // Purple - primary accent
val darkPrimaryVariant = "#9965E8"  // Darker purple
val darkSecondary = "#03DAC6"       // Teal - secondary accent
val darkSecondaryVariant = "#018786" // Darker teal
val darkAccent1 = "#6B5B95"         // Eduardo's button color
val darkAccent2 = "#50C878"         // Reserved for future use
```

### Text Colors
```kotlin
val darkTextPrimary = "#E5E5E5"     // Main text (light gray)
val darkTextSecondary = "#B3B3B3"   // Secondary text (medium gray)
```

---

## 📐 Spacing Guidelines

### Margins
- Screen padding: **24dp**
- Between major elements: **24-32dp**
- Between related elements: **12-16dp**
- Between text elements: **8-12dp**

### Card Spacing
- Corner radius (buttons): **12dp**
- Corner radius (cards): **16dp**
- Card padding: **20dp**
- Card border: **1dp**

### Touch Targets
- Button height: **56dp** (minimum)
- Icon size: **24dp** (standard)
- Minimum touch target: **48dp x 48dp**

---

## 🔤 Typography Scale

### Text Sizes
```kotlin
// Headers
val headerLarge = 32     // Team name on main menu
val headerMedium = 26    // Profile names
val headerSmall = 24     // Unused currently

// Body Text
val bodyLarge = 16       // Button text
val bodyMedium = 15      // Bio text
val bodySmall = 14       // Subtitle text
```

### Text Properties
```kotlin
// Letter Spacing
val letterSpacingHeader = 0.05f    // Headers
val letterSpacingBody = 0.02f      // Body text

// Line Spacing
val lineSpacingBio = 1.4f          // For paragraph text
```

---

## 🎯 Component Usage Guide

### MaterialButton
```xml
<com.google.android.material.button.MaterialButton
    android:layout_width="match_parent"
    android:layout_height="56dp"
    android:text="Button Text"
    android:textSize="16sp"
    android:letterSpacing="0.02"
    app:backgroundTint="@color/dark_accent_1"
    app:cornerRadius="12dp"
    app:elevation="0dp"
    app:rippleColor="@color/dark_primary"
    style="@style/Widget.Material3.Button.ElevatedButton" />
```

### MaterialCardView (Image)
```xml
<com.google.android.material.card.MaterialCardView
    android:layout_width="160dp"
    android:layout_height="160dp"
    app:cardBackgroundColor="@color/dark_surface"
    app:cardCornerRadius="16dp"
    app:cardElevation="0dp"
    app:strokeWidth="1dp"
    app:strokeColor="@color/dark_divider">
    
    <ImageView
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:scaleType="centerCrop"
        android:src="@drawable/image" />
</com.google.android.material.card.MaterialCardView>
```

### MaterialCardView (Text Container)
```xml
<com.google.android.material.card.MaterialCardView
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    app:cardBackgroundColor="@color/dark_surface"
    app:cardCornerRadius="12dp"
    app:cardElevation="0dp"
    app:strokeWidth="1dp"
    app:strokeColor="@color/dark_divider">
    
    <TextView
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:padding="20dp"
        android:textColor="@color/dark_text_secondary"
        android:lineSpacingMultiplier="1.4" />
</com.google.android.material.card.MaterialCardView>
```

### Decorative Divider
```xml
<View
    android:layout_width="60dp"
    android:layout_height="3dp"
    android:background="@color/dark_accent_1" />
```

---

## 📱 Screen Templates

### Main Menu Pattern
```
┌─────────────────────────┐
│  padding: 24dp          │
│                         │
│  [Logo - 120x120dp]     │
│  marginTop: 80dp        │
│                         │
│  [Title - 32sp]         │
│  marginTop: 24dp        │
│                         │
│  [Subtitle - 14sp]      │
│  marginTop: 8dp         │
│                         │
│  [Button - 56dp]        │
│  marginBottom: 16dp     │
│                         │
│  [Button - 56dp]        │
│                         │
└─────────────────────────┘
```

### Profile Pattern
```
┌─────────────────────────┐
│  ScrollView             │
│  padding: 24dp          │
│                         │
│  [Image Card]           │
│  160x160 or 160x190dp   │
│  marginTop: 48dp        │
│                         │
│  [Name - 26sp]          │
│  marginTop: 28dp        │
│                         │
│  [Divider - 60x3dp]     │
│  marginTop: 12dp        │
│                         │
│  [Bio Card]             │
│  marginTop: 24dp        │
│  padding: 20dp          │
│                         │
└─────────────────────────┘
```

---

## 🎨 Color Combinations

### Eduardo's Theme
- Button: `dark_accent_1` (#6B5B95)
- Divider: `dark_accent_1` (#6B5B95)
- Ripple: `dark_primary` (#BB86FC)

### Alexis's Theme
- Button: `dark_secondary_variant` (#018786)
- Divider: `dark_secondary_variant` (#018786)
- Ripple: `dark_secondary` (#03DAC6)

### Text on Dark Background
- Primary text: `dark_text_primary` (#E5E5E5)
- Secondary text: `dark_text_secondary` (#B3B3B3)
- Always use high contrast

---

## 🔧 Common Patterns

### Full Screen Layout
```xml
<ScrollView
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/dark_background"
    android:fillViewport="true">
    
    <ConstraintLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:padding="24dp">
        <!-- Content -->
    </ConstraintLayout>
</ScrollView>
```

### Centered Element
```xml
app:layout_constraintEnd_toEndOf="parent"
app:layout_constraintStart_toStartOf="parent"
```

### Stack Elements Vertically
```xml
app:layout_constraintTop_toBottomOf="@+id/previousElement"
```

---

## 📋 Checklist for New Screens

When creating a new screen, ensure:

- [ ] Use `@color/dark_background` for main background
- [ ] Add 24dp padding to root container
- [ ] Wrap in ScrollView if content might overflow
- [ ] Use MaterialButton with 12dp corners for buttons
- [ ] Use MaterialCardView with 16dp corners for images
- [ ] Use MaterialCardView with 12dp corners for text containers
- [ ] Set button height to 56dp
- [ ] Use `dark_text_primary` for headers
- [ ] Use `dark_text_secondary` for body text
- [ ] Add letter spacing to headers (0.02-0.05)
- [ ] Add line spacing to paragraphs (1.4)
- [ ] Zero elevation on all cards and buttons
- [ ] Add 1dp borders to cards (`dark_divider`)
- [ ] Add content descriptions to images
- [ ] Use semantic color references, not hardcoded colors

---

## 🚀 Quick Start Commands

### View a layout file
```bash
cat app/src/main/res/layout/fragment_main_menu.xml
```

### View color palette
```bash
cat app/src/main/res/values/colors.xml
```

### View theme configuration
```bash
cat app/src/main/res/values/themes.xml
```

### Build the app
```bash
./gradlew assembleDebug
```

### Run tests
```bash
./gradlew test
```

---

## 📚 Documentation Index

1. **[README.md](README.md)** - Project overview and setup
2. **[DESIGN_CHANGES.md](DESIGN_CHANGES.md)** - Complete design documentation
3. **[UI_MOCKUP_DESCRIPTION.md](UI_MOCKUP_DESCRIPTION.md)** - Visual mockups
4. **[IMPLEMENTATION_SUMMARY.md](IMPLEMENTATION_SUMMARY.md)** - Implementation details
5. **[CODE_EXAMPLES.md](CODE_EXAMPLES.md)** - Before/after code examples
6. **[QUICK_REFERENCE.md](QUICK_REFERENCE.md)** - This document

---

## 🎯 Key Design Principles

1. **Minimalism** - Less is more, focus on essentials
2. **Consistency** - Use same patterns across all screens
3. **Contrast** - High contrast text for readability
4. **Spacing** - Generous spacing between elements
5. **Modern** - Material Design 3 components
6. **Dark** - Dark backgrounds with light text
7. **Flat** - Zero elevation for minimalist look
8. **Rounded** - Soft corners on interactive elements

---

## 💡 Tips

- Always use semantic color names (`@color/dark_background`)
- Never hardcode colors in layouts
- Maintain 8dp grid system (8, 16, 24, 32...)
- Test on different screen sizes
- Keep touch targets at least 48dp
- Use ScrollView for potentially long content
- Add ripple effects to interactive elements
- Use proper content descriptions for accessibility

---

**Last Updated:** 2025-10-09  
**Version:** 2.0 (Dark Mode Redesign)
