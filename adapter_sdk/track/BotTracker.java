package com.xunmeng.pinduoduo.adapter_sdk.track;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotTracker {
    public static IBotErrorTrack error() {
        return new b();
    }

    public static IBotEventTrack event() {
        return new c();
    }

    public static IBotCMTKV cmtKV() {
        return a.b();
    }
}
