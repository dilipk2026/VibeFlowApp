# VibeFlow 1.0 — Neo-Glass 3D Design System

## 1. Overview
VibeFlow 1.0 adopts the **Neo-Glass 3D Design Language** — a modern, glassmorphic UI system featuring layered translucent card depth, subtle stroke bevel highlights, glossy gradients, animated progress rings, and high-contrast typography designed for maximum readability and touch friendliness.

---

## 2. Centralized Semantic Design Tokens

### Color Palette Tokens (`colors.xml`)
- `colorPrimary`: `#7C3AED` (VibeFlow Purple)
- `colorPrimaryVariant`: `#5B21B6`
- `colorSecondary`: `#00F0FF` (Cyan Accent)
- `dark_bg_main`: `#0B0D14` (Deep Space Navy)
- `dark_surface_card`: `#1A2233` (Glass Surface)
- `text_primary_dark`: `#F5F7FF` (Crisp White)
- `text_secondary_dark`: `#B8C1D6` (Secondary Muted)

---

## 3. Theme Foundation

VibeFlow 1.0 supports 10 theme presets defined in `themes.xml`:
1. **Midnight Purple** (Default)
2. **Ocean Blue**
3. **Sunset Glow**
4. **Emerald Forest**
5. **Rose Gold**
6. **Cyber Neon**
7. **Arctic Glass**
8. **Pure AMOLED**
9. **Classic Light**
10. **Classic Dark**

All themes dynamically inject primary colors, secondary accents, background colors, card surface backgrounds, and dialog themes (`Theme.VibeFlow.BottomSheetDialog` & `Theme.VibeFlow.Dialog`).

---

## 4. Reusable Custom Components

| Component | Class | Layout XML Usage |
| :--- | :--- | :--- |
| **GlassCard** | `com.vibeflow.ui.components.GlassCard` | Glassmorphic card container with stroke bevel and touch scale animation. |
| **GlassButton** | `com.vibeflow.ui.components.GlassButton` | Translucent glass button with white border and touch animation. |
| **GlossyButton** | `com.vibeflow.ui.components.GlossyButton` | 3D Glossy button with top specular highlight and gradient background. |
| **GradientButton** | `com.vibeflow.ui.components.GradientButton` | Linear gradient button (`#00F0FF` -> `#7C3AED` -> `#FF2E93`). |
| **GlassToolbar** | `com.vibeflow.ui.components.GlassToolbar` | Translucent top action toolbar with white/muted title colors. |
| **GlassDialog** | `com.vibeflow.ui.components.GlassDialog` | Helper for creating glassmorphic AlertDialogs. |
| **GlassBottomSheet** | `com.vibeflow.ui.components.GlassBottomSheet` | Base class for glass styled `BottomSheetDialogFragment`. |
| **GlassInputField** | `com.vibeflow.ui.components.GlassInputField` | Translucent `TextInputLayout` container with focus border. |
| **ModernSwitch** | `com.vibeflow.ui.components.ModernSwitch` | Custom styled `SwitchMaterial`. |
| **GlassNavigationBar** | `com.vibeflow.ui.components.GlassNavigationBar` | Glassmorphic bottom navigation bar container. |
| **AnimatedProgressRing** | `com.vibeflow.ui.components.AnimatedProgressRing` | Custom Canvas circular progress ring with neon gradient arc. |
| **AnimatedIconView** | `com.vibeflow.ui.components.AnimatedIconView` | ImageView with built-in pulse glow and touch scale animation. |
| **GlassFloatingActionButton**| `com.vibeflow.ui.components.GlassFloatingActionButton` | Floating Action Button with glass glow and press scale. |
| **AnimatedLoadingView** | `com.vibeflow.ui.components.AnimatedLoadingView` | Custom Canvas spinning pulse loading view. |
| **EmptyStateView** | `com.vibeflow.ui.components.EmptyStateView` | Reusable empty state view with illustration icon and description. |
| **PremiumGameCard** | `com.vibeflow.ui.components.PremiumGameCard` | Card container for Games Center tiles with Cyan bevel stroke. |

---

## 5. Animation Framework (`AnimationUtils.java`)
- `AnimationUtils.applyTouchScale(view)`: Touch scale press effect (`scaleX/scaleY 0.95f`).
- `AnimationUtils.startCardFloating(view)`: Smooth floating `translationY` motion animation.
- `AnimationUtils.startPulseGlow(view)`: Alpha pulse glow animation (`0.6f -> 1.0f`).
- `AnimationUtils.fadeInView(view, durationMs)`: Smooth fade-in view entrance.
