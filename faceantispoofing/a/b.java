package com.xunmeng.pinduoduo.faceantispoofing.a;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Arrays;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static final List<String> f14871a = Arrays.asList("#E74880", "#11A03E", "#3527C6", "#F5C22D");
    public final float b;
    public final int c;
    private final List<String> e;

    public List<String> d() {
        List<String> list = this.e;
        if (list == null) {
            return f14871a;
        }
        return list;
    }

    public b(float f, int i, List<String> list) {
        this.b = f;
        if (list != null && !list.isEmpty()) {
            this.e = list;
            this.c = Math.min(i < 1 ? 1 : i, l.u(list));
            return;
        }
        this.e = f14871a;
        this.c = 3;
    }
}
