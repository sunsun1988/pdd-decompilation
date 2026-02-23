package com.xunmeng.pinduoduo.social.topic.c;

import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class e extends a {

    /* renamed from: a  reason: collision with root package name */
    protected final FlexibleTextView f22444a;
    protected final FlexibleIconView m;

    protected abstract void n(View view);

    private void p(boolean z) {
        int color = this.itemView.getContext().getResources().getColor(R.color.pdd_res_0x7f06024d);
        if (z) {
            this.f22444a.setTextColor(this.itemView.getContext().getResources().getColor(R.color.pdd_res_0x7f060248));
            this.m.setTextColor(this.itemView.getContext().getResources().getColor(R.color.pdd_res_0x7f060248));
            return;
        }
        this.f22444a.setTextColor(color);
        this.m.setTextColor(color);
    }

    public e(View view) {
        super(view);
        this.f22444a = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f09153c);
        this.m = (FlexibleIconView) view.findViewById(R.id.pdd_res_0x7f091dbe);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f0914ec);
        if (linearLayout != null) {
            linearLayout.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.social.topic.c.f

                /* renamed from: a  reason: collision with root package name */
                private final e f22445a;

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    return this.f22445a.o(view2, motionEvent);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22445a = this;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean o(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 3) {
                    p(false);
                }
            } else {
                n(view);
                p(false);
            }
        } else {
            p(true);
        }
        return true;
    }
}
