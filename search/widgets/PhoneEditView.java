package com.xunmeng.pinduoduo.search.widgets;

import android.content.Context;
import android.util.AttributeSet;
import com.xunmeng.pinduoduo.ui.widget.PddAppCompatEditText;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PhoneEditView extends PddAppCompatEditText {
    private a mCallback;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void onPaste();
    }

    @Override // android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        a aVar;
        if (i == 16908322 && (aVar = this.mCallback) != null) {
            aVar.onPaste();
            super.onTextContextMenuItem(i);
            return true;
        }
        return super.onTextContextMenuItem(i);
    }

    public PhoneEditView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public PhoneEditView(Context context) {
        super(context);
    }

    public void setCallback(a aVar) {
        this.mCallback = aVar;
    }

    public PhoneEditView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
