package com.xunmeng.pinduoduo.search.b;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.xunmeng.pinduoduo.util.r;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends ClickableSpan {

    /* renamed from: a  reason: collision with root package name */
    private b f20103a;
    private String b;
    private String c;
    private int d;
    private c e;

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        b bVar = this.f20103a;
        if (bVar != null) {
            bVar.a(this.b, this.c, this.d, this.e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(b bVar, String str, String str2, int i, c cVar) {
        this.f20103a = bVar;
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = cVar;
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setColor(r.a(R.color.pdd_res_0x7f060361, -15395562));
        textPaint.setUnderlineText(true);
    }
}
