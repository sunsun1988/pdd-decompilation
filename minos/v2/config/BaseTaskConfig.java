package com.xunmeng.pinduoduo.minos.v2.config;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.pushsdk.a;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class BaseTaskConfig {
    private JSONObject paramObject;
    @SerializedName("task_id")
    protected String taskId = a.d;
    @SerializedName("task_name")
    protected String taskName = a.d;
    @SerializedName("task_exp")
    protected String taskExp = a.d;
    @SerializedName("param")
    protected Map<String, Object> paramMap = new HashMap();
    @SerializedName("schedule")
    protected Schedule schedule = new Schedule();
    @SerializedName("exe_control")
    protected ExecControl execControl = new ExecControl();

    public abstract long getReportId();

    public JSONObject getParam() {
        if (this.paramObject == null) {
            try {
                this.paramObject = new JSONObject(this.paramMap);
            } catch (Exception unused) {
                this.paramObject = new JSONObject();
                Logger.logI(a.d, "\u0005\u000740S\u0005\u0007%s", "0", this.taskId);
            }
        }
        return this.paramObject;
    }

    public boolean isTaskExpOpen() {
        if (!TextUtils.isEmpty(this.taskExp) && !com.aimi.android.common.build.a.f883a) {
            return TextUtils.equals("true", AbTest.instance().getExpValue(this.taskExp, "false"));
        }
        return true;
    }

    public void setTaskId(String str) {
        this.taskId = str;
    }

    public void setTaskName(String str) {
        this.taskName = str;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class ExecControl {
        @SerializedName("times")
        private long times = 20;
        @SerializedName("thread")
        private String thread = "compute";
        @SerializedName("mean_algorithm")
        private String meanAlgorithm = "second_half_mean";

        public String getMeanAlgorithm() {
            return this.meanAlgorithm;
        }

        public String getThread() {
            return this.thread;
        }

        public long getTimes() {
            return this.times;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class Schedule {
        @SerializedName("times")
        private int times = 20;
        @SerializedName("interval")
        private int interval = -1;
        @SerializedName("mean_algorithm")
        private String meanAlgorithm = "trim_mean";

        public int getInterval() {
            return this.interval;
        }

        public String getMeanAlgorithm() {
            return this.meanAlgorithm;
        }

        public int getTimes() {
            return this.times;
        }
    }

    public ExecControl getExecControl() {
        return this.execControl;
    }

    public Schedule getSchedule() {
        return this.schedule;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public String getTaskName() {
        return this.taskName;
    }
}
