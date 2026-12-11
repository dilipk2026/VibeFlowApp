package com.vibeflow.data;

import com.vibeflow.data.entity.AlarmEntity;
import com.vibeflow.data.entity.FocusSessionEntity;
import com.vibeflow.data.entity.HabitEntity;
import com.vibeflow.data.entity.JournalEntity;
import com.vibeflow.data.entity.StickyNoteEntity;
import com.vibeflow.data.entity.TaskEntity;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;

public class BackupManager {

    public static class FullBackupData {
        public List<TaskEntity> tasks = new ArrayList<>();
        public List<StickyNoteEntity> notes = new ArrayList<>();
        public List<HabitEntity> habits = new ArrayList<>();
        public List<JournalEntity> journals = new ArrayList<>();
        public List<FocusSessionEntity> sessions = new ArrayList<>();
        public List<AlarmEntity> alarms = new ArrayList<>();
    }

    public static String exportFullBackupToJson(
            List<TaskEntity> tasks,
            List<StickyNoteEntity> notes,
            List<HabitEntity> habits,
            List<JournalEntity> journals,
            List<FocusSessionEntity> sessions,
            List<AlarmEntity> alarms) {

        JSONObject root = new JSONObject();
        try {
            root.put("version", 2);
            root.put("timestamp", System.currentTimeMillis());

            // 1. Tasks
            JSONArray taskArray = new JSONArray();
            if (tasks != null) {
                for (TaskEntity task : tasks) {
                    JSONObject obj = new JSONObject();
                    obj.put("title", task.title);
                    obj.put("description", task.description);
                    obj.put("priority", task.priority);
                    obj.put("isCompleted", task.isCompleted);
                    obj.put("dueDate", task.dueDate);
                    obj.put("createdAt", task.createdAt);
                    obj.put("category", task.category);
                    obj.put("repeatSchedule", task.repeatSchedule);
                    taskArray.put(obj);
                }
            }
            root.put("tasks", taskArray);

            // 2. Notes
            JSONArray noteArray = new JSONArray();
            if (notes != null) {
                for (StickyNoteEntity note : notes) {
                    JSONObject obj = new JSONObject();
                    obj.put("content", note.content);
                    obj.put("colorHex", note.colorHex);
                    obj.put("createdAt", note.createdAt);
                    noteArray.put(obj);
                }
            }
            root.put("notes", noteArray);

            // 3. Habits
            JSONArray habitArray = new JSONArray();
            if (habits != null) {
                for (HabitEntity habit : habits) {
                    JSONObject obj = new JSONObject();
                    obj.put("title", habit.title);
                    obj.put("streakDays", habit.streakDays);
                    obj.put("isCompletedToday", habit.isCompletedToday);
                    obj.put("createdAt", habit.createdAt);
                    habitArray.put(obj);
                }
            }
            root.put("habits", habitArray);

            // 4. Journals
            JSONArray journalArray = new JSONArray();
            if (journals != null) {
                for (JournalEntity journal : journals) {
                    JSONObject obj = new JSONObject();
                    obj.put("title", journal.title);
                    obj.put("content", journal.content);
                    obj.put("moodTag", journal.moodTag);
                    obj.put("createdAt", journal.createdAt);
                    journalArray.put(obj);
                }
            }
            root.put("journals", journalArray);

            // 5. Focus Sessions
            JSONArray sessionArray = new JSONArray();
            if (sessions != null) {
                for (FocusSessionEntity s : sessions) {
                    JSONObject obj = new JSONObject();
                    obj.put("mode", s.mode);
                    obj.put("durationMinutes", s.durationMinutes);
                    obj.put("timestamp", s.timestamp);
                    obj.put("isCompleted", s.isCompleted);
                    sessionArray.put(obj);
                }
            }
            root.put("focusSessions", sessionArray);

            // 6. Alarms
            JSONArray alarmArray = new JSONArray();
            if (alarms != null) {
                for (AlarmEntity a : alarms) {
                    JSONObject obj = new JSONObject();
                    obj.put("title", a.title);
                    obj.put("hour", a.hour);
                    obj.put("minute", a.minute);
                    obj.put("isEnabled", a.isEnabled);
                    obj.put("repeatSchedule", a.repeatSchedule);
                    obj.put("createdAt", a.createdAt);
                    alarmArray.put(obj);
                }
            }
            root.put("alarms", alarmArray);

        } catch (JSONException e) {
            e.printStackTrace();
        }
        return root.toString();
    }

    public static FullBackupData parseFullBackupJson(String jsonStr) {
        FullBackupData data = new FullBackupData();
        if (jsonStr == null || jsonStr.trim().isEmpty()) return data;

        try {
            JSONObject root = new JSONObject(jsonStr);

            // Tasks
            if (root.has("tasks")) {
                JSONArray array = root.getJSONArray("tasks");
                for (int i = 0; i < array.length(); i++) {
                    JSONObject obj = array.getJSONObject(i);
                    TaskEntity t = new TaskEntity(
                            obj.optString("title", "Imported Task"),
                            obj.optString("description", ""),
                            obj.optInt("priority", 1),
                            obj.optLong("dueDate", System.currentTimeMillis()),
                            obj.optLong("createdAt", System.currentTimeMillis())
                    );
                    t.isCompleted = obj.optBoolean("isCompleted", false);
                    t.category = obj.optString("category", "Personal");
                    t.repeatSchedule = obj.optString("repeatSchedule", "None");
                    data.tasks.add(t);
                }
            }

            // Notes
            if (root.has("notes")) {
                JSONArray array = root.getJSONArray("notes");
                for (int i = 0; i < array.length(); i++) {
                    JSONObject obj = array.getJSONObject(i);
                    data.notes.add(new StickyNoteEntity(
                            obj.optString("content", ""),
                            obj.optString("colorHex", "#FFF59D"),
                            obj.optLong("createdAt", System.currentTimeMillis())
                    ));
                }
            }

            // Habits
            if (root.has("habits")) {
                JSONArray array = root.getJSONArray("habits");
                for (int i = 0; i < array.length(); i++) {
                    JSONObject obj = array.getJSONObject(i);
                    data.habits.add(new HabitEntity(
                            obj.optString("title", "Habit"),
                            obj.optInt("streakDays", 0),
                            obj.optLong("createdAt", System.currentTimeMillis())
                    ));
                }
            }

            // Journals
            if (root.has("journals")) {
                JSONArray array = root.getJSONArray("journals");
                for (int i = 0; i < array.length(); i++) {
                    JSONObject obj = array.getJSONObject(i);
                    data.journals.add(new JournalEntity(
                            obj.optString("title", "Entry"),
                            obj.optString("content", ""),
                            obj.optString("moodTag", "Focused"),
                            obj.optLong("createdAt", System.currentTimeMillis())
                    ));
                }
            }

            // Focus Sessions
            if (root.has("focusSessions")) {
                JSONArray array = root.getJSONArray("focusSessions");
                for (int i = 0; i < array.length(); i++) {
                    JSONObject obj = array.getJSONObject(i);
                    data.sessions.add(new FocusSessionEntity(
                            obj.optString("mode", "Study Session"),
                            obj.optInt("durationMinutes", 25),
                            obj.optLong("timestamp", System.currentTimeMillis()),
                            obj.optBoolean("isCompleted", true)
                    ));
                }
            }

            // Alarms
            if (root.has("alarms")) {
                JSONArray array = root.getJSONArray("alarms");
                for (int i = 0; i < array.length(); i++) {
                    JSONObject obj = array.getJSONObject(i);
                    data.alarms.add(new AlarmEntity(
                            obj.optString("title", "Alarm"),
                            obj.optInt("hour", 7),
                            obj.optInt("minute", 30),
                            obj.optBoolean("isEnabled", true),
                            obj.optString("repeatSchedule", "Weekdays"),
                            obj.optLong("createdAt", System.currentTimeMillis())
                    ));
                }
            }

        } catch (JSONException e) {
            e.printStackTrace();
        }
        return data;
    }

    public static String exportTasksToJson(List<TaskEntity> tasks) {
        return exportFullBackupToJson(tasks, null, null, null, null, null);
    }

    public static List<TaskEntity> parseJsonToTasks(String jsonStr) {
        return parseFullBackupJson(jsonStr).tasks;
    }
}
