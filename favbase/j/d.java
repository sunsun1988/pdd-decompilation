package com.xunmeng.pinduoduo.favbase.j;

import android.support.v7.widget.RecyclerView;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.favbase.entity.b;
import com.xunmeng.pinduoduo.favbase.n.z;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d extends RecyclerView.ViewHolder {
    private final TextView c;
    private final TextView d;
    private final float e;

    public static d a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new d(layoutInflater.inflate(R.layout.pdd_res_0x7f0c01fd, viewGroup, false));
    }

    public void b(b.a aVar) {
        float f = this.e;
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
    }

    public d(View view) {
        super(view);
        this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f091278);
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f091276);
        this.e = ScreenUtil.getDisplayWidth(view.getContext()) - com.xunmeng.pinduoduo.favbase.f.a.F;
    }
}
