package com.xunmeng.pinduoduo.apm.message;

import com.android.efix.d;
import com.android.efix.e;
import com.google.gson.annotations.SerializedName;
import java.lang.Thread;
import java.util.LinkedList;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class MsgStackTrace {
    public static com.android.efix.a efixTag;
    @SerializedName("nativePollOnce")
    private final boolean nativePollOnce;
    @SerializedName("native_stack")
    private String nativeStack;
    @SerializedName("on_caton_happened")
    private boolean onCatonHappened;
    @SerializedName("stack")
    private final String stackTrace;
    @SerializedName("state")
    private final String state;
    @SerializedName("timestamps")
    private final LinkedList<StartAndEndTime> timestamps;

    static String getState(Thread.State state) {
        e c = d.c(new Object[]{state}, null, efixTag, true, 3235);
        if (c.f1422a) {
            return (String) c.b;
        }
        switch (AnonymousClass1.f6687a[state.ordinal()]) {
            case 1:
                return "new";
            case 2:
                return "runnable";
            case 3:
                return "blocked";
            case 4:
                return "waiting";
            case 5:
                return "timed_waiting";
            case 6:
                return "terminated";
            default:
                return "unknown";
        }
    }

    public void addStackTraceTimestamp(long j, long j2) {
        if (d.c(new Object[]{new Long(j), new Long(j2)}, this, efixTag, false, 3232).f1422a) {
            return;
        }
        this.timestamps.add(new StartAndEndTime(j, j2));
    }

    public String toString() {
        e c = d.c(new Object[0], this, efixTag, false, 3238);
        if (c.f1422a) {
            return (String) c.b;
        }
        return "state:" + this.state + "\ttimestamps:" + this.timestamps + "\n" + this.stackTrace;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.apm.message.MsgStackTrace$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6687a;

        static {
            int[] iArr = new int[Thread.State.values().length];
            f6687a = iArr;
            try {
                iArr[Thread.State.NEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6687a[Thread.State.RUNNABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6687a[Thread.State.BLOCKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6687a[Thread.State.WAITING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6687a[Thread.State.TIMED_WAITING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6687a[Thread.State.TERMINATED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public MsgStackTrace(String str, Thread.State state, long j, long j2, boolean z) {
        this.stackTrace = str;
        this.nativePollOnce = z;
        this.state = getState(state);
        LinkedList<StartAndEndTime> linkedList = new LinkedList<>();
        this.timestamps = linkedList;
        linkedList.add(new StartAndEndTime(j, j2));
    }

    public String getNativeStack() {
        return this.nativeStack;
    }

    public String getStackTrace() {
        return this.stackTrace;
    }

    public LinkedList<StartAndEndTime> getTimestamps() {
        return this.timestamps;
    }

    public boolean isNativePollOnce() {
        return this.nativePollOnce;
    }

    public boolean isOnCatonHappened() {
        return this.onCatonHappened;
    }

    public void setNativeStack(String str) {
        this.nativeStack = str;
    }

    public void setOnCatonHappened(boolean z) {
        this.onCatonHappened = z;
    }
}
