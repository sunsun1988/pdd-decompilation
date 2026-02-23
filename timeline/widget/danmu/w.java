package com.xunmeng.pinduoduo.timeline.widget.danmu;

import android.view.LayoutInflater;
import android.view.View;
import com.tencent.mars.xlog.PLog;
import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class w<T> {
    private View[] d;
    private int e = 0;

    public View a(BaseDanMuContainer<T> baseDanMuContainer, LayoutInflater layoutInflater) {
        int i;
        View[] viewArr;
        Object valueOf;
        View[] viewArr2 = this.d;
        int i2 = this.e;
        if (viewArr2[i2] == null) {
            viewArr2[i2] = baseDanMuContainer.createDanMuItemView(layoutInflater);
        }
        View[] viewArr3 = this.d;
        int i3 = this.e;
        View view = viewArr3[i3];
        int length = (i3 + 1) % viewArr3.length;
        this.e = length;
        View view2 = viewArr3[length];
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075qr", "0");
        while (true) {
            if (view2 == null || view2.getParent() == null) {
                break;
            }
            int i4 = this.e;
            if (i4 == i3) {
                b(this.d.length * 2);
                this.e = 0;
                View[] viewArr4 = this.d;
                this.e = 0 + 1;
                viewArr4[0] = view;
                return view;
            }
            View[] viewArr5 = this.d;
            int length2 = (i4 + 1) % viewArr5.length;
            this.e = length2;
            view2 = viewArr5[length2];
        }
        StringBuilder sb = new StringBuilder("[");
        for (View view3 : this.d) {
            if (view3 == null) {
                valueOf = "null";
            } else {
                valueOf = Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(view3));
            }
            sb.append(valueOf);
            sb.append(",");
        }
        sb.append("]");
        PLog.logI("pdd.danmu.ViewReuseCache", "viewCache: " + sb.toString(), "0");
        return view;
    }

    public void b(int i) {
        if (i > 0 && i <= 10000) {
            View[] viewArr = this.d;
            if (viewArr == null) {
                this.d = new View[i];
                return;
            } else if (i <= viewArr.length) {
                return;
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075r1", "0");
                Arrays.fill(this.d, (Object) null);
                this.d = new View[i];
                return;
            }
        }
        throw new IllegalArgumentException();
    }

    public void c() {
        View[] viewArr = this.d;
        if (viewArr != null) {
            Arrays.fill(viewArr, (Object) null);
            this.d = null;
        }
    }

    public w(int i) {
        this.d = new View[i + 2];
    }
}
