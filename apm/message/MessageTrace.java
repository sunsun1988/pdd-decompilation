package com.xunmeng.pinduoduo.apm.message;

import com.android.efix.d;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class MessageTrace {
    public static com.android.efix.a efixTag;
    @SerializedName("callback")
    private String callback;
    @SerializedName("cpu_duration")
    private long cpuDuration = -1;
    @SerializedName("freeze_times")
    private List<StartAndEndTime> freezeTimestamps;
    @SerializedName("is_foreground")
    private boolean isForeground;
    @SerializedName("is_running")
    private boolean isRunning;
    @SerializedName("msg_content")
    private String msgContent;
    @SerializedName("msg_count")
    private int msgCount;
    @SerializedName("msg_id")
    private long msgId;
    @SerializedName("stack_traces")
    private List<MsgStackTrace> msgStackTraces;
    @SerializedName("msg_type")
    private String msgTraceType;
    @SerializedName("process_cpu_usages")
    private List<a> processCpuUsages;
    @SerializedName("target")
    private String target;
    @SerializedName("end_time")
    private long traceEndTime;
    @SerializedName("start_Time")
    private long traceStartTime;
    @SerializedName("msg_duration")
    private long wallDuration;
    @SerializedName("what")
    private int what;
    @SerializedName("when")
    private long when;

    public void update(MessageTraceType messageTraceType, long j) {
        if (d.c(new Object[]{messageTraceType, new Long(j)}, this, efixTag, false, 3245).f1422a) {
            return;
        }
        this.msgId = j;
        this.msgTraceType = messageTraceType.value();
        this.msgContent = null;
        this.msgStackTraces = null;
        this.freezeTimestamps = null;
        this.msgCount = 0;
        this.wallDuration = 0L;
        this.cpuDuration = -1L;
        this.traceStartTime = 0L;
        this.traceEndTime = 0L;
        this.isRunning = false;
        this.when = 0L;
        this.what = 0;
        this.callback = null;
        this.target = null;
        this.isForeground = false;
    }

    public MessageTrace(MessageTraceType messageTraceType, long j) {
        this.msgTraceType = messageTraceType.value();
        this.msgId = j;
    }

    public String getCallback() {
        return this.callback;
    }

    public long getCpuDuration() {
        return this.cpuDuration;
    }

    public List<StartAndEndTime> getFreezeTimestamps() {
        return this.freezeTimestamps;
    }

    public String getMsgContent() {
        return this.msgContent;
    }

    public int getMsgCount() {
        return this.msgCount;
    }

    public long getMsgId() {
        return this.msgId;
    }

    public List<MsgStackTrace> getMsgStackTraces() {
        return this.msgStackTraces;
    }

    public String getMsgTraceType() {
        return this.msgTraceType;
    }

    public List<a> getProcessCpuUsages() {
        return this.processCpuUsages;
    }

    public String getTarget() {
        return this.target;
    }

    public long getTraceEndTime() {
        return this.traceEndTime;
    }

    public long getTraceStartTime() {
        return this.traceStartTime;
    }

    public long getWallDuration() {
        return this.wallDuration;
    }

    public int getWhat() {
        return this.what;
    }

    public long getWhen() {
        return this.when;
    }

    public boolean isForeground() {
        return this.isForeground;
    }

    public boolean isRunning() {
        return this.isRunning;
    }

    public void setCallback(String str) {
        this.callback = str;
    }

    public void setCpuDuration(long j) {
        this.cpuDuration = j;
    }

    public void setForeground(boolean z) {
        this.isForeground = z;
    }

    public void setFreezeTimestamps(List<StartAndEndTime> list) {
        this.freezeTimestamps = list;
    }

    public void setMsgContent(String str) {
        this.msgContent = str;
    }

    public void setMsgCount(int i) {
        this.msgCount = i;
    }

    public void setMsgId(long j) {
        this.msgId = j;
    }

    public void setMsgStackTraces(List<MsgStackTrace> list) {
        this.msgStackTraces = list;
    }

    public void setMsgTraceType(String str) {
        this.msgTraceType = str;
    }

    public void setProcessCpuUsages(List<a> list) {
        this.processCpuUsages = list;
    }

    public void setRunning(boolean z) {
        this.isRunning = z;
    }

    public void setTarget(String str) {
        this.target = str;
    }

    public void setTraceEndTime(long j) {
        this.traceEndTime = j;
    }

    public void setTraceStartTime(long j) {
        this.traceStartTime = j;
    }

    public void setWallDuration(long j) {
        this.wallDuration = j;
    }

    public void setWhat(int i) {
        this.what = i;
    }

    public void setWhen(long j) {
        this.when = j;
    }
}
