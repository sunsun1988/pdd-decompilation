package com.xunmeng.pinduoduo.timeline.view;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleFrameLayout;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.location_api.PoiData;
import com.xunmeng.pinduoduo.timeline.c.cd;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SocialAddressView extends FlexibleFrameLayout implements View.OnClickListener {
    private RecyclerView b;
    private cd c;
    private com.xunmeng.pinduoduo.timeline.template.a.a<PoiData> d;
    private boolean e;
    private ImpressionTracker f;
    private boolean g;

    private cd getAdapter() {
        if (this.c == null) {
            cd cdVar = new cd(getContext(), this.d);
            this.c = cdVar;
            cdVar.f23057a = this.e;
            this.b.setAdapter(this.c);
            this.b.setLayoutManager(new LinearLayoutManager(getContext()));
            this.b.addItemDecoration(new com.xunmeng.pinduoduo.widget.m(0, 1, 0).a(com.xunmeng.pinduoduo.aop_defensor.h.a("#0d000000")));
            RecyclerView recyclerView = this.b;
            cd cdVar2 = this.c;
            ImpressionTracker impressionTracker = new ImpressionTracker(new RecyclerViewTrackableManager(recyclerView, cdVar2, cdVar2));
            this.f = impressionTracker;
            if (this.g) {
                impressionTracker.startTracking();
                this.g = false;
            }
        }
        return this.c;
    }

    public SocialAddressView(Context context) {
        super(context);
        h(context);
    }

    public SocialAddressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        h(context);
    }

    public SocialAddressView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        h(context);
    }

    private void h(Context context) {
        i(LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0633, this));
    }

    private void i(View view) {
        this.b = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f091446);
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) view.findViewById(R.id.tv_title), ImString.getString((int) R.string.app_timeline_fragment_address_list_title));
        view.findViewById(R.id.pdd_res_0x7f090dd7).setOnClickListener(this);
    }

    public void a(List<PoiData> list, String str) {
        getAdapter().c(list, str);
        EventTrackSafetyUtils.with(getContext()).pageElSn(2377448).append("listId", str).impr().track();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ImpressionTracker impressionTracker = this.f;
        if (impressionTracker == null) {
            this.g = true;
        } else {
            impressionTracker.startTracking();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.xunmeng.pinduoduo.timeline.template.a.a<PoiData> aVar;
        if (!com.xunmeng.pinduoduo.util.aa.a() && view.getId() == R.id.pdd_res_0x7f090dd7 && (aVar = this.d) != null) {
            aVar.onBackClick();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f).f(bm.b);
    }

    public void setOnFragmentBackListener(com.xunmeng.pinduoduo.timeline.template.a.a<PoiData> aVar) {
        this.d = aVar;
    }

    public void setShowFooter(boolean z) {
        this.e = z;
    }
}
