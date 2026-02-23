package com.xunmeng.pinduoduo.favbase.l;

import android.graphics.drawable.GradientDrawable;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c extends SimpleHolder<String> {

    /* renamed from: a  reason: collision with root package name */
    String f15157a;
    TextView b;

    public c(final View view) {
        super(view);
        this.b = (TextView) findById(R.id.pdd_res_0x7f09066c);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(ScreenUtil.dip2px(2.0f));
        gradientDrawable.setStroke(ScreenUtil.dip2px(0.5f), 301989888);
        this.b.setBackgroundDrawable(gradientDrawable);
        view.setOnClickListener(new View.OnClickListener(this, view) { // from class: com.xunmeng.pinduoduo.favbase.l.d

            /* renamed from: a  reason: collision with root package name */
            private final c f15158a;
            private final View b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f15158a.e(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15158a = this;
                this.b = view;
            }
        });
    }

    public static RecyclerView.ViewHolder c(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new c(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0258, viewGroup, false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(View view, View view2) {
        RouterService.getInstance().go(view.getContext(), this.f15157a, EventTrackSafetyUtils.with(view.getContext()).pageElSn(5309841).click().track());
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: d */
    public void bindData(String str) {
        this.f15157a = str;
    }
}
