package com.xunmeng.pinduoduo.timeline.a;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.aimi.android.common.util.BarUtils;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class h extends com.xunmeng.pinduoduo.widget.j implements View.OnTouchListener {
    public boolean d;
    private View g;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void d(boolean z);
    }

    protected abstract void b();

    private void h() {
        if (this.d) {
            dismiss();
        }
        b();
    }

    @Override // com.xunmeng.pinduoduo.widget.j
    public void a(Context context, int i) {
        WindowManager.LayoutParams attributes;
        if (context == null) {
            return;
        }
        this.o = LayoutInflater.from(context).inflate(i, (ViewGroup) null);
        TextView textView = (TextView) this.o.findViewById(R.id.pdd_res_0x7f09180b);
        TextView textView2 = (TextView) this.o.findViewById(R.id.pdd_res_0x7f091783);
        this.g = this.o.findViewById(R.id.pdd_res_0x7f090e35);
        Window window = getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.dimAmount = 0.8f;
        }
        setContentView(this.o);
        setCanceledOnTouchOutside(true);
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.a.i

            /* renamed from: a  reason: collision with root package name */
            private final h f22913a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f22913a.f(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22913a = this;
            }
        });
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.a.j

            /* renamed from: a  reason: collision with root package name */
            private final h f22914a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f22914a.e(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22914a = this;
            }
        });
        this.g.setOnTouchListener(this);
    }

    public h(Context context, int i) {
        super(context, i);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.widget.PopupDialog");
        this.d = true;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BarUtils.m(getWindow());
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            if (view == this.g) {
                dismiss();
                return false;
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(View view) {
        h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(View view) {
        dismiss();
    }
}
