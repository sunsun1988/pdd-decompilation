package com.xunmeng.pinduoduo.effect_plgx.download;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface Caller<Response> {
    void cancel();

    void pause();

    void resume();

    String start(Callback<Response> callback);
}
