package com.xunmeng.pinduoduo.timeline.big_imge;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: classes6.dex */
public final /* synthetic */ class b implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    static final View.OnTouchListener f23012a = new b();

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        return EmojiQuickCommentLayout.b(view, motionEvent);
    }

    private b() {
    }
}
