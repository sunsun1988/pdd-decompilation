package com.xunmeng.pinduoduo.search.c;

import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    private final int[] d;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final c f20107a = new c();
    }

    private c() {
        this.d = new int[]{10, 3};
        b();
    }

    public void b() {
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("search.coupon_condition", "[10,3]");
        if (!TextUtils.isEmpty(y)) {
            try {
                List fromJson2List = JSONFormatUtils.fromJson2List(y, Integer.TYPE);
                int min = Math.min(fromJson2List.size(), this.d.length);
                for (int i = 0; i < min; i++) {
                    this.d[i] = ((Integer) fromJson2List.get(i)).intValue();
                }
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
                int[] iArr = this.d;
                iArr[0] = 10;
                iArr[1] = 3;
            }
        }
    }

    public static c a() {
        return a.f20107a;
    }

    public int[] c() {
        return this.d;
    }
}
