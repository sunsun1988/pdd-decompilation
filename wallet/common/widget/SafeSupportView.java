package com.xunmeng.pinduoduo.wallet.common.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.v4.app.FragmentActivity;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleLinearLayout;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SafeSupportView extends FlexibleLinearLayout {
    private boolean c;
    private boolean d;

    public SafeSupportView(Context context) {
        this(context, null);
    }

    public static void a(Context context) {
        if (!(context instanceof FragmentActivity)) {
            return;
        }
        com.xunmeng.pinduoduo.wallet.common.util.a.f(0).n().A((FragmentActivity) context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(View view) {
        if (this.c) {
            a(getContext());
        }
    }

    public SafeSupportView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = true;
        this.d = false;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.cB);
            this.c = obtainStyledAttributes.getBoolean(0, true);
            this.d = obtainStyledAttributes.getBoolean(1, false);
            obtainStyledAttributes.recycle();
        }
        e();
    }

    private void e() {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.pdd_res_0x7f0c0935, (ViewGroup) this, true);
        inflate.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.widget.d

            /* renamed from: a  reason: collision with root package name */
            private final SafeSupportView f25675a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f25675a.b(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25675a = this;
            }
        });
        setVisibility(0);
        if (this.d) {
            f(inflate);
        }
    }

    private void f(View view) {
        ((TextView) view.findViewById(R.id.pdd_res_0x7f091bd6)).setTextColor(-1);
    }

    public void setShowPICCDialog(boolean z) {
        this.c = z;
    }
}
