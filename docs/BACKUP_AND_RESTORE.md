# VibeFlow 1.0 — Backup & Restore Subsystem

## 1. Backup Manager Architecture (`BackupManager.java`)

`BackupManager` handles full JSON serialization and deserialization for all Room database entities without external JSON libraries (utilizing standard `org.json.JSONObject` and `org.json.JSONArray`).

```
┌────────────────────────────────────────────────────────┐
│                   SettingsFragment                     │
└───────────────────────────┬────────────────────────────┘
                            │
               ┌────────────┴────────────┐
               ▼                         ▼
     ACTION_CREATE_DOCUMENT     ACTION_OPEN_DOCUMENT
      (Storage Access Framework Export) (Import)
               │                         │
               └────────────┬────────────┘
                            ▼
                    BackupManager.java
                            │
                            ▼
                   vibeflow_backup.json
```

## 2. Export / Import Data Structure

```json
{
  "version": 1,
  "exportedAt": 1765432100000,
  "tasks": [
    {
      "id": 1,
      "title": "Design System Review",
      "description": "Verify theme tokens",
      "category": "Work",
      "priority": 3,
      "dueDate": 1765490000000,
      "isCompleted": false,
      "createdAt": 1765400000000
    }
  ]
}
```

## 3. Storage Access Framework Integration

- **Export**: Launches `ActivityResultContracts.StartActivityForResult()` with `Intent.ACTION_CREATE_DOCUMENT` (`application/json`).
- **Import**: Launches `ActivityResultContracts.StartActivityForResult()` with `Intent.ACTION_OPEN_DOCUMENT` (`application/json`).
