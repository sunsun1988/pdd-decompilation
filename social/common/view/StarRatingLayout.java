package com.xunmeng.pinduoduo.social.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class StarRatingLayout extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    IconSVGView[] f22170a;
    private int b;
    private int c;

    public void setRating(int i) {
        int i2;
        if (i >= 0 && i <= 5) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000751N\u0005\u0007%s", "0", Integer.valueOf(i));
            int i3 = 0;
            while (true) {
                IconSVGView[] iconSVGViewArr = this.f22170a;
                if (i3 < iconSVGViewArr.length) {
                    iconSVGViewArr[i3].setVisibility(0);
                    IconSVGView iconSVGView = this.f22170a[i3];
                    if (i3 < i) {
                        i2 = this.b;
                    } else {
                        i2 = this.c;
                    }
                    iconSVGView.setTextColor(i2);
                    i3++;
                } else {
                    return;
                }
            }
        }
    }

    public StarRatingLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = -2085340;
        this.c = -2039584;
        d(context);
    }

    public StarRatingLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = -2085340;
        this.c = -2039584;
        d(context);
    }

    private void d(Context context) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0560, (ViewGroup) this, false);
        this.f22170a = new IconSVGView[]{(IconSVGView) inflate.findViewById(R.id.pdd_res_0x7f090660), (IconSVGView) inflate.findViewById(R.id.pdd_res_0x7f0907bd), (IconSVGView) inflate.findViewById(R.id.pdd_res_0x7f091643), (IconSVGView) inflate.findViewById(R.id.pdd_res_0x7f0914de), (IconSVGView) inflate.findViewById(R.id.pdd_res_0x7f09066d)};
        addView(inflate);
    }

    public void setHighLightColor(int i) {
        this.b = i;
    }

    public void setNormalColor(int i) {
        this.c = i;
    }
}
