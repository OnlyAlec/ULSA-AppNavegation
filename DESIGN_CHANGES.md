# Minimalist Dark Mode UI/UX Design Changes

## Overview
This document describes the comprehensive UI/UX redesign implemented for the NNCA application, following minimalist design principles with a dark mode theme.

## Design Philosophy
- **Minimalism**: Clean, uncluttered interfaces with focus on essential elements
- **Dark Mode**: Complete dark theme implementation for better readability and modern aesthetics
- **Consistency**: Uniform styling across all screens
- **Accessibility**: High contrast text and clear visual hierarchy

## Color Palette

### Dark Mode Colors
| Color Name | Hex Code | Usage |
|------------|----------|-------|
| dark_background | #0F0F0F | Main background color - very dark |
| dark_surface | #1A1A1A | Card and surface backgrounds |
| dark_surface_variant | #242424 | Alternative surface color |
| dark_primary | #BB86FC | Primary accent color - purple |
| dark_primary_variant | #9965E8 | Darker primary variant |
| dark_secondary | #03DAC6 | Secondary accent color - teal |
| dark_secondary_variant | #018786 | Darker secondary variant |
| dark_text_primary | #E5E5E5 | Primary text color - light gray |
| dark_text_secondary | #B3B3B3 | Secondary text color - medium gray |
| dark_accent_1 | #6B5B95 | Accent color 1 - Eduardo's button |
| dark_accent_2 | #50C878 | Accent color 2 - (reserved) |
| dark_divider | #2E2E2E | Divider and border color |

## Screen-by-Screen Changes

### Main Menu Screen (fragment_main_menu.xml)
**Before:**
- Light gray background (#EBEBEB)
- Basic buttons with solid colors
- Simple layout without modern components

**After:**
- Dark background (#0F0F0F) with 24dp padding
- MaterialButton components with rounded corners (12dp)
- Improved logo sizing (150dp → 120dp) with proper scaling
- Added subtitle "Selecciona un perfil" for better UX
- Enhanced typography with letter spacing
- Organized buttons in LinearLayout container
- Eduardo button: Purple accent (#6B5B95)
- Alexis button: Teal accent (#018786)
- Added ripple effects for better interaction feedback
- Better vertical spacing and positioning

### Eduardo Profile Screen (fragment_eduardo_profile.xml)
**Before:**
- Purple background (#D4B3DC)
- Direct image view without container
- Black text on colored background
- Center-aligned bio text

**After:**
- Dark background (#0F0F0F) wrapped in ScrollView
- Profile image in MaterialCardView with:
  - 16dp rounded corners
  - 1dp border with dark divider color
  - Proper aspect ratio (160x190dp)
- Name with enhanced typography (26sp, letter spacing)
- Decorative divider (60dp width, 3dp height, purple accent)
- Bio text in MaterialCardView for better readability:
  - Dark surface background
  - 12dp rounded corners
  - 20dp padding
  - 1.4x line spacing
  - Left-aligned text instead of center
- Overall 24dp padding on constraint layout

### Alexis Profile Screen (fragment_alexis_profile.xml)
**Before:**
- Purple background (#BA98E2)
- Direct image view without container
- Black text on colored background
- Center-aligned bio text

**After:**
- Dark background (#0F0F0F) wrapped in ScrollView
- Profile image in MaterialCardView with:
  - 16dp rounded corners
  - 1dp border with dark divider color
  - Square aspect ratio (160x160dp)
- Name with enhanced typography (26sp, letter spacing)
- Decorative divider (60dp width, 3dp height, teal accent)
- Bio text in MaterialCardView for better readability:
  - Dark surface background
  - 12dp rounded corners
  - 20dp padding
  - 1.4x line spacing
  - Left-aligned text instead of center
- Overall 24dp padding on constraint layout

## Theme Updates

### values/themes.xml
- Changed parent theme from `Theme.Material3.DayNight.NoActionBar` to `Theme.Material3.Dark.NoActionBar` (forces dark mode)
- Added all Material 3 color overrides
- Set status bar and navigation bar to dark background

### values-night/themes.xml
- Updated to match main theme configuration
- Ensures consistent dark mode in all scenarios

## Typography Improvements
- Increased text sizes for better readability
- Added letter spacing (0.02-0.05) for modern look
- Improved line height (1.4x) for bio text
- Bold weights for primary text
- Consistent text color hierarchy

## Spacing and Layout
- Consistent 24dp padding on all screens
- Proper margins between elements
- Removed excessive margins
- Better vertical distribution of elements
- ScrollView containers to handle different screen sizes

## Material Design Components
- MaterialButton for modern button styling
- MaterialCardView for elevated content
- Proper corner radius values (12-16dp)
- Subtle borders (1dp) for definition
- Zero elevation for flat, minimalist look

## Accessibility Considerations
- High contrast between text and background
- Proper content descriptions for images
- Readable font sizes (minimum 14sp)
- Touch targets appropriate size (56dp for buttons)
- Clear visual hierarchy

## Testing Recommendations
1. Test on different screen sizes (small to large)
2. Verify text readability in all lighting conditions
3. Check button tap feedback
4. Validate ScrollView behavior on small screens
5. Ensure proper navigation between screens
6. Test with different Android versions

## Future Enhancements
- Consider adding animations/transitions
- Implement dynamic theme switching (if needed)
- Add more interactive elements
- Consider adding floating action buttons
- Implement bottom navigation if more screens are added
