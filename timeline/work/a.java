package com.xunmeng.pinduoduo.timeline.work;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public final class a {
    public static String a(int i) {
        if (i == 1) {
            return "ENQUEUED";
        }
        if (i == 4) {
            return "FAILED";
        }
        if (i == 5) {
            return "BLOCKED";
        }
        if (i == 2) {
            return "RUNNING";
        }
        if (i == 3) {
            return "SUCCEEDED";
        }
        return "CANCELLED";
    }
}
