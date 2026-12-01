# Mobile Studio

A complete Android Roblox development environment inspired by Roblox Studio, RuStudio, and Mobile Studio.

## Features

### Project Management
- Create, open, rename, delete, duplicate projects
- Import/export `.rbxl` and `.rbxlx` files
- Project templates (Baseplate, Flat Terrain, Obstacle Course, Racing, Empty)
- Automatic saving and project backups
- Recent projects history

### Advanced Luau Editor
- Syntax highlighting for Luau/Roblox APIs
- Autocomplete with Roblox globals and services
- Line numbers, bracket matching, auto-indentation
- Multiple script tabs (Script, LocalScript, ModuleScript)
- Find & replace, code formatting
- Script templates (Server, Client, Module, DataStore, UI, etc.)

### Roblox Explorer
- Full instance hierarchy (Workspace, Players, ReplicatedStorage, etc.)
- Create, delete, rename, duplicate, move instances
- Search and filter instances
- Expand/collapse folders
- Context menus for quick actions

### Properties Editor
- Edit all common properties (Name, Position, Size, Color, Material, etc.)
- Categorized property view (Data, Appearance, Behavior, Physics, etc.)
- Type-appropriate editors (color picker, vector inputs, enum dropdowns)
- Real-time updates to project data

### 3D Viewport
- 3D camera with orbit, pan, zoom controls
- Selection, Move, Rotate, Scale tools
- Grid and axis indicators
- Touch-optimized mobile controls
- Part creation (Block, Sphere, Cylinder, Wedge, CornerWedge)

### AI Assistant
- Generate Luau scripts from natural language
- Explain and debug code
- Fix errors and optimize performance
- Generate UI and game systems
- Configurable providers (OpenAI, Anthropic, Google, Local)

### Debugging & Console
- Output console with filtering (Errors, Warnings, Info, Verbose)
- Error highlighting and stack traces
- Real-time log streaming

### Professional UI
- Dark, Light, and AMOLED themes
- Electric blue accent with glassmorphism
- Customizable font size and family
- Adjustable UI scaling
- Smooth animations and transitions

## Requirements

- Android 7.0+ (API 24)
- ARM64 or x86_64 device
- 2GB+ RAM recommended
- OpenGL ES 3.0+ for 3D viewport

## Building

See [BUILD.md](BUILD.md) for detailed build instructions.

## Architecture

Mobile Studio follows Clean Architecture with MVVM pattern:

```
app/src/main/java/com/mobilestudio/
├── data/
│   ├── model/          # Project, Instance, ScriptFile entities
│   ├── local/          # Room database, DAOs, converters
│   └── repository/     # Repository implementations
├── domain/
│   ├── repository/     # Repository interfaces
│   └── usecase/        # Business logic (ProjectUseCases, etc.)
├── ui/
│   ├── main/           # MainActivity, navigation
│   ├── dashboard/      # Home screen
│   ├── editor/         # Luau code editor
│   ├── explorer/       # Instance explorer
│   ├── properties/     # Properties panel
│   ├── viewport/       # 3D viewport
│   ├── console/        # Output console
│   ├── ai/             # AI assistant
│   └── settings/       # Settings screen
├── service/            # AutoSave, Import/Export
├── util/               # RobloxParser, helpers
└── di/                 # Koin modules
```

**Key Technologies:** Kotlin + Coroutines + Flow, Jetpack Compose + Material 3, Room, DataStore, Koin, Filament, WorkManager

## License

MIT License - see LICENSE for details.

## Disclaimer

Mobile Studio is an independent project not affiliated with Roblox Corporation. "Roblox" and "Roblox Studio" are trademarks of Roblox Corporation.