package com.xunmeng.pinduoduo.dialog;

import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import android.support.v4.app.FragmentManager;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class BottomDialog extends BottomAbstractDialog {
    private FragmentManager q;
    private int v;
    private a x;
    private boolean r = super.f();
    private String s = super.g();
    private float t = super.d();
    private int u = super.c();
    private int w = super.e();

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void a(View view, DialogFragment dialogFragment);
    }

    public static BottomDialog i(FragmentManager fragmentManager) {
        BottomDialog bottomDialog = new BottomDialog();
        bottomDialog.j(fragmentManager);
        return bottomDialog;
    }

    @Override // com.xunmeng.pinduoduo.dialog.BottomAbstractDialog
    public void b(View view) {
        a aVar = this.x;
        if (aVar != null) {
            aVar.a(view, this);
        }
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("bottom_layout_res", this.v);
        bundle.putInt("bottom_height", this.u);
        bundle.putFloat("bottom_dim", this.t);
        bundle.putBoolean("bottom_cancel_outside", this.r);
        bundle.putInt("style", this.w);
        super.onSaveInstanceState(bundle);
    }

    public BottomAbstractDialog p() {
        h(this.q);
        return this;
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.v = bundle.getInt("bottom_layout_res");
            this.u = bundle.getInt("bottom_height");
            this.t = bundle.getFloat("bottom_dim");
            this.r = bundle.getBoolean("bottom_cancel_outside");
            this.w = bundle.getInt("style");
        }
        setStyle(1, this.w);
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = getDialog().getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = d();
            attributes.width = -1;
            int i = this.u;
            if (i <= 0) {
                i = -2;
            }
            attributes.height = i;
            attributes.gravity = 80;
            window.setAttributes(attributes);
        }
    }

    public BottomDialog j(FragmentManager fragmentManager) {
        this.q = fragmentManager;
        return this;
    }

    public BottomDialog k(a aVar) {
        this.x = aVar;
        return this;
    }

    public BottomDialog l(int i) {
        this.v = i;
        return this;
    }

    public BottomDialog m(boolean z) {
        this.r = z;
        return this;
    }

    public BottomDialog n(float f) {
        this.t = f;
        return this;
    }

    public BottomDialog o(int i) {
        this.w = i;
        return this;
    }

    @Override // com.xunmeng.pinduoduo.dialog.BottomAbstractDialog
    public int a() {
        return this.v;
    }

    @Override // com.xunmeng.pinduoduo.dialog.BottomAbstractDialog
    public int c() {
        return this.u;
    }

    @Override // com.xunmeng.pinduoduo.dialog.BottomAbstractDialog
    public float d() {
        return this.t;
    }

    @Override // com.xunmeng.pinduoduo.dialog.BottomAbstractDialog
    public boolean f() {
        return this.r;
    }

    @Override // com.xunmeng.pinduoduo.dialog.BottomAbstractDialog
    public String g() {
        return this.s;
    }
}
