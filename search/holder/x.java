package com.xunmeng.pinduoduo.search.holder;

import android.support.v7.widget.RecyclerView;
import android.text.Html;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.MyLeadingMarginSpan2;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class x extends RecyclerView.ViewHolder {
    private TextView c;

    public void a(com.xunmeng.pinduoduo.search.entity.b.a aVar) {
        if (aVar != null && (aVar.d() instanceof com.xunmeng.pinduoduo.search.entity.t)) {
            com.xunmeng.pinduoduo.search.entity.t tVar = (com.xunmeng.pinduoduo.search.entity.t) aVar.d();
            StringBuilder sb = new StringBuilder(ImString.get(R.string.search_second_hint_1));
            sb.append("“<font color='#e02E24'>");
            if (tVar != null && tVar.a() != null) {
                sb.append(tVar.a());
            }
            sb.append("</font>”");
            sb.append(ImString.get(R.string.search_second_hint_2));
            SpannableString spannableString = new SpannableString(Html.fromHtml(sb.toString()));
            spannableString.setSpan(new MyLeadingMarginSpan2(1, ScreenUtil.dip2px(18.0f)), 0, spannableString.length(), 0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, spannableString);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
    }

    public x(View view) {
        super(view);
        this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f0918f2);
    }

    public static x b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new x(layoutInflater.inflate(R.layout.pdd_res_0x7f0c049f, viewGroup, false));
    }
}
