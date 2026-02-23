package com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class VirtualRecEditText extends EditText implements View.OnClickListener, View.OnFocusChangeListener {
    private View.OnFocusChangeListener c;
    private View.OnClickListener d;
    private a e;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a();

        void b();
    }

    private void f() {
        setOnClickListener(null);
        setOnFocusChangeListener(null);
    }

    public void a(final com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.a aVar, final IconSVGView iconSVGView) {
        addTextChangedListener(new TextWatcher() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.VirtualRecEditText.1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (!TextUtils.isEmpty(editable.toString()) && VirtualRecEditText.this.hasFocus()) {
                    iconSVGView.setVisibility(0);
                } else {
                    iconSVGView.setVisibility(8);
                }
                aVar.d = editable.toString();
                VirtualRecEditText.this.g();
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.d;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        g();
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        View.OnFocusChangeListener onFocusChangeListener = this.c;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(view, z);
        }
        g();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.d = onClickListener;
        super.setOnClickListener(this);
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.c = onFocusChangeListener;
        super.setOnFocusChangeListener(this);
    }

    public void setRecListener(a aVar) {
        this.e = aVar;
        g();
    }

    public VirtualRecEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.pdd_res_0x7f0400ba);
    }

    public VirtualRecEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        boolean z;
        if (getVisibility() == 0 && hasFocus() && (getText() == null || TextUtils.isEmpty(getText().toString()))) {
            z = true;
        } else {
            z = false;
        }
        a aVar = this.e;
        if (aVar != null) {
            if (z) {
                aVar.a();
            } else {
                aVar.b();
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        g();
    }
}
