package com.xunmeng.pinduoduo.amui.flexibleview.squire;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.xunmeng.pinduoduo.arch.foundation.b.f;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends ClickableSpan {

    /* renamed from: a  reason: collision with root package name */
    private int f6412a;
    private c b;

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        f.c(this.b).f(new com.xunmeng.pinduoduo.arch.foundation.a.a<c>() { // from class: com.xunmeng.pinduoduo.amui.flexibleview.squire.b.1
            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            /* renamed from: c */
            public void a(c cVar) {
                cVar.a();
            }
        });
    }

    public b(int i, c cVar) {
        this.f6412a = i;
        this.b = cVar;
    }
}
