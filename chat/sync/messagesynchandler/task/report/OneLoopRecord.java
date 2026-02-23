package com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.report;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class OneLoopRecord {
    private List<OneSeqTypeCost> list = new CopyOnWriteArrayList();
    private long remoteRequestEnd;
    private long remoteRequestStart;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class OneSeqTypeCost {
        private long messageNum;
        private int seqType;
        private long timeCost;

        public void setMessageNum(int i) {
            this.messageNum = i;
        }

        public String toString() {
            return "OneSeqTypeCost{seqType=" + this.seqType + ", timeCost=" + this.timeCost + ", messageNum=" + this.messageNum + '}';
        }

        public void setSeqType(int i) {
            this.seqType = i;
        }

        public void setTimeCost(long j) {
            this.timeCost = j;
        }

        public long getMessageNum() {
            return this.messageNum;
        }

        public int getSeqType() {
            return this.seqType;
        }

        public long getTimeCost() {
            return this.timeCost;
        }
    }

    public long getRemoteRequestTime() {
        return this.remoteRequestEnd - this.remoteRequestStart;
    }

    public String toString() {
        return "OneLoopRecord{remoteRequestStart=" + this.remoteRequestStart + ", remoteRequestEnd=" + this.remoteRequestEnd + ", list=" + this.list + '}';
    }

    public void setList(List<OneSeqTypeCost> list) {
        this.list = list;
    }

    public void setRemoteRequestEnd(long j) {
        this.remoteRequestEnd = j;
    }

    public void setRemoteRequestStart(long j) {
        this.remoteRequestStart = j;
    }

    public List<OneSeqTypeCost> getList() {
        return this.list;
    }
}
