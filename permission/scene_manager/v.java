package com.xunmeng.pinduoduo.permission.scene_manager;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class v extends com.xunmeng.pinduoduo.aop_defensor.o {

    /* renamed from: a  reason: collision with root package name */
    public View.OnClickListener f19074a;
    private TextView h;
    private TextView i;
    private TextView j;
    private View k;
    private View.OnClickListener l;

    private void m() {
        setCanceledOnTouchOutside(false);
        setContentView(R.layout.pdd_res_0x7f0c08dc);
        this.h = (TextView) findViewById(R.id.pdd_res_0x7f091b1a);
        this.i = (TextView) findViewById(R.id.pdd_res_0x7f091b19);
        this.j = (TextView) findViewById(R.id.pdd_res_0x7f091b18);
        this.k = findViewById(R.id.pdd_res_0x7f0914b7);
        this.i.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.permission.scene_manager.w

            /* renamed from: a  reason: collision with root package name */
            private final v f19076a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f19076a.g(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19076a = this;
            }
        });
        this.j.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.permission.scene_manager.x

            /* renamed from: a  reason: collision with root package name */
            private final v f19077a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f19077a.f(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19077a = this;
            }
        });
        this.k.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.permission.scene_manager.y

            /* renamed from: a  reason: collision with root package name */
            private final v f19078a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f19078a.e(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19078a = this;
            }
        });
        setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.xunmeng.pinduoduo.permission.scene_manager.v.1
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                if (v.this.f19074a != null) {
                    v.this.f19074a.onClick(null);
                }
            }
        });
    }

    public v b(String str) {
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.h, str);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(View view) {
        View.OnClickListener onClickListener = this.f19074a;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(View view) {
        View.OnClickListener onClickListener = this.f19074a;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View view) {
        View.OnClickListener onClickListener = this.l;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        dismiss();
    }

    public v(Context context) {
        this(context, R.style.pdd_res_0x7f110288);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.permission.scene_manager.g_0");
    }

    public v(Context context, int i) {
        super(context, i);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        m();
    }

    public v c(View.OnClickListener onClickListener) {
        this.l = onClickListener;
        return this;
    }

    public v d(View.OnClickListener onClickListener) {
        this.f19074a = onClickListener;
        return this;
    }
}
