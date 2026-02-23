package com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.report;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SyncTSRecord {
    private OneLoopRecord oneLoop;
    private long retryCount;
    private String scene;
    private long sceneTrigger;
    private long startSync;
    private long syncEnd;
    private boolean isEmpty = true;
    private Map<Integer, Integer> seqTypeBatchesMap = new ConcurrentHashMap();

    public long getTotalTime() {
        return this.syncEnd - this.startSync;
    }

    public long getTriggleToSyncTime() {
        return this.startSync - this.sceneTrigger;
    }

    public String toString() {
        return "SyncTSRecord{scene='" + this.scene + "', sceneTrigger=" + this.sceneTrigger + ", startSync=" + this.startSync + ", retryCount=" + this.retryCount + ", syncEnd=" + this.syncEnd + ", seqTypeBatchesMap=" + this.seqTypeBatchesMap + ", oneLoop=" + this.oneLoop + '}';
    }

    public SyncTSRecord(String str, long j) {
        this.scene = str;
        this.sceneTrigger = j;
    }

    public void setEmpty(boolean z) {
        this.isEmpty = z;
    }

    public void setOneLoop(OneLoopRecord oneLoopRecord) {
        this.oneLoop = oneLoopRecord;
    }

    public void setRetryCount(long j) {
        this.retryCount = j;
    }

    public void setStartSync(long j) {
        this.startSync = j;
    }

    public void setSyncEnd(long j) {
        this.syncEnd = j;
    }

    public OneLoopRecord getOneLoop() {
        return this.oneLoop;
    }

    public long getRetryCount() {
        return this.retryCount;
    }

    public String getScene() {
        return this.scene;
    }

    public long getSceneTrigger() {
        return this.sceneTrigger;
    }

    public Map<Integer, Integer> getSeqTypeBatchesMap() {
        return this.seqTypeBatchesMap;
    }

    public boolean isEmpty() {
        return this.isEmpty;
    }
}
