package com.xunmeng.pinduoduo.timeline.d;

import com.xunmeng.pinduoduo.social.common.util.ci;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private static final boolean d = ci.ay();
    private static final boolean e = ci.az();
    private static final boolean f = ci.aR();
    private static final boolean g = ci.aT();

    public static boolean c(int i) {
        if (105 == i || 109 == i || 119 == i || 123 == i || 116 == i || 127 == i || 128 == i || 126 == i || 416 == i || 417 == i) {
            return true;
        }
        return (f && 1 == i) || 135 == i || 603 == i || 418 == i;
    }

    private static boolean h(int i) {
        return 1 == i;
    }

    public static boolean b(int i) {
        if (i != 503 && i != 504 && i != 505 && i != 506 && i != 507 && i != 508 && (!g || i != 509)) {
            return false;
        }
        return true;
    }

    public static boolean a(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        if (h(i) && !f) {
            z = true;
        } else {
            z = false;
        }
        if (d && 504 == i) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (e && 604 == i) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z || z2 || z3 || 101 == i || 102 == i || 107 == i || 108 == i || 111 == i || 129 == i || 137 == i || 201 == i || 301 == i || 305 == i || 401 == i || 403 == i || 414 == i || 501 == i || 502 == i || 503 == i || 601 == i || 140 == i || 505 == i || 138 == i || 139 == i || 506 == i || 507 == i || 508 == i) {
            return true;
        }
        if (g && 509 == i) {
            return true;
        }
        return false;
    }
}
