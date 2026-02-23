package com.xunmeng.pinduoduo.timeline.template.b;

import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public int f24903a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    private int j;
    private int k;

    public static b h(String str) {
        return new b(str);
    }

    public int i(boolean z) {
        if (z) {
            return this.k;
        }
        return this.j;
    }

    private b(String str) {
        char c;
        String valueOf = String.valueOf(str);
        int i = l.i(valueOf);
        if (i != -652673754) {
            if (i != 410061738) {
                if (i == 1407468692 && l.R(valueOf, "friend_push_window")) {
                    c = 0;
                }
                c = 65535;
            } else {
                if (l.R(valueOf, "vendor_friend_request_window")) {
                    c = 1;
                }
                c = 65535;
            }
        } else {
            if (l.R(valueOf, "high_friends_rec_window")) {
                c = 2;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    this.f24903a = 647984;
                    this.b = 647986;
                    this.c = 647985;
                    this.f = 2144027;
                    this.e = 2093188;
                    this.j = 2006063;
                    this.k = 2006063;
                    return;
                }
                this.f24903a = 6425600;
                this.b = 6425602;
                this.c = 6425603;
                this.j = 6425601;
                this.k = 6425601;
                this.g = false;
                return;
            }
            this.f24903a = 5627287;
            this.b = 5627365;
            this.c = 5627363;
            this.d = 5627369;
            this.j = 7547894;
            this.k = 7547895;
            this.g = true;
            return;
        }
        this.f24903a = 3472965;
        this.b = 3472968;
        this.c = 3473035;
        this.f = 3473888;
        this.e = 3473034;
        this.j = 3473034;
        this.k = 3473034;
        this.g = true;
    }
}
