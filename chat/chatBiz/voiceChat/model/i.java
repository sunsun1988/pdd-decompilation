package com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class i {
    public long b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public boolean k;
    public boolean m;
    public boolean n;

    /* renamed from: a  reason: collision with root package name */
    public int f10654a = -1;
    public int l = 1;
    public int o = 1;
    public boolean p = false;
    public int q = 1;
    public int r = 0;
    private List<String> w = new ArrayList();

    public void s() {
        PLog.logI("chat_voice_android_VoiceCallContext", "clear", "0");
        this.f10654a = -1;
        this.k = false;
        this.l = 1;
        this.b = 0L;
        this.q = 1;
        this.o = 1;
        this.m = false;
        this.n = false;
        this.p = false;
        this.i = com.pushsdk.a.d;
        this.h = com.pushsdk.a.d;
        this.f = com.pushsdk.a.d;
        this.g = com.pushsdk.a.d;
        this.w.clear();
    }

    public boolean t() {
        int i = this.r;
        if (i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    public boolean u() {
        if (t() && this.q == 2) {
            return true;
        }
        return false;
    }

    public void v(String str) {
        if (!TextUtils.isEmpty(str) && !this.w.contains(str)) {
            this.w.add(str);
        }
    }
}
