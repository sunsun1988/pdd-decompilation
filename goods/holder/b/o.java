package com.xunmeng.pinduoduo.goods.holder.b;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.entity.RulerTag;
import com.xunmeng.pinduoduo.goods.util.ay;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    public View f15937a;
    public TextView b;
    private TextView g;
    private ImageView h;
    private RulerTag i;
    private Context j;

    public static List<RulerTag> f(LinearLayout linearLayout, List<RulerTag> list, Context context, LayoutInflater layoutInflater, com.xunmeng.pinduoduo.goods.model.m mVar, int i) {
        boolean z;
        o oVar;
        if (linearLayout != null && context != null && layoutInflater != null && mVar != null) {
            ArrayList arrayList = new ArrayList();
            CollectionUtils.removeNull(list);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            int i2 = 0;
            while (V.hasNext()) {
                RulerTag rulerTag = (RulerTag) V.next();
                int i3 = i2 + 1;
                View childAt = linearLayout.getChildAt(i2);
                if (childAt == null) {
                    View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c07d3, (ViewGroup) null, false);
                    oVar = new o(context, inflate);
                    inflate.setTag(oVar);
                } else {
                    oVar = (o) childAt.getTag();
                }
                oVar.k(rulerTag, mVar);
                arrayList.add(oVar);
                i2 = i3;
            }
            linearLayout.removeAllViewsInLayout();
            ArrayList arrayList2 = new ArrayList();
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
            int i4 = 0;
            while (true) {
                if (!V2.hasNext()) {
                    break;
                }
                o oVar2 = (o) V2.next();
                if (i4 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                int d = oVar2.d(z) + i4;
                if (d < i) {
                    linearLayout.addView(oVar2.f15937a);
                    arrayList2.add(oVar2.i);
                    i4 = d;
                } else {
                    String charSequence = TextUtils.ellipsize(oVar2.c(), oVar2.b.getPaint(), oVar2.e(z, i - i4), TextUtils.TruncateAt.END).toString();
                    if (!TextUtils.isEmpty(charSequence)) {
                        com.xunmeng.pinduoduo.aop_defensor.l.O(oVar2.b, charSequence);
                        linearLayout.addView(oVar2.f15937a);
                        arrayList2.add(oVar2.i);
                    }
                }
            }
            n(linearLayout);
            return arrayList2;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Dd", "0");
        return Collections.emptyList();
    }

    private void k(RulerTag rulerTag, com.xunmeng.pinduoduo.goods.model.m mVar) {
        if (rulerTag != null && mVar != null) {
            this.i = rulerTag;
            if (!TextUtils.isEmpty(rulerTag.getIcon())) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.h, 0);
                GlideUtils.with(this.j).load(rulerTag.getIcon()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).override(CommandConfig.VIDEO_DUMP, CommandConfig.VIDEO_DUMP).build().into(this.h);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.h, 8);
            }
            String text = rulerTag.getText();
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, text);
            this.g.setVisibility(0);
            if (!TextUtils.isEmpty(text)) {
                ay.j(this.f15937a, text);
                return;
            }
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073CF", "0");
    }

    private int l() {
        RulerTag rulerTag = this.i;
        if (rulerTag != null && !TextUtils.isEmpty(rulerTag.getIcon())) {
            return com.xunmeng.android_ui.a.a.o + com.xunmeng.android_ui.a.a.f;
        }
        return 0;
    }

    private float m() {
        return com.xunmeng.pinduoduo.util.ak.a(this.g) + this.g.getPaddingLeft() + this.g.getPaddingRight();
    }

    public String c() {
        String str;
        RulerTag rulerTag = this.i;
        if (rulerTag != null) {
            str = rulerTag.getText();
        } else {
            str = null;
        }
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public int d(boolean z) {
        float m;
        String str;
        float paddingLeft = this.f15937a.getPaddingLeft() + this.f15937a.getPaddingRight();
        if (z) {
            m = 0.0f;
        } else {
            m = m();
        }
        float l = paddingLeft + m + l();
        TextView textView = this.b;
        RulerTag rulerTag = this.i;
        if (rulerTag != null) {
            str = rulerTag.getText();
        } else {
            str = null;
        }
        return (int) (l + com.xunmeng.pinduoduo.util.ak.b(textView, str) + this.b.getPaddingLeft() + this.b.getPaddingRight());
    }

    public int e(boolean z, int i) {
        float m;
        float paddingLeft = this.f15937a.getPaddingLeft() + this.f15937a.getPaddingRight();
        if (z) {
            m = 0.0f;
        } else {
            m = m();
        }
        return i - ((int) ((((paddingLeft + m) + l()) + this.b.getPaddingLeft()) + this.b.getPaddingRight()));
    }

    private o(Context context, View view) {
        this.j = context;
        this.f15937a = view;
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f09182b);
        this.h = (ImageView) view.findViewById(R.id.pdd_res_0x7f09268c);
        this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f091bdc);
    }

    private static void n(LinearLayout linearLayout) {
        int i;
        if (linearLayout.getChildCount() >= 1) {
            i = 0;
        } else {
            i = 8;
        }
        linearLayout.setVisibility(i);
        View childAt = linearLayout.getChildAt(0);
        if (childAt != null && (childAt.getTag() instanceof o)) {
            ((o) childAt.getTag()).g.setVisibility(8);
        }
    }
}
