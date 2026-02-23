package com.xunmeng.pinduoduo.adapter_sdk;

import android.os.Looper;
import android.os.Message;
import com.xunmeng.pinduoduo.threadpool.PddHandler;

/* loaded from: classes3.dex */
public class BotPddHandler {
    private PddHandler impl;

    public Looper getLooper() {
        return this.impl.getLooper();
    }

    public boolean hasMessages(int i) {
        return this.impl.hasMessages(i);
    }

    public boolean hasMessages(int i, Object obj) {
        return this.impl.hasMessages(i, obj);
    }

    public Message obtainMessage(String str) {
        return this.impl.obtainMessage(str);
    }

    public Message obtainMessage(String str, int i) {
        return this.impl.obtainMessage(str, i);
    }

    public Message obtainMessage(String str, int i, int i2, int i3) {
        return this.impl.obtainMessage(str, i, i2, i3);
    }

    public Message obtainMessage(String str, int i, int i2, int i3, Object obj) {
        return this.impl.obtainMessage(str, i, i2, i3, obj);
    }

    public Message obtainMessage(String str, int i, Object obj) {
        return this.impl.obtainMessage(str, i, obj);
    }

    public Message obtainMessage(String str, Runnable runnable) {
        return this.impl.obtainMessage(str, runnable);
    }

    public boolean post(String str, Runnable runnable) {
        return this.impl.post(str, runnable);
    }

    public boolean post(String str, String str2, Runnable runnable) {
        return this.impl.post(str, str2, runnable);
    }

    public boolean postAtFrontOfQueue(String str, Runnable runnable) {
        return this.impl.postAtFrontOfQueue(str, runnable);
    }

    public boolean postAtTime(String str, Runnable runnable, long j) {
        return this.impl.postAtTime(str, runnable, j);
    }

    public boolean postAtTime(String str, Runnable runnable, Object obj, long j) {
        return this.impl.postAtTime(str, runnable, obj, j);
    }

    public boolean postDelayed(String str, Runnable runnable, long j) {
        return this.impl.postDelayed(str, runnable, j);
    }

    public boolean postDelayed(String str, Runnable runnable, Object obj, long j) {
        return this.impl.postDelayed(str, runnable, obj, j);
    }

    public boolean postDelayed(String str, String str2, Runnable runnable, long j) {
        return this.impl.postDelayed(str, str2, runnable, j);
    }

    public void removeCallbacks(Runnable runnable) {
        this.impl.removeCallbacks(runnable);
    }

    public void removeCallbacks(Runnable runnable, Object obj) {
        this.impl.removeCallbacks(runnable, obj);
    }

    public void removeCallbacksAndMessages(Object obj) {
        this.impl.removeCallbacksAndMessages(obj);
    }

    public void removeMessages(int i) {
        this.impl.removeMessages(i);
    }

    public void removeMessages(int i, Object obj) {
        this.impl.removeMessages(i, obj);
    }

    public boolean sendEmptyMessage(String str, int i) {
        return this.impl.sendEmptyMessage(str, i);
    }

    public boolean sendEmptyMessageAtTime(String str, int i, long j) {
        return this.impl.sendEmptyMessageAtTime(str, i, j);
    }

    public boolean sendEmptyMessageDelayed(String str, int i, long j) {
        return this.impl.sendEmptyMessageDelayed(str, i, j);
    }

    public boolean sendMessage(String str, Message message) {
        return this.impl.sendMessage(str, message);
    }

    public boolean sendMessageAtFrontOfQueue(String str, Message message) {
        return this.impl.sendMessageAtFrontOfQueue(str, message);
    }

    public boolean sendMessageAtTime(String str, Message message, long j) {
        return this.impl.sendMessageAtTime(str, message, j);
    }

    public boolean sendMessageDelayed(String str, Message message, long j) {
        return this.impl.sendMessageDelayed(str, message, j);
    }

    public BotPddHandler(PddHandler pddHandler) {
        this.impl = pddHandler;
    }
}
