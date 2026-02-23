package com.xunmeng.pinduoduo.album.plugin.support.thread;

import android.os.Build;
import android.os.Looper;
import com.xunmeng.effect_core_api.a.b;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class EHandlerThread {

    /* renamed from: a  reason: collision with root package name */
    private b f6274a;

    public Looper getLooper() {
        return this.f6274a.e();
    }

    public void interrupt() {
        this.f6274a.k();
    }

    public boolean isAlive() {
        return this.f6274a.m();
    }

    public boolean quit() {
        return this.f6274a.f();
    }

    public boolean quitSafely() {
        if (Build.VERSION.SDK_INT >= 18) {
            return this.f6274a.g();
        }
        return quit();
    }

    public void run() {
        this.f6274a.run();
    }

    public void start() {
        this.f6274a.h();
    }

    public EHandlerThread(String str) {
        this.f6274a = new b(str, 10);
    }

    public EHandlerThread(String str, int i) {
        this.f6274a = new b(str, i);
    }
}
