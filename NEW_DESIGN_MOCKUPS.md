# Visual Mockups - Updated Design

## Main Menu Screen (New Innovative Design)

```
╔═══════════════════════════════════════════════════════╗
║  ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━  ║  ← Accent bar (#7B8CDE)
║                                                       ║
║                   ╭─────────────╮                    ║
║                   │   ╭─────╮   │                    ║  ← Circular logo card
║                   │   │     │   │                    ║    with border (#7B8CDE)
║                   │   │ 🎯  │   │                    ║
║                   │   │     │   │                    ║
║                   │   ╰─────╯   │                    ║
║                   ╰─────────────╯                    ║
║                                                       ║
║                      N N C A                         ║  ← 36sp, bold, white
║                                                       ║
║                    ──────────                        ║  ← Accent line (#4ECDC4)
║                                                       ║
║               Navegación Principal                   ║  ← 13sp, gray
║                                                       ║
║                                                       ║
║    ┌─────────────────────┐  ┌─────────────────────┐ ║
║    │                     │  │                     │ ║
║    │         🎯         │  │         🎯         │ ║  ← Icons with
║    │                     │  │                     │ ║    accent colors
║    │      Eduardo        │  │       Alexis       │ ║
║    │       Perfil        │  │       Perfil       │ ║
║    │                     │  │                     │ ║
║    └─────────────────────┘  └─────────────────────┘ ║
║    (#5B6DAE border)          (#3AAAA3 border)      ║
║                                                       ║
║    ┌───────────────────────────────────────────────┐ ║
║    │                                               │ ║
║    │     🎯          Peticiones HTTP              │ ║  ← Full width card
║    │                 Consumir APIs                │ ║
║    │                                               │ ║
║    └───────────────────────────────────────────────┘ ║
║    (#2E2E2E border, darker surface)                  ║
║                                                       ║
╚═══════════════════════════════════════════════════════╝

Background: #0F0F0F (very dark)
Cards: #1A1A1A (dark gray)
Text: #E5E5E5 (light) / #B3B3B3 (secondary)
```

---

## HTTP Requests Screen (New Feature)

### Initial State (Loading)
```
╔═══════════════════════════════════════════════════════╗
║                                                       ║
║                                                       ║
║              Peticiones HTTP                         ║  ← 28sp, bold
║              ─────────────────                       ║  ← Accent (#4ECDC4)
║                                                       ║
║                                                       ║
║                      ⟳⟳⟳                            ║  ← Loading spinner
║                    Loading...                        ║    (#7B8CDE)
║                                                       ║
║                                                       ║
║                                                       ║
║                                                       ║
║                                                       ║
║                                                       ║
║                                                       ║
║                                                       ║
║                                                       ║
╚═══════════════════════════════════════════════════════╝
```

### Loaded State (With Data)
```
╔═══════════════════════════════════════════════════════╗
║                                                       ║
║              Peticiones HTTP                         ║
║              ─────────────────                       ║
║                                                       ║
║  ┌─────────────────────────────────────────────────┐ ║
║  │ 📝 Dato Perturbador                            │ ║  ← Card 1
║  │ ──────                                          │ ║    Text API
║  │                                                  │ ║
║  │ Los cocodrilos pueden vivir más de 100         │ ║
║  │ años y no muestran signos de envejecimiento.   │ ║
║  │ Técnicamente, podrían ser inmortales si no     │ ║
║  │ fueran víctimas de enfermedades o              │ ║
║  │ depredadores.                                   │ ║
║  │                                                  │ ║
║  └─────────────────────────────────────────────────┘ ║
║                                                       ║
║  ┌─────────────────────────────────────────────────┐ ║
║  │ 🐱 Gato Aleatorio                              │ ║  ← Card 2
║  │ ──────                                          │ ║    Image API
║  │                                                  │ ║
║  │ ┌─────────────────────────────────────────────┐ │ ║
║  │ │                                             │ │ ║
║  │ │         [Random Cat Image]                  │ │ ║
║  │ │           🐱 😺 🐈                          │ │ ║  ← 250dp height
║  │ │         Cute cat photo                      │ │ ║
║  │ │                                             │ │ ║
║  │ └─────────────────────────────────────────────┘ │ ║
║  │                                                  │ ║
║  └─────────────────────────────────────────────────┘ ║
║                                                       ║
║  ┌─────────────────────────────────────────────────┐ ║
║  │           🔄 Actualizar                         │ ║  ← Refresh button
║  └─────────────────────────────────────────────────┘ ║    (#7B8CDE)
║                                                       ║
╚═══════════════════════════════════════════════════════╝
```

### Error State
```
╔═══════════════════════════════════════════════════════╗
║                                                       ║
║              Peticiones HTTP                         ║
║              ─────────────────                       ║
║                                                       ║
║                                                       ║
║                      ⚠️                              ║
║                                                       ║
║           Error: No se pudo conectar                 ║
║            Verifica tu conexión a internet           ║
║                                                       ║
║                                                       ║
║                                                       ║
║  ┌─────────────────────────────────────────────────┐ ║
║  │           🔄 Actualizar                         │ ║  ← Refresh button
║  └─────────────────────────────────────────────────┘ ║
║                                                       ║
╚═══════════════════════════════════════════════════════╝
```

---

## Color Palette Changes

### Before (Old Colors)
```
Purple Primary:   ████ #BB86FC  (bright, vibrant)
Purple Variant:   ████ #9965E8  (bright)
Teal Primary:     ████ #03DAC6  (bright, neon-like)
Teal Variant:     ████ #018786  (dark, saturated)
```

### After (New Colors - More Minimalist)
```
Blue-Purple:      ████ #7B8CDE  (soft, professional)
Blue Variant:     ████ #5B6DAE  (muted, elegant)
Cyan-Teal:        ████ #4ECDC4  (balanced, calming)
Teal Variant:     ████ #3AAAA3  (smooth, modern)
```

**Why the change?**
- Less saturated = more professional
- Softer tones = better for dark mode
- More cohesive with minimalist aesthetic
- Better visual harmony
- Reduced eye strain

---

## Component Comparison

### Old Button Style
```
┌─────────────────────────────────┐
│      Eduardo Carreño            │  ← Simple button
└─────────────────────────────────┘
Color: #6B5B95 (old purple)
```

### New Card Style
```
┌─────────────────────┐
│                     │
│        🎯          │  ← Icon with color
│                     │
│      Eduardo        │  ← Bold title
│       Perfil        │  ← Subtitle
│                     │
└─────────────────────┘
Border: #5B6DAE (new blue)
Height: 140dp
More interactive, modern
```

---

## Layout Structure Comparison

### Old Main Menu (Vertical List)
```
     [Logo]
     
     NNCA
     Selecciona un perfil
     
     [Eduardo Button]
     [Alexis Button]
```
Simple, basic, less engaging

### New Main Menu (Grid Cards)
```
━━━━━━━━━━━━━━━━━━

    ╭─────╮
    │Logo │  (circular)
    ╰─────╯
    
    NNCA
    ──────
    Navegación Principal
    
    [Eduardo]  [Alexis]
    [  HTTP Requests   ]
```
Modern, engaging, intuitive

---

## API Integration Flow

```
User Opens Screen
      ↓
Show Loading Indicator
      ↓
  ┌─────────────────┐
  │  Fetch Text API │ ← http://monsterballgo.com/api/datoperturbador
  └─────────────────┘
      ↓
  ┌─────────────────┐
  │ Fetch Image API │ ← https://cataas.com/cat
  └─────────────────┘
      ↓
  ┌─────────────────┐
  │ Display Results │ ← Hide loading, show cards
  └─────────────────┘
      ↓
User Clicks Refresh
      ↓
Repeat Process
```

**Error Handling:**
- Network timeout → Show error message
- Invalid response → Show error message
- Parse error → Show error message
- Always allow retry via refresh button

---

## Responsive Design

### Small Screen (Phone)
- Cards stack nicely in grid
- Scrollable content
- 24dp padding maintained
- Text sizes responsive

### Large Screen (Tablet)
- Grid maintains proportions
- Cards don't stretch too much
- Centered content
- Better use of space

### Landscape
- Grid adapts to wider layout
- Cards maintain aspect ratio
- Scrolling works smoothly

---

## Animation & Transitions

### Card Clicks
- Subtle ripple effect
- Material Design 3 standards
- Smooth navigation transitions

### Loading States
- Fade in/out animations
- Smooth spinner rotation
- No jarring transitions

### Image Loading
- Placeholder while loading
- Smooth fade-in when loaded
- Error state if fails

---

## Accessibility Features

✅ Content descriptions on all images
✅ High contrast text (WCAG AA)
✅ Touch targets ≥ 48dp
✅ Readable font sizes (≥ 14sp)
✅ Error messages are clear
✅ Loading states are indicated
✅ Scrollable for all screen sizes

---

## Technical Specifications

### Main Menu Layout
- Root: ConstraintLayout
- Grid: GridLayout (2 columns)
- Cards: MaterialCardView
- Corner radius: 16dp
- Card padding: 16dp
- Screen padding: 24dp

### HTTP Screen Layout
- Root: ScrollView + ConstraintLayout
- Cards: MaterialCardView
- Text card: Auto height
- Image card: 250dp height
- Corner radius: 16dp
- Card padding: 20dp
- Screen padding: 24dp

### HTTP Implementation
- Client: OkHttpClient
- Async: Kotlin Coroutines
- JSON parsing: JSONObject
- Image decode: BitmapFactory
- Error handling: try-catch
- Threading: Dispatchers.IO

---

**All designs maintain:**
- Minimalist principles
- Dark mode consistency (#0F0F0F background)
- Material Design 3 standards
- Professional appearance
- User-friendly interactions
