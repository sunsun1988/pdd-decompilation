package com.xunmeng.pinduoduo.notificationbox.c;

import android.graphics.drawable.Drawable;
import android.view.View;

/* loaded from: classes5.dex */
public final /* synthetic */ class ba implements com.xunmeng.pinduoduo.chat.api.foundation.c {
    private final View b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.xunmeng.pinduoduo.chat.api.foundation.c a(View view) {
        return new ba(view);
    }

    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
    public void accept(Object obj) {
        this.b.setForeground((Drawable) obj);
    }

    private ba(View view) {
        this.b = view;
    }
}
