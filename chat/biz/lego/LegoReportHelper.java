package com.xunmeng.pinduoduo.chat.biz.lego;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class LegoReportHelper {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class LegoRecord {
        private String name;
        private String scene;
        private long startTime = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
        private long value;

        public long getDiffTime(long j) {
            return j - this.startTime;
        }

        public String toString() {
            return "LegoRecord{name='" + this.name + "', scene='" + this.scene + "', value=" + this.value + '}';
        }

        public LegoRecord(String str, String str2) {
            this.name = str2;
            this.scene = str;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setScene(String str) {
            this.scene = str;
        }

        public void setStartTime(long j) {
            this.startTime = j;
        }

        public void setValue(long j) {
            this.value = j;
        }

        public String getName() {
            return this.name;
        }

        public String getScene() {
            return this.scene;
        }

        public long getStartTime() {
            return this.startTime;
        }

        public long getValue() {
            return this.value;
        }
    }

    public static void a(LegoRecord legoRecord) {
        if (legoRecord == null || !com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_lego_cmtv_report_switch_5220", true)) {
            return;
        }
        PLog.logI("PDD.LegoReportHelper", legoRecord.toString(), "0");
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "name", legoRecord.name);
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, legoRecord.scene, Long.valueOf(legoRecord.getValue()));
        PLog.logI("PDD.LegoReportHelper", "value:" + legoRecord.getValue(), "0");
        com.aimi.android.common.cmt.a.a().E(10459L, new HashMap(1), hashMap, hashMap2);
    }
}
