package com.xunmeng.pinduoduo.image_search.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.widget.nested.OverFlingRecyclerView;
import java.util.HashMap;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MonitorOverFlingRecyclerView extends OverFlingRecyclerView {
    private boolean g;
    private long h;
    private long i;

    private void j() {
        ImageView imageView;
        if (this.h != -1 && this.i != -1 && this.g) {
            if (SystemClock.elapsedRealtime() - this.h > 1000) {
                this.g = false;
                return;
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if (childAt != null && (imageView = (ImageView) childAt.findViewById(R.id.pdd_res_0x7f090034)) != null && imageView.getDrawable() != null) {
                    float f = (float) (this.i - this.h);
                    float elapsedRealtime = (float) (SystemClock.elapsedRealtime() - this.h);
                    this.g = false;
                    if (f > 0.0f && elapsedRealtime > 0.0f && f < elapsedRealtime && elapsedRealtime <= 1000.0f) {
                        HashMap hashMap = new HashMap();
                        l.I(hashMap, "image_search_tab_page_cold_start_time", Float.valueOf(elapsedRealtime));
                        l.I(hashMap, "image_search_tab_page_request_data_time", Float.valueOf(f));
                        com.xunmeng.pinduoduo.app_apm_page.apm.page.d.a("image_search", hashMap);
                        PLog.logD("MonitorOverFlingRecyclerView", "requestTime=" + f + ";coldStartTime=" + elapsedRealtime, "0");
                        return;
                    }
                    return;
                }
            }
        }
    }

    public MonitorOverFlingRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = true;
        this.h = -1L;
        this.i = -1L;
    }

    public MonitorOverFlingRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.g = true;
        this.h = -1L;
        this.i = -1L;
    }

    public void a() {
        this.h = SystemClock.elapsedRealtime();
    }

    public void b() {
        this.i = SystemClock.elapsedRealtime();
    }

    @Override // com.xunmeng.pinduoduo.widget.nested.OverFlingRecyclerView, com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView, android.support.v7.widget.RecyclerView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        j();
    }
}
