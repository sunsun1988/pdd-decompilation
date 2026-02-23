package com.xunmeng.pinduoduo.favbase.l;

import android.support.v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public final e f15161a;
    private final TextView d;

    public void c() {
        if (this.f15161a.f15159a) {
            this.d.setVisibility(0);
            ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.xunmeng.pinduoduo.favbase.l.i.1
                @Override // android.text.style.ClickableSpan
                public void onClick(View view) {
                    i.this.f15161a.d();
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    super.updateDrawState(textPaint);
                    textPaint.setColor(-16289793);
                    textPaint.setUnderlineText(false);
                }
            };
            SpannableString spannableString = new SpannableString(ImString.getString((int) R.string.app_favorite_network_not_work));
            spannableString.setSpan(clickableSpan, 8, 10, 33);
            l.O(this.d, spannableString);
            this.d.setMovementMethod(LinkMovementMethod.getInstance());
            return;
        }
        this.d.setVisibility(8);
    }

    public i(View view, e eVar) {
        super(view);
        this.f15161a = eVar;
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f091f02);
    }

    public static RecyclerView.ViewHolder b(LayoutInflater layoutInflater, ViewGroup viewGroup, e eVar) {
        return new i(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0261, viewGroup, false), eVar);
    }
}
