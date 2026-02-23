package com.xunmeng.pinduoduo.face_anti_spoofing_ui.ui.fragment;

import android.app.Activity;
import android.content.Context;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class FaceAntiSpoofingBaseFragment extends PDDFragment {
    protected Activity n;
    protected Context o;

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.o = context;
        if (context instanceof Activity) {
            this.n = (Activity) context;
        }
    }
}
