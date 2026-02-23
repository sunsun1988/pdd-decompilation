package com.xunmeng.pinduoduo.search.n;

import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends SimpleHolder<Object> {
    public void b(final boolean z, final boolean z2, final boolean z3, final String str) {
        if (this.itemView.getMeasuredWidth() == 0) {
            this.itemView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.xunmeng.pinduoduo.search.n.d.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    d.this.itemView.removeOnLayoutChangeListener(this);
                    d.this.c(z, z2, z3, str);
                }
            });
        } else {
            c(z, z2, z3, str);
        }
    }

    public static d a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new d(layoutInflater.inflate(R.layout.pdd_res_0x7f0c04c9, viewGroup, false));
    }

    public void c(boolean z, boolean z2, boolean z3, String str) {
        String h;
        String str2;
        String stringForAop;
        int i = 8;
        setVisibility(R.id.pdd_res_0x7f0900de, 8);
        setVisibility(R.id.pdd_res_0x7f091b22, 0);
        TextView textView = (TextView) findById(R.id.pdd_res_0x7f091b22);
        boolean z4 = true;
        if (z3) {
            h = ImString.get(R.string.search_no_result_hint_filter);
            str2 = ImString.get(R.string.search_no_result_hint_content_filter);
            setVisibility(R.id.pdd_res_0x7f0900de, 0);
        } else {
            TextPaint paint = textView.getPaint();
            int i2 = R.string.search_no_result_hint;
            String charSequence = TextUtils.ellipsize(str, textView.getPaint(), this.itemView.getWidth() - paint.measureText(ImString.get(R.string.search_no_result_hint)), TextUtils.TruncateAt.END).toString();
            if (z2) {
                i2 = R.string.app_search_sensitive_keyword_hint;
            }
            h = com.xunmeng.pinduoduo.aop_defensor.h.h(ImString.get(i2), charSequence);
            str2 = ImString.get(R.string.search_no_result_hint_content);
        }
        setText(R.id.tv_content, str2);
        setText(R.id.pdd_res_0x7f091b22, h);
        IconSVGView iconSVGView = (IconSVGView) findById(R.id.pdd_res_0x7f090adb);
        if (z3) {
            stringForAop = ImString.getStringForAop(this.itemView.getContext().getResources(), R.string.app_search_empty_result_with_filter_icon);
        } else {
            stringForAop = ImString.getStringForAop(this.itemView.getContext().getResources(), R.string.app_search_empty_result_no_filter_icon);
        }
        iconSVGView.setText(stringForAop);
        z4 = (z3 || !z) ? false : false;
        View findById = findById(R.id.tv_content);
        if (!z4) {
            i = 0;
        }
        l.T(findById, i);
    }

    public d(View view) {
        super(view);
    }
}
