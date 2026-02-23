package com.xunmeng.pinduoduo.wallet.common.ocr.b;

import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public interface a {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.common.ocr.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public interface InterfaceC0938a {
        void a(boolean z, String str);
    }

    void a(View.OnFocusChangeListener onFocusChangeListener);

    View getEditView();

    String getNo();

    void setListener(InterfaceC0938a interfaceC0938a);

    void setNo(String str);

    void setOnInputEditViewClickListener(View.OnClickListener onClickListener);
}
