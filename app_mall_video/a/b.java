package com.xunmeng.pinduoduo.app_mall_video.a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.SeekBar;
import com.xunmeng.pinduoduo.aop_defensor.l;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends a {
    @Override // com.xunmeng.pinduoduo.app_mall_video.a.a
    void n(Context context) {
        this.b = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c06e3, (ViewGroup) null);
        if (this.b != null) {
            this.c = (SeekBar) this.b.findViewById(R.id.pdd_res_0x7f0914b4);
        }
        if (this.c != null) {
            this.c.setProgress(0);
            this.c.setMax(1000);
            this.c.setEnabled(false);
            this.c.setPadding(0, 0, 0, 0);
        }
        if (this.b != null) {
            l.T(this.b, 8);
        }
    }

    public b(Context context) {
        super(context);
    }
}
