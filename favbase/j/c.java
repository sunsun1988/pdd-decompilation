package com.xunmeng.pinduoduo.favbase.j;

import android.support.v7.widget.RecyclerView;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.favbase.entity.b;
import com.xunmeng.pinduoduo.favbase.n.z;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c extends RecyclerView.ViewHolder implements View.OnClickListener {
    private final TextView c;
    private final TextView d;
    private IconSVGView e;
    private final LinearLayout f;
    private final float g;
    private final float h;

    public static c a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new c(layoutInflater.inflate(R.layout.pdd_res_0x7f0c01f9, viewGroup, false));
    }

    public void b(b.a aVar) {
        float f = this.g;
        if (aVar.f15057a != null) {
            String str = aVar.f15057a.c;
            if (!TextUtils.isEmpty(str)) {
                f -= this.d.getPaint().measureText(str);
                l.O(this.d, str);
            }
            TextPaint paint = this.c.getPaint();
            float measureText = f - paint.measureText(" (...)");
            StringBuilder sb = new StringBuilder();
            String str2 = aVar.f15057a.f15058a;
            if (!TextUtils.isEmpty(str2)) {
                sb.append(str2);
                measureText -= paint.measureText(str2);
            }
            String str3 = aVar.f15057a.b;
            if (str3 != null && l.m(str3) != 0) {
                if (paint.measureText(str3) <= measureText) {
                    sb.append(" (");
                    sb.append(str3);
                    sb.append(")");
                } else {
                    String a2 = z.a(paint, str3, measureText);
                    if (!l.R(com.pushsdk.a.d, a2)) {
                        sb.append(" (");
                        sb.append(a2);
                        sb.append("...)");
                    }
                }
            }
            l.O(this.c, sb.toString());
        }
        this.f.removeAllViews();
        List<b.a.C0641a> list = aVar.b;
        if (list != null && !list.isEmpty()) {
            int u = l.u(list);
            for (int i = 0; i < u; i++) {
                b.a.C0641a c0641a = (b.a.C0641a) l.y(list, i);
                TextView textView = new TextView(this.f.getContext());
                textView.setTextColor(-6513508);
                textView.setTextSize(1, 13.0f);
                textView.setPadding(0, com.xunmeng.pinduoduo.favbase.f.a.i, 0, com.xunmeng.pinduoduo.favbase.f.a.i);
                StringBuilder sb2 = new StringBuilder();
                String str4 = c0641a.f15058a;
                if (!TextUtils.isEmpty(str4)) {
                    sb2.append(str4);
                }
                String str5 = c0641a.b;
                if (str5 != null && l.m(str5) != 0) {
                    sb2.append(" (");
                    sb2.append(str5);
                    sb2.append(")");
                }
                l.O(textView, sb2.toString());
                textView.setIncludeFontPadding(false);
                textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                this.f.addView(textView);
            }
            return;
        }
        this.f.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String string;
        int i;
        int visibility = this.f.getVisibility();
        IconSVGView iconSVGView = this.e;
        if (visibility == 0) {
            string = ImString.getString((int) R.string.app_favorite_arrow_down);
        } else {
            string = ImString.getString((int) R.string.app_favorite_arrow_up);
        }
        iconSVGView.setSVG(string, this.h, "#4D000000");
        LinearLayout linearLayout = this.f;
        if (visibility == 0) {
            i = 8;
        } else {
            i = 0;
        }
        linearLayout.setVisibility(i);
    }

    public c(View view) {
        super(view);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0904e3);
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(this);
        }
        this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f091278);
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f091276);
        this.e = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f091274);
        this.f = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f091275);
        this.g = ScreenUtil.getDisplayWidth(view.getContext()) - com.xunmeng.pinduoduo.favbase.f.a.K;
        this.h = com.xunmeng.pinduoduo.favbase.f.a.n;
    }
}
