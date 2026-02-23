package com.xunmeng.pinduoduo.shake.e;

import android.util.Pair;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.shake.activity.ShakeActivity;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    private List<b> c = Collections.synchronizedList(new LinkedList());
    private int d = 0;

    public Pair<Boolean, String> a(ShakeActivity shakeActivity) {
        this.d = 0;
        if (shakeActivity != null) {
            return b(shakeActivity);
        }
        return new Pair<>(false, "entity is null");
    }

    private void e(b bVar) {
        this.c.add(bVar);
    }

    public Pair<Boolean, String> b(ShakeActivity shakeActivity) {
        if (this.d >= l.u(this.c)) {
            return new Pair<>(true, null);
        }
        this.d++;
        return ((b) l.y(this.c, this.d)).a(shakeActivity, this);
    }

    public c() {
        e(new a());
        e(new d());
    }
}
