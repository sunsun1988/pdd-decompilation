package com.xunmeng.pinduoduo.web.parallelrequesthtml;

import android.os.SystemClock;
import java.io.InputStream;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.v;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class f {
    private Runnable H;

    /* renamed from: a  reason: collision with root package name */
    public String f26081a;
    public v b;
    public int c;
    public volatile InputStream d;
    public volatile CountDownLatch e;
    public volatile CountDownLatch f;
    public JSONObject g;
    private int y;
    private String z;
    private final AtomicBoolean A = new AtomicBoolean(false);
    private final AtomicBoolean B = new AtomicBoolean(false);
    private final AtomicBoolean C = new AtomicBoolean(false);
    private final AtomicInteger D = new AtomicInteger(0);
    private final AtomicBoolean E = new AtomicBoolean(false);
    private final AtomicBoolean G = new AtomicBoolean(false);
    private long F = SystemClock.elapsedRealtime();

    public f(final int i, String str) {
        this.y = i;
        this.z = str;
        this.H = new Runnable(i) { // from class: com.xunmeng.pinduoduo.web.parallelrequesthtml.g

            /* renamed from: a  reason: collision with root package name */
            private final int f26082a;

            @Override // java.lang.Runnable
            public void run() {
                a.a().j(Integer.valueOf(this.f26082a), true);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26082a = i;
            }
        };
    }

    public AtomicBoolean h() {
        return this.B;
    }

    public AtomicBoolean i() {
        return this.G;
    }

    public Runnable j() {
        return this.H;
    }

    public String k() {
        return this.z;
    }

    public v l() {
        return this.b;
    }

    public int m() {
        return this.c;
    }

    public InputStream n() {
        return this.d;
    }

    public int o() {
        return this.y;
    }

    public AtomicInteger p() {
        return this.D;
    }

    public AtomicBoolean q() {
        return this.E;
    }

    public CountDownLatch r() {
        return this.e;
    }

    public CountDownLatch s() {
        return this.f;
    }

    public AtomicBoolean t() {
        return this.C;
    }

    public String u() {
        return this.f26081a;
    }

    public AtomicBoolean v() {
        return this.A;
    }

    public JSONObject w() {
        return this.g;
    }
}
