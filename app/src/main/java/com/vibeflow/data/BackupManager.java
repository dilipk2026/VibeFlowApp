package com.vibeflow.data;

import com.vibeflow.data.entity.TaskEntity;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;

public class BackupManager {

    public static String exportTasksToJson(List<TaskEntity> tasks) {
        JSONArray array = new JSONArray();
        if (tasks != null) {
            for (TaskEntity task : tasks) {
                JSONObject obj = new JSONObject();
                try {
                    obj.put("title", task.title);
                    obj.put("description", task.description);
                    obj.put("priority", task.priority);
                    obj.put("isCompleted", task.isCompleted);
                    obj.put("dueDate", task.dueDate);
                    obj.put("createdAt", task.createdAt);
                    array.put(obj);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
        return array.toString();
    }

    public static List<TaskEntity> parseJsonToTasks(String jsonStr) {
        List<TaskEntity> list = new ArrayList<>();
        try {
            JSONArray array = new JSONArray(jsonStr);
            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);
                String title = obj.optString("title", "Imported Task");
                String desc = obj.optString("description", "");
                int priority = obj.optInt("priority", 1);
                long dueDate = obj.optLong("dueDate", System.currentTimeMillis());
                long createdAt = obj.optLong("createdAt", System.currentTimeMillis());

                TaskEntity task = new TaskEntity(title, desc, priority, dueDate, createdAt);
                task.isCompleted = obj.optBoolean("isCompleted", false);
                list.add(task);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return list;
    }
}