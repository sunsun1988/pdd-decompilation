package com.xunmeng.pinduoduo.social.common.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import com.xunmeng.pinduoduo.base.widget.SearchView;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class FriendSearchView extends SearchView {
    private z d;
    private boolean f;

    @Override // com.xunmeng.pinduoduo.base.widget.SearchView, android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        if (!this.f) {
            return;
        }
        super.onFocusChange(view, z);
    }

    public void setDeleteBtnPaddingRight(int i) {
        this.k.setPadding(0, 0, i, 0);
    }

    public FriendSearchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = true;
        this.j.addTextChangedListener(new TextWatcher() { // from class: com.xunmeng.pinduoduo.social.common.view.FriendSearchView.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (FriendSearchView.this.d != null) {
                    FriendSearchView.this.d.n();
                }
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (!TextUtils.isEmpty(charSequence)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(FriendSearchView.this.k, 0);
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(FriendSearchView.this.k, 8);
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }
        });
    }

    public void setSearchListener(z zVar) {
        this.d = zVar;
    }
}
