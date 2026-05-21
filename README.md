# Student Roster — RecyclerView Teaching Project

A minimal Android XML project for teaching RecyclerView fundamentals at STEP IT Academy.

## What this project demonstrates

- `data class` for a simple model (`Student`)
- Custom XML item layout (`item_student.xml`)
- A `RecyclerView.Adapter` with `ViewHolder` pattern
- `LinearLayoutManager` for vertical scrolling
- **Item click handling** via a Kotlin lambda passed into the adapter
- Wiring it all together inside `MainActivity`

## Project structure

```
app/src/main/
├── java/com/stepitacademy/studentroster/
│   ├── Student.kt            ← data class
│   ├── StudentAdapter.kt     ← Adapter + ViewHolder + click listener
│   └── MainActivity.kt       ← RecyclerView setup + Toast on click
└── res/
    ├── layout/
    │   ├── activity_main.xml ← contains the RecyclerView
    │   └── item_student.xml  ← one row template
    └── values/
        ├── strings.xml
        ├── colors.xml
        └── themes.xml
```

## Build configuration

- AGP 8.7.3
- Kotlin 2.0.21
- compileSdk 35, minSdk 26, targetSdk 35
- JDK 17
- Uses Kotlin DSL + Version Catalog (`gradle/libs.versions.toml`)

## Getting started

1. Open the project root folder in Android Studio (Ladybug or newer recommended)
2. Wait for Gradle sync to finish (Android Studio will download the wrapper JAR if missing)
3. Run on an emulator or physical device (API 26+)

## Teaching flow — I Do / We Do / You Do

**I Do (~20 min):** Walk through the existing code live. Cover:
- Why `data class` over a regular class
- The three required `Adapter` overrides
- The role of `ViewHolder` (recycling, no repeated `findViewById`)
- What `LayoutManager` does
- Lambda callback pattern — how the adapter "calls back" to MainActivity

**We Do (~15 min):** Add a `major` field to `Student`, propagate through
`item_student.xml` and `StudentAdapter`. Students see that adding one
field touches 3 files — a good lesson in adapter coupling.

**You Do (~30 min):** Two exercises for students:
1. Add a `gpa: Double` field and display it
2. Change the Toast on click into something more useful — e.g., open a
   second Activity that shows the student's full info, passing the
   student via Intent extras

## Click listener — what to highlight

When walking through `StudentAdapter.kt`, make sure students notice:

1. **Why `init` block instead of `onBindViewHolder`?** ViewHolders are reused
   during scroll. Setting the listener once in `init` avoids re-creating a
   lambda on every bind.

2. **Why `bindingAdapterPosition` instead of capturing `position`?** The
   `position` parameter passed to `onBindViewHolder` is the position at
   bind time. If the list changes (insert/remove), captured `position`
   becomes stale. `bindingAdapterPosition` reads the CURRENT position
   at click time.

3. **Why check `RecyclerView.NO_POSITION`?** During item removal animations,
   a click can fire with position = -1. Defensive check prevents
   `IndexOutOfBoundsException`.

## Useful demo moments

- Add a `Log.d("Adapter", "onCreateViewHolder called")` inside
  `onCreateViewHolder` and let students count log lines as they scroll.
  They will see the count stays near ~10 even for 15+ items — the
  recycling "aha" moment.
- Try switching `LinearLayoutManager(this)` to
  `GridLayoutManager(this, 2)` and run again — same Adapter, totally
  different visual layout. Reinforces separation of concerns.
- Tap an item and the row ripples + Toast appears at the bottom —
  good moment to point out the `selectableItemBackground` we added
  to `item_student.xml` for the ripple effect.
