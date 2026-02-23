package com.xunmeng.pinduoduo.social.common.view.expand.a;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageButton;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c implements b {
    private final Drawable c;
    private final Drawable d;
    private ImageButton e;

    @Override // com.xunmeng.pinduoduo.social.common.view.expand.a.b
    public void a(boolean z) {
        Drawable drawable;
        ImageButton imageButton = this.e;
        if (z) {
            drawable = this.c;
        } else {
            drawable = this.d;
        }
        imageButton.setImageDrawable(drawable);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.expand.a.b
    public void b(View view) {
        this.e = (ImageButton) view;
    }

    public c(Drawable drawable, Drawable drawable2) {
        this.c = drawable;
        this.d = drawable2;
    }
}
