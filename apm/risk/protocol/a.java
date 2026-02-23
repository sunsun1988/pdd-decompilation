package com.xunmeng.pinduoduo.apm.risk.protocol;

import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private int m;
    private String n;
    private String o;
    private long p;
    private JSONObject q;

    public String i() {
        int i = this.m;
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 5) {
                        if (i != 6) {
                            return "risk_unknown";
                        }
                        return "risk_binder_transaction_too_large";
                    }
                    return "risk_main_thread_binder_call";
                }
                return "risk_fd_leak";
            }
            return "risk_io_buffer_unreasonable";
        }
        return "risk_main_thread_io";
    }

    public String j() {
        switch (this.m) {
            case 1:
                return "IO in main thread";
            case 2:
                return "IO buffer too small";
            case 3:
                return "IO repeat read/write";
            case 4:
                return "fd not close";
            case 5:
                return "main thread binder timeout";
            case 6:
                return "binder data too large";
            default:
                return "unknown";
        }
    }

    public a(int i) {
        this.m = i;
    }

    public a() {
    }

    public String b() {
        return this.o;
    }

    public long d() {
        return this.p;
    }

    public String f() {
        return this.n;
    }

    public int h() {
        return this.m;
    }

    public JSONObject k() {
        return this.q;
    }

    public void a(String str) {
        this.o = str;
    }

    public void c(long j) {
        this.p = j;
    }

    public void e(String str) {
        this.n = str;
    }

    public void g(int i) {
        this.m = i;
    }

    public void l(JSONObject jSONObject) {
        this.q = jSONObject;
    }
}
