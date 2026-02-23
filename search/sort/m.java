package com.xunmeng.pinduoduo.search.sort;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.IconTag;
import com.xunmeng.pinduoduo.search.entity.a.a;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class m {
    private final View d;
    private final TextView e;
    private final ImageView f;
    private final TextView g;
    private final ImageView h;
    private final TextView i;
    private final int j;

    private int k(a.C0826a c0826a, ImageView imageView, TextView textView) {
        if (imageView == null || textView == null) {
            return 0;
        }
        IconTag a2 = c0826a.a();
        int a3 = a2 != null ? 0 + com.xunmeng.pinduoduo.search.s.i.a(a2, imageView, com.xunmeng.pinduoduo.search.d.b.p) + com.xunmeng.pinduoduo.search.d.b.d : 0;
        com.xunmeng.pinduoduo.search.entity.m b = c0826a.b();
        if (b != null) {
            String c = b.c();
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, c);
            textView.setTextColor(com.xunmeng.pinduoduo.util.r.b(b.a(), -10987173));
            return (int) (a3 + textView.getPaint().measureText(c) + com.xunmeng.pinduoduo.search.d.b.p);
        }
        return a3;
    }

    public void a(int i) {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.d, i);
    }

    public boolean b() {
        if (this.d.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public m(View view) {
        this.d = view;
        this.e = (TextView) view.findViewById(R.id.tv_title);
        this.f = (ImageView) view.findViewById(R.id.pdd_res_0x7f090ad7);
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f091bbf);
        this.h = (ImageView) view.findViewById(R.id.pdd_res_0x7f090ad8);
        this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f091bc0);
        this.j = ScreenUtil.getDisplayWidth(view.getContext());
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(com.xunmeng.pinduoduo.search.entity.a.a r9) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.search.sort.m.c(com.xunmeng.pinduoduo.search.entity.a.a):boolean");
    }
}
