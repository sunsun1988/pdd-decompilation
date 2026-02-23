package com.xunmeng.pinduoduo.qrcode.api;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public int f19671a;
    public String b;
    private int f;

    public static String e(d dVar) {
        if (dVar == null) {
            return "null";
        }
        int i = dVar.f19671a;
        if (i != -1) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            return "unknown";
                        }
                        return "checksum_error";
                    }
                    return "format_error";
                }
                return "not_found_error";
            }
            return "success";
        }
        return "failure";
    }

    public boolean c() {
        if (this.f19671a == 0) {
            return true;
        }
        return false;
    }

    public d(int i, String str, int i2) {
        this.f19671a = i;
        this.b = str;
        this.f = i2;
    }

    public int d() {
        if (c()) {
            return this.f;
        }
        return -1;
    }
}
