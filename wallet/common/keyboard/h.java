package com.xunmeng.pinduoduo.wallet.common.keyboard;

import android.view.View;
import android.widget.EditText;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public interface h {
    List<View.OnFocusChangeListener> b();

    void c(View.OnFocusChangeListener onFocusChangeListener);

    List<View.OnClickListener> d();

    void e(View.OnClickListener onClickListener);

    EditText getEditText();
}
