package com.xunmeng.pinduoduo.mall.holder;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class k extends dh {
    private Context e;
    private TextView f;
    private TextView g;
    private View h;
    private View i;
    private View j;
    private IconSVGView k;
    private boolean l;

    public void a(final MallCombinationInfo.MallLivePreInfo mallLivePreInfo) {
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, mallLivePreInfo.getTitle());
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, mallLivePreInfo.getButtonText());
        this.itemView.setOnClickListener(new View.OnClickListener(this, mallLivePreInfo) { // from class: com.xunmeng.pinduoduo.mall.holder.l

            /* renamed from: a  reason: collision with root package name */
            private final k f17738a;
            private final MallCombinationInfo.MallLivePreInfo b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f17738a.c(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17738a = this;
                this.b = mallLivePreInfo;
            }
        });
        this.itemView.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.mall.holder.m

            /* renamed from: a  reason: collision with root package name */
            private final k f17739a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f17739a.b(view, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17739a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.mall.holder.bb
    public void d(boolean z) {
        int i;
        int b;
        int b2;
        this.l = z;
        View view = this.itemView;
        int i2 = 0;
        int i3 = -1;
        if (z) {
            i = 0;
        } else {
            i = -1;
        }
        view.setBackgroundColor(i);
        View view2 = this.j;
        if (!z) {
            i2 = -1;
        }
        view2.setBackgroundColor(i2);
        TextView textView = this.f;
        if (z) {
            b = -1;
        } else {
            b = com.xunmeng.pinduoduo.mall.c.ac.b("#58595b");
        }
        textView.setTextColor(b);
        TextView textView2 = this.g;
        if (z) {
            b2 = -1;
        } else {
            b2 = com.xunmeng.pinduoduo.mall.c.ac.b("#58595b");
        }
        textView2.setTextColor(b2);
        IconSVGView iconSVGView = this.k;
        String str = "#9c9c9c";
        if (!z) {
            i3 = com.xunmeng.pinduoduo.mall.c.ac.b("#9c9c9c");
        }
        iconSVGView.setTextColor(i3);
        View view3 = this.h;
        String str2 = "#4dffffff";
        if (z) {
            str = "#4dffffff";
        }
        view3.setBackgroundColor(com.xunmeng.pinduoduo.mall.c.ac.b(str));
        View view4 = this.i;
        if (!z) {
            str2 = "#0d000000";
        }
        view4.setBackgroundColor(com.xunmeng.pinduoduo.mall.c.ac.b(str2));
    }

    public k(View view, Context context) {
        super(view);
        this.e = view.getContext();
        this.k = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f0902c3);
        this.h = view.findViewById(R.id.pdd_res_0x7f0905ce);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f090d50);
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f090d4e);
        this.i = view.findViewById(R.id.pdd_res_0x7f09087a);
        this.j = view.findViewById(R.id.pdd_res_0x7f090d4f);
        NewEventTrackerUtils.with(context).pageElSn(3552478).impr().track();
    }

    private void m(String str) {
        if (!TextUtils.isEmpty(str)) {
            RouterService.getInstance().go(this.e, str, NewEventTrackerUtils.with(this.e).pageElSn(3552478).click().track());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean b(View view, MotionEvent motionEvent) {
        int i;
        int i2;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                if (this.l) {
                    i2 = 0;
                } else {
                    i2 = -1;
                }
                this.j.setBackgroundColor(i2);
            }
        } else {
            View view2 = this.j;
            if (this.l) {
                i = com.xunmeng.pinduoduo.mall.c.af.i;
            } else {
                i = com.xunmeng.pinduoduo.mall.c.af.h;
            }
            view2.setBackgroundColor(i);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(MallCombinationInfo.MallLivePreInfo mallLivePreInfo, View view) {
        if (!TextUtils.isEmpty(mallLivePreInfo.getLinkUrl())) {
            m(mallLivePreInfo.getLinkUrl());
        }
    }
}
