package com.xunmeng.pinduoduo.process_stats;

import com.xunmeng.core.log.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class TaskRecord {
    private static final String TAG = "PowerIpc.TaskRecord";
    final long count;
    final String name;
    final int times;

    public TaskRecord(String str, long j) {
        this(str, j, 0);
    }

    public static TaskRecord fromJson(JSONObject jSONObject) {
        try {
            return new TaskRecord(jSONObject.getString("name"), jSONObject.getLong("count"), jSONObject.getInt("times"));
        } catch (JSONException unused) {
            Logger.logE(TAG, "parse json failed: " + jSONObject, "0");
            return null;
        }
    }

    public String toString() {
        return "{name='" + this.name + "', count=" + this.count + ", times=" + this.times + '}';
    }

    public TaskRecord(String str, long j, int i) {
        this.name = str;
        this.count = j;
        this.times = i;
    }

    public long getCount() {
        return this.count;
    }

    public String getName() {
        return this.name;
    }

    public int getTimes() {
        return this.times;
    }
}
