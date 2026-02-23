package com.xunmeng.pinduoduo.app_subjects.scene_group_ext;

import android.support.v4.app.FragmentActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c implements com.aimi.android.common.interfaces.c {
    private BaseFragment b;
    private Map<String, String> c = new HashMap();
    private boolean d = false;

    public void a(Map<String, String> map) {
        this.d = true;
        this.c = map;
    }

    @Override // com.aimi.android.common.interfaces.c
    public Map<String, String> getExPassThroughContext() {
        return getExPassThroughContext(0);
    }

    @Override // com.aimi.android.common.interfaces.c
    public Map<String, String> getPassThroughContext() {
        return getPassThroughContext(0);
    }

    @Override // com.aimi.android.common.interfaces.c
    public Map<String, String> getExPassThroughContext(int i) {
        FragmentActivity activity = this.b.getActivity();
        if (activity instanceof com.aimi.android.common.interfaces.c) {
            return ((com.aimi.android.common.interfaces.c) activity).getExPassThroughContext(this.b.getIndex());
        }
        return null;
    }

    @Override // com.aimi.android.common.interfaces.c
    public Map<String, String> getPageContext() {
        this.b.setPageContextDelegate(null);
        Map<String, String> pageContext = this.b.getPageContext();
        this.b.setPageContextDelegate(this);
        return pageContext;
    }

    @Override // com.aimi.android.common.interfaces.c
    public Map<String, String> getPassThroughContext(int i) {
        FragmentActivity activity = this.b.getActivity();
        if (activity instanceof com.aimi.android.common.interfaces.c) {
            return ((com.aimi.android.common.interfaces.c) activity).getPassThroughContext(this.b.getIndex());
        }
        return null;
    }

    @Override // com.aimi.android.common.interfaces.c
    public Map<String, String> getReferPageContext() {
        if (this.d) {
            return this.c;
        }
        FragmentActivity activity = this.b.getActivity();
        if (activity instanceof com.aimi.android.common.interfaces.c) {
            this.c = ((com.aimi.android.common.interfaces.c) activity).getReferPageContext();
        }
        return this.c;
    }

    @Override // com.aimi.android.common.interfaces.c
    public void setExPassThroughContext(Map<String, String> map) {
        FragmentActivity activity = this.b.getActivity();
        if (activity instanceof com.aimi.android.common.interfaces.c) {
            ((com.aimi.android.common.interfaces.c) activity).setExPassThroughContext(map);
        }
    }

    @Override // com.aimi.android.common.interfaces.c
    public void setPassThroughContext(Map<String, String> map) {
        FragmentActivity activity = this.b.getActivity();
        if (activity instanceof com.aimi.android.common.interfaces.c) {
            ((com.aimi.android.common.interfaces.c) activity).setPassThroughContext(map);
        }
    }

    public c(BaseFragment baseFragment) {
        this.b = baseFragment;
    }

    @Override // com.aimi.android.common.interfaces.c
    public com.aimi.android.common.interfaces.c getEventTrackDelegate() {
        return com.aimi.android.common.interfaces.d.a(this);
    }
}
