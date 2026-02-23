package com.xunmeng.pinduoduo.web.meepo.extension;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.google.gson.annotations.SerializedName;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnViewCreatedEvent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PageLoadTrackSubscriber extends com.xunmeng.pinduoduo.meepo.core.base.a implements OnDestroyEvent, OnViewCreatedEvent {
    private static String TAG = "Pdd.PageLoadTrackSubscriber";
    private static String config = com.xunmeng.pinduoduo.apollo.a.l().y("web.track_page_load_failure_rate", null);
    private List<TargetPage> targetPageList = new ArrayList();

    private String needTrack() {
        String o = this.page.o();
        if (TextUtils.isEmpty(o)) {
            return null;
        }
        Uri a2 = com.xunmeng.pinduoduo.aop_defensor.r.a(o);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.targetPageList);
        while (V.hasNext()) {
            TargetPage targetPage = (TargetPage) V.next();
            String str = targetPage.url;
            if (TextUtils.equals(str, a2.getHost() + a2.getPath())) {
                boolean z = true;
                Map<String, String> map = targetPage.paramsMap;
                if (map != null && com.xunmeng.pinduoduo.aop_defensor.l.M(map) > 0) {
                    Iterator<String> it = map.keySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        String next = it.next();
                        if (next != null && !TextUtils.equals((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.h(map, next), com.xunmeng.pinduoduo.aop_defensor.q.a(a2, next))) {
                            z = false;
                            break;
                        }
                    }
                }
                if (z) {
                    return targetPage.pageSn;
                }
            }
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
        try {
            if (!TextUtils.isEmpty(config)) {
                this.targetPageList = JSONFormatUtils.fromJson2List(config, TargetPage.class);
            }
        } catch (Exception e) {
            PLog.logE(TAG, com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent
    public void onDestroy() {
        String needTrack = needTrack();
        if (TextUtils.isEmpty(needTrack)) {
            return;
        }
        EventTrackSafetyUtils.with(this.page.m()).pageElSn(339625).append("page_sn", needTrack).append("onWebMounted", this.page.k() ? 1 : 0).click().track();
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnViewCreatedEvent
    public void onViewCreated(View view, Bundle bundle) {
        String needTrack = needTrack();
        if (TextUtils.isEmpty(needTrack)) {
            return;
        }
        EventTrackSafetyUtils.with(this.page.m()).pageElSn(339626).append("page_sn", needTrack).impr().track();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class TargetPage implements Serializable {
        @SerializedName("pageSn")
        String pageSn;
        @SerializedName("params")
        Map<String, String> paramsMap;
        @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
        String url;

        private TargetPage() {
        }
    }
}
