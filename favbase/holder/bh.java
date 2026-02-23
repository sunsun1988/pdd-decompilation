package com.xunmeng.pinduoduo.favbase.holder;

import android.support.constraint.ConstraintLayout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class bh extends SimpleHolder<Integer> {
    private final ViewGroup d;
    private final ConstraintLayout e;

    public static bh a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new bh(layoutInflater.inflate(R.layout.pdd_res_0x7f0c025c, viewGroup, false));
    }

    public void b(final Runnable runnable) {
        ConstraintLayout constraintLayout = this.e;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new View.OnClickListener(runnable) { // from class: com.xunmeng.pinduoduo.favbase.holder.bi

                /* renamed from: a  reason: collision with root package name */
                private final Runnable f15119a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    bh.c(this.f15119a, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15119a = runnable;
                }
            });
        }
    }

    private bh(View view) {
        super(view);
        this.d = (ViewGroup) findById(R.id.pdd_res_0x7f0902bf);
        this.e = (ConstraintLayout) findById(R.id.pdd_res_0x7f0904ca);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(Runnable runnable, View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        runnable.run();
    }
}
