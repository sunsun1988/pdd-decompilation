package com.xunmeng.pinduoduo.minos.v2.updater;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class TaskScore {
    @SerializedName("task_id")
    private String taskId = com.pushsdk.a.d;
    @SerializedName("device_score")
    private int deviceScore = -1;
    @SerializedName("model_score")
    private int modelScore = -1;
    @SerializedName("model_average_result")
    private float modelAverageResult = -1.0f;

    public int getFinalScore() {
        int i = this.deviceScore;
        if (i == -1) {
            return this.modelScore;
        }
        if (Math.abs(i - this.modelScore) > 2) {
            return this.modelScore;
        }
        return this.deviceScore;
    }

    public String toString() {
        return "TaskScore{taskId='" + this.taskId + "', deviceScore=" + this.deviceScore + ", modelScore=" + this.modelScore + '}';
    }

    public int getDeviceScore() {
        return this.deviceScore;
    }

    public float getModelAverageResult() {
        return this.modelAverageResult;
    }

    public int getModelScore() {
        return this.modelScore;
    }

    public String getTaskId() {
        return this.taskId;
    }
}
