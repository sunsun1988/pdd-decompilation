package com.xunmeng.pinduoduo.minos.v2.updater;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class TaskResult {
    @SerializedName("task_id")
    private String taskId;
    @SerializedName("task_result")
    private float taskResult;

    public TaskResult(String str, float f) {
        this.taskId = str;
        this.taskResult = f;
    }
}
