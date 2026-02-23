package com.xunmeng.pinduoduo.share.e;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.o;
import com.xunmeng.pinduoduo.meepo.core.model.AnimationItem;
import com.xunmeng.pinduoduo.share.aa;
import com.xunmeng.pinduoduo.share.aj;
import com.xunmeng.pinduoduo.share.utils.ab;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends o implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public boolean f20744a;
    public boolean b;
    public boolean c;
    private Context g;
    private View h;
    private int i;
    private Button j;
    private boolean k;
    private aa<aj> l;

    private void m() {
        View inflate = LayoutInflater.from(this.g).inflate(R.layout.pdd_res_0x7f0c08e9, (ViewGroup) null);
        this.h = inflate;
        inflate.setOnClickListener(this);
        Button button = (Button) this.h.findViewById(R.id.pdd_res_0x7f09151a);
        this.j = button;
        button.setOnClickListener(this);
        TextView textView = (TextView) this.h.findViewById(R.id.pdd_res_0x7f091520);
        if (this.i == 1) {
            textView.setText(R.string.share_goto_wechat);
        } else {
            textView.setText(R.string.share_goto_qq);
        }
        setContentView(this.h);
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        int i;
        if (this.c) {
            return;
        }
        this.c = true;
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getWindow()).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.share.e.c
            private final a b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.d((Window) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        if (!this.k) {
            this.l.a(aj.h(3));
            return;
        }
        if (this.i == 1) {
            i = 1;
        } else {
            i = 2;
        }
        if (ab.a(i)) {
            this.l.a(aj.h(1));
            return;
        }
        this.l.a(aj.h(2));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.j) {
            this.k = true;
        }
        dismiss();
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog
    public void show() {
        if (!this.f20744a && !this.b) {
            this.b = true;
            try {
                super.show();
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(getWindow()).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.share.e.b
                    private final a b;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        this.b.e((Window) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
            } catch (Exception e) {
                Logger.e("AppShare.CipherDialog", e);
            }
        }
    }

    public a(Context context, int i, aa<aj> aaVar) {
        super(context, R.style.pdd_res_0x7f110285);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        this.k = false;
        this.f20744a = false;
        this.b = false;
        this.c = false;
        this.g = context;
        this.i = i;
        this.l = aaVar;
        m();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(Window window) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(window.getDecorView(), AnimationItem.TYPE_ALPHA, 1.0f, 0.0f);
        ofFloat.setDuration(100L);
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.share.e.a.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                try {
                    a.super.dismiss();
                } catch (Exception e) {
                    Logger.e("AppShare.CipherDialog", e);
                }
                a.this.f20744a = false;
            }
        });
        ofFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(Window window) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(window.getDecorView(), AnimationItem.TYPE_ALPHA, 0.0f, 1.0f);
        ofFloat.setDuration(300L);
        ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.share.e.a.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                a.this.f20744a = true;
                a.this.b = false;
                a.this.c = false;
            }
        });
        ofFloat.start();
    }
}
