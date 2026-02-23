package com.xunmeng.pinduoduo.wallet.common.widget;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextPaint;
import android.text.method.DigitsKeyListener;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.xunmeng.pinduoduo.wallet.common.ocr.b.a;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class IdentityConfirmView extends LinearLayout implements com.xunmeng.pinduoduo.wallet.common.ocr.b.a {
    private String e;
    private a.InterfaceC0938a f;
    private EditText g;
    private com.xunmeng.pinduoduo.wallet.common.widget.input.k h;
    private final List<View.OnFocusChangeListener> i;

    private void k() {
        a.InterfaceC0938a interfaceC0938a = this.f;
        if (interfaceC0938a != null) {
            interfaceC0938a.a(b(), com.pushsdk.a.d);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.ocr.b.a
    public void a(View.OnFocusChangeListener onFocusChangeListener) {
        if (!this.i.contains(onFocusChangeListener)) {
            this.i.add(onFocusChangeListener);
        }
    }

    public boolean b() {
        int m;
        String str = this.e;
        if (str == null || (m = com.xunmeng.pinduoduo.aop_defensor.l.m(str)) < 15 || m > 18) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(View view, boolean z) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.i);
        while (V.hasNext()) {
            ((View.OnFocusChangeListener) V.next()).onFocusChange(view, z);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.ocr.b.a
    public void setNo(String str) {
        if (str == null) {
            str = com.pushsdk.a.d;
        }
        String l = com.xunmeng.pinduoduo.aop_defensor.l.l(str);
        this.e = l;
        this.h.d(l);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.g.getLayoutParams();
        TextPaint paint = this.g.getPaint();
        layoutParams.width = (int) paint.measureText(this.e + "        ");
        this.g.setLayoutParams(layoutParams);
        k();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.ocr.b.a
    public void setOnInputEditViewClickListener(View.OnClickListener onClickListener) {
        this.g.setOnClickListener(onClickListener);
    }

    public IdentityConfirmView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = com.pushsdk.a.d;
        this.i = new LinkedList();
        LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c093f, (ViewGroup) this, true);
        EditText editText = (EditText) findViewById(R.id.pdd_res_0x7f090521);
        this.g = editText;
        editText.setKeyListener(DigitsKeyListener.getInstance("0123456789x"));
        this.h = new com.xunmeng.pinduoduo.wallet.common.widget.input.k(this.g) { // from class: com.xunmeng.pinduoduo.wallet.common.widget.IdentityConfirmView.1
            @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.k, android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                super.afterTextChanged(editable);
                IdentityConfirmView.this.j(editable.toString());
            }
        };
        this.g.setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.widget.c

            /* renamed from: a  reason: collision with root package name */
            private final IdentityConfirmView f25674a;

            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                this.f25674a.c(view, z);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25674a = this;
            }
        });
        this.h.c(new int[]{3, 3, 4, 4, 4});
        this.g.addTextChangedListener(this.h);
        this.g.setFilters(new InputFilter[]{new InputFilter.LengthFilter(26)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(String str) {
        this.e = com.xunmeng.pinduoduo.aop_defensor.l.l(str);
        k();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.ocr.b.a
    public void setListener(a.InterfaceC0938a interfaceC0938a) {
        this.f = interfaceC0938a;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.ocr.b.a
    public View getEditView() {
        return this.g;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.ocr.b.a
    public String getNo() {
        return this.e;
    }
}
