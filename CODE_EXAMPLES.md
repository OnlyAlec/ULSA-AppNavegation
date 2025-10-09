# Code Examples: Before and After

This document shows specific code examples of the changes made during the minimalist dark mode redesign.

## 1. Color Palette (colors.xml)

### Before
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <color name="black">#FF000000</color>
    <color name="white">#FFFFFFFF</color>
</resources>
```

### After
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <!-- Original colors -->
    <color name="black">#FF000000</color>
    <color name="white">#FFFFFFFF</color>
    
    <!-- Minimalist Dark Mode Palette -->
    <color name="dark_background">#0F0F0F</color>
    <color name="dark_surface">#1A1A1A</color>
    <color name="dark_surface_variant">#242424</color>
    <color name="dark_primary">#BB86FC</color>
    <color name="dark_primary_variant">#9965E8</color>
    <color name="dark_secondary">#03DAC6</color>
    <color name="dark_secondary_variant">#018786</color>
    <color name="dark_text_primary">#E5E5E5</color>
    <color name="dark_text_secondary">#B3B3B3</color>
    <color name="dark_accent_1">#6B5B95</color>
    <color name="dark_accent_2">#50C878</color>
    <color name="dark_divider">#2E2E2E</color>
</resources>
```

**Key Changes:**
- Added 12 new dark mode colors
- Semantic naming (dark_background, dark_surface, etc.)
- High contrast text colors for readability

---

## 2. Theme Configuration (themes.xml)

### Before
```xml
<style name="Base.Theme.NNKC" parent="Theme.Material3.DayNight.NoActionBar">
    <!-- Customize your light theme here. -->
</style>
```

### After
```xml
<style name="Base.Theme.NNKC" parent="Theme.Material3.Dark.NoActionBar">
    <!-- Minimalist Dark Mode Colors -->
    <item name="colorPrimary">@color/dark_primary</item>
    <item name="colorPrimaryVariant">@color/dark_primary_variant</item>
    <item name="colorSecondary">@color/dark_secondary</item>
    <item name="colorSecondaryVariant">@color/dark_secondary_variant</item>
    <item name="android:colorBackground">@color/dark_background</item>
    <item name="colorSurface">@color/dark_surface</item>
    <item name="android:textColorPrimary">@color/dark_text_primary</item>
    <item name="android:textColorSecondary">@color/dark_text_secondary</item>
    <item name="android:statusBarColor">@color/dark_background</item>
    <item name="android:navigationBarColor">@color/dark_background</item>
</style>
```

**Key Changes:**
- Changed parent from `DayNight` to `Dark` (enforces dark mode)
- Applied all color palette attributes
- Configured system UI colors (status bar, navigation bar)

---

## 3. Main Menu Button

### Before
```xml
<Button
    android:id="@+id/eduardoButton"
    android:layout_width="0dp"
    android:layout_height="wrap_content"
    android:layout_marginStart="32dp"
    android:layout_marginEnd="32dp"
    android:layout_marginBottom="16dp"
    android:backgroundTint="#000000"
    android:text="Eduardo Carreño"
    android:textColor="@color/white"
    app:layout_constraintBottom_toTopOf="@+id/alexisButton"
    app:layout_constraintEnd_toEndOf="parent"
    app:layout_constraintStart_toStartOf="parent" />
```

### After
```xml
<com.google.android.material.button.MaterialButton
    android:id="@+id/eduardoButton"
    android:layout_width="match_parent"
    android:layout_height="56dp"
    android:layout_marginBottom="16dp"
    android:text="Eduardo Carreño"
    android:textSize="16sp"
    android:textColor="@color/white"
    android:letterSpacing="0.02"
    app:backgroundTint="@color/dark_accent_1"
    app:cornerRadius="12dp"
    app:elevation="0dp"
    app:rippleColor="@color/dark_primary"
    style="@style/Widget.Material3.Button.ElevatedButton" />
```

**Key Changes:**
- Changed from `Button` to `MaterialButton`
- Added rounded corners (12dp)
- Fixed height (56dp) for better touch targets
- Added letter spacing for modern look
- Used semantic color reference
- Added ripple effect
- Zero elevation for flat design

---

## 4. Profile Image

### Before
```xml
<ImageView
    android:id="@+id/profileImageView"
    android:layout_width="150dp"
    android:layout_height="180dp"
    android:layout_marginTop="64dp"
    android:src="@drawable/lalo"
    app:layout_constraintEnd_toEndOf="parent"
    app:layout_constraintStart_toStartOf="parent"
    app:layout_constraintTop_toTopOf="parent" />
```

### After
```xml
<com.google.android.material.card.MaterialCardView
    android:id="@+id/profileImageCard"
    android:layout_width="160dp"
    android:layout_height="190dp"
    android:layout_marginTop="48dp"
    app:cardBackgroundColor="@color/dark_surface"
    app:cardCornerRadius="16dp"
    app:cardElevation="0dp"
    app:strokeWidth="1dp"
    app:strokeColor="@color/dark_divider"
    app:layout_constraintEnd_toEndOf="parent"
    app:layout_constraintStart_toStartOf="parent"
    app:layout_constraintTop_toTopOf="parent">

    <ImageView
        android:id="@+id/profileImageView"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:scaleType="centerCrop"
        android:src="@drawable/lalo"
        android:contentDescription="Profile image" />

</com.google.android.material.card.MaterialCardView>
```

**Key Changes:**
- Wrapped image in MaterialCardView
- Added 16dp rounded corners
- Added 1dp border for definition
- Set proper scaleType (centerCrop)
- Added content description for accessibility
- Zero elevation for flat design

---

## 5. Profile Name TextView

### Before
```xml
<TextView
    android:id="@+id/nameTextView"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_marginTop="32dp"
    android:text="Eduardo Carreño"
    android:textColor="@color/black"
    android:textSize="24sp"
    android:textStyle="bold"
    app:layout_constraintEnd_toEndOf="parent"
    app:layout_constraintStart_toStartOf="parent"
    app:layout_constraintTop_toBottomOf="@+id/profileImageView" />
```

### After
```xml
<TextView
    android:id="@+id/nameTextView"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_marginTop="28dp"
    android:text="Eduardo Carreño"
    android:textColor="@color/dark_text_primary"
    android:textSize="26sp"
    android:textStyle="bold"
    android:letterSpacing="0.02"
    app:layout_constraintEnd_toEndOf="parent"
    app:layout_constraintStart_toStartOf="parent"
    app:layout_constraintTop_toBottomOf="@+id/profileImageCard" />
```

**Key Changes:**
- Changed text color from black to dark_text_primary
- Increased text size (24sp → 26sp)
- Added letter spacing (0.02) for modern look
- Referenced card instead of image for constraints

---

## 6. Bio Text in Card

### Before
```xml
<TextView
    android:id="@+id/bioTextView"
    android:layout_width="0dp"
    android:layout_height="wrap_content"
    android:layout_marginStart="32dp"
    android:layout_marginTop="16dp"
    android:layout_marginEnd="32dp"
    android:text="Bio text..."
    android:textAlignment="center"
    android:textColor="@color/black"
    app:layout_constraintEnd_toEndOf="parent"
    app:layout_constraintStart_toStartOf="parent"
    app:layout_constraintTop_toBottomOf="@+id/nameTextView" />
```

### After
```xml
<com.google.android.material.card.MaterialCardView
    android:id="@+id/bioCard"
    android:layout_width="0dp"
    android:layout_height="wrap_content"
    android:layout_marginTop="24dp"
    app:cardBackgroundColor="@color/dark_surface"
    app:cardCornerRadius="12dp"
    app:cardElevation="0dp"
    app:strokeWidth="1dp"
    app:strokeColor="@color/dark_divider"
    app:layout_constraintEnd_toEndOf="parent"
    app:layout_constraintStart_toStartOf="parent"
    app:layout_constraintTop_toBottomOf="@+id/divider">

    <TextView
        android:id="@+id/bioTextView"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:padding="20dp"
        android:text="Bio text..."
        android:textAlignment="textStart"
        android:textColor="@color/dark_text_secondary"
        android:textSize="15sp"
        android:lineSpacingMultiplier="1.4" />

</com.google.android.material.card.MaterialCardView>
```

**Key Changes:**
- Wrapped in MaterialCardView for better readability
- Changed from center to left alignment (textStart)
- Added 20dp padding inside card
- Changed to dark_text_secondary color
- Added 1.4x line spacing
- Set explicit text size (15sp)
- Added card styling (rounded corners, border)

---

## 7. Screen Background

### Before (Main Menu)
```xml
<androidx.constraintlayout.widget.ConstraintLayout
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="#EBEBEB"
    tools:context=".MainMenuFragment">
```

### After (Main Menu)
```xml
<androidx.constraintlayout.widget.ConstraintLayout
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/dark_background"
    android:padding="24dp"
    tools:context=".MainMenuFragment">
```

**Key Changes:**
- Changed background from light gray to dark
- Added consistent 24dp padding
- Used semantic color reference

---

## 8. Profile Screen Structure

### Before
```xml
<androidx.constraintlayout.widget.ConstraintLayout
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="#D4B3DC"
    tools:context=".EduardoProfileFragment">
    
    <!-- Direct content -->
    
</androidx.constraintlayout.widget.ConstraintLayout>
```

### After
```xml
<ScrollView
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/dark_background"
    android:fillViewport="true">

    <androidx.constraintlayout.widget.ConstraintLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:padding="24dp"
        tools:context=".EduardoProfileFragment">
        
        <!-- Content -->
        
    </androidx.constraintlayout.widget.ConstraintLayout>

</ScrollView>
```

**Key Changes:**
- Wrapped in ScrollView for responsiveness
- Changed background to dark mode
- Added fillViewport for proper sizing
- Added consistent 24dp padding

---

## 9. Decorative Divider (New Element)

### Added in Profile Screens
```xml
<View
    android:id="@+id/divider"
    android:layout_width="60dp"
    android:layout_height="3dp"
    android:layout_marginTop="12dp"
    android:background="@color/dark_accent_1"
    app:layout_constraintEnd_toEndOf="parent"
    app:layout_constraintStart_toStartOf="parent"
    app:layout_constraintTop_toBottomOf="@+id/nameTextView" />
```

**Purpose:**
- Visual separator between name and bio
- Adds color accent (purple for Eduardo, teal for Alexis)
- Enhances visual hierarchy
- Modern design element

---

## Summary of Changes

### Component Upgrades
- `Button` → `MaterialButton`
- `ImageView` → `MaterialCardView` + `ImageView`
- Direct text → `MaterialCardView` + `TextView`
- `ConstraintLayout` → `ScrollView` + `ConstraintLayout`

### Styling Improvements
- Rounded corners on all interactive elements
- Consistent padding (24dp)
- Better spacing between elements
- Enhanced typography (letter spacing, line height)
- High contrast colors
- Zero elevation for flat design

### Accessibility
- Content descriptions on images
- High contrast text
- Proper touch target sizes
- Readable font sizes

### Modern Design
- Material Design 3 components
- Dark mode color palette
- Card-based layouts
- Subtle borders and dividers
- Ripple effects on buttons
