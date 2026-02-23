package com.xunmeng.pinduoduo.base.fragment;

import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.fragment_slide.a.b;
import com.xunmeng.pinduoduo.fragment_slide.a.c;
import java.util.LinkedHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class SlidePDDFragment extends PDDFragment implements b {

    /* renamed from: a  reason: collision with root package name */
    private boolean f8680a = true;
    public com.xunmeng.pinduoduo.fragment_slide.a.a fragSwipeHelper;

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        this.fragSwipeHelper = null;
        super.onDestroyView();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public abstract boolean supportSlideBack();

    private void a() {
        try {
            if (this.fragSwipeHelper == null) {
                com.xunmeng.pinduoduo.fragment_slide.a.a aVar = new com.xunmeng.pinduoduo.fragment_slide.a.a(this);
                int b = b();
                if (b > 0) {
                    aVar.f15292a = (int) ((b * getResources().getDisplayMetrics().density) + 0.5f);
                }
                this.fragSwipeHelper = aVar;
            }
        } catch (Exception e) {
            Logger.logE("SlidePDDFragment", Log.getStackTraceString(e), "0");
        }
    }

    public boolean configSupportSlideBack() {
        String str = (String) l.h(this.pageContext, "page_sn");
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("swipe.unsupport_swipe_page_sn", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(y)) {
            for (String str2 : l.k(y, ",")) {
                if (TextUtils.equals(str2, str)) {
                    return false;
                }
            }
        }
        return defaultSupportSlideBack();
    }

    public boolean dealWithTouchEvent(MotionEvent motionEvent) {
        if (this.fragSwipeHelper != null && configSupportSlideBack() && supportSlideBack()) {
            return this.fragSwipeHelper.n(motionEvent);
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072HY", "0");
        super.onDestroy();
    }

    public void setOnSwipeListener(com.xunmeng.pinduoduo.fragment_slide.b.b bVar) {
        com.xunmeng.pinduoduo.fragment_slide.a.a aVar = this.fragSwipeHelper;
        if (aVar != null) {
            aVar.o(bVar);
        }
    }

    private int b() {
        if (!supportSlideBack()) {
            return 0;
        }
        try {
            Integer num = (Integer) ((LinkedHashMap) JSONFormatUtils.getGson().fromJson(com.xunmeng.pinduoduo.apollo.a.l().y("swipe.page_edge_size", "{}"), new TypeToken<LinkedHashMap<String, Integer>>() { // from class: com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment.1
            }.getType())).get((String) l.h(getPageContext(), "page_sn"));
            if (num != null && num.intValue() > 0) {
                return num.intValue();
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072HH", "0");
        a();
    }

    public void setSlideFragmentTag(String str, Context context) {
        c.b(str, context, this);
    }

    @Override // com.xunmeng.pinduoduo.fragment_slide.a.b
    public boolean canBeSlideBack() {
        return this.f8680a;
    }

    @Override // com.xunmeng.pinduoduo.fragment_slide.a.b
    public Fragment getSlideFragment() {
        return this;
    }
}
