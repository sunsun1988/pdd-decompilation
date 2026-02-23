package com.xunmeng.pinduoduo.wallet.common.keyboard;

import android.view.View;
import android.widget.EditText;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class j implements h {
    private final List<View.OnFocusChangeListener> g = new LinkedList();
    private final List<View.OnClickListener> h = new LinkedList();
    private final EditText i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a(View view, boolean z) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.g);
        while (V.hasNext()) {
            View.OnFocusChangeListener onFocusChangeListener = (View.OnFocusChangeListener) V.next();
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(view, z);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.keyboard.h
    public void c(View.OnFocusChangeListener onFocusChangeListener) {
        if (onFocusChangeListener != null && !this.g.contains(onFocusChangeListener)) {
            this.g.add(onFocusChangeListener);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.keyboard.h
    public void e(View.OnClickListener onClickListener) {
        if (onClickListener != null && !this.h.contains(onClickListener)) {
            this.h.add(onClickListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(View view) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.h);
        while (V.hasNext()) {
            View.OnClickListener onClickListener = (View.OnClickListener) V.next();
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    public j(EditText editText) {
        this.i = editText;
        editText.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.keyboard.k

            /* renamed from: a  reason: collision with root package name */
            private final j f25568a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f25568a.f(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25568a = this;
            }
        });
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.keyboard.l

            /* renamed from: a  reason: collision with root package name */
            private final j f25569a;

            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z) {
                this.f25569a.a(view, z);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25569a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.keyboard.h
    public List<View.OnFocusChangeListener> b() {
        return this.g;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.keyboard.h
    public List<View.OnClickListener> d() {
        return this.h;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.keyboard.h
    public EditText getEditText() {
        return this.i;
    }
}
