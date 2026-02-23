package com.xunmeng.pinduoduo.app_favorite_mall.track;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class s extends Trackable<String> {
    public void a(PDDFragment pDDFragment) {
        if (pDDFragment != null && !TextUtils.isEmpty((CharSequence) this.t)) {
            EventTrackSafetyUtils.with(pDDFragment).appendSafely("page_el_sn", (String) this.t).impr().track();
            Context context = pDDFragment.getContext();
            if (context instanceof FragmentActivity) {
                ((TrackImprViewModel) ViewModelProviders.of((FragmentActivity) context).get(TrackImprViewModel.class)).b();
            }
        }
    }

    public s(String str, String str2) {
        super(str, str2);
    }
}
