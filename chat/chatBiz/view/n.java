package com.xunmeng.pinduoduo.chat.chatBiz.view;

import android.view.KeyEvent;
import android.view.View;

/* loaded from: classes3.dex */
public final /* synthetic */ class n implements View.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    static final View.OnKeyListener f10467a = new n();

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        return SearchView.d(view, i, keyEvent);
    }

    private n() {
    }
}
