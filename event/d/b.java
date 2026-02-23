package com.xunmeng.pinduoduo.event.d;

import android.text.TextUtils;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.BitSet;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    static BitSet f14637a = new BitSet(TDnsSourceType.kDSourceProxy);
    static BitSet b = new BitSet(TDnsSourceType.kDSourceProxy);

    static {
        for (int i = 97; i <= 122; i++) {
            f14637a.set(i);
        }
        for (int i2 = 65; i2 <= 90; i2++) {
            f14637a.set(i2);
            if (i2 <= 70) {
                b.set(i2);
            }
        }
        for (int i3 = 48; i3 <= 57; i3++) {
            f14637a.set(i3);
            b.set(i3);
        }
        f14637a.set(32);
        f14637a.set(45);
        f14637a.set(95);
        f14637a.set(46);
        f14637a.set(42);
        f14637a.set(43);
        f14637a.set(37);
    }

    public static final boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        char[] p = l.p(str);
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < p.length; i++) {
            if (Character.isWhitespace(l.f(p, i)) || !f14637a.get(l.f(p, i))) {
                return false;
            }
            l.f(p, i);
            if (l.f(p, i) == '%') {
                if (i < p.length - 2 && b.get(l.f(p, i + 1)) && b.get(l.f(p, i + 2))) {
                    z2 = true;
                } else {
                    z = true;
                }
            }
        }
        if (z || !z2) {
            return false;
        }
        return true;
    }
}
