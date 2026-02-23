package com.xunmeng.pinduoduo.timeline.new_moments.base;

import android.text.TextUtils;
import android.view.View;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.timeline.guidance.tipmanager.MomentsRedEnvelopeTipManager;
import java.util.HashSet;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class l implements com.xunmeng.pinduoduo.timeline.guidance.a.d {
    private View c;
    private Moment d;

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Set<String> o() {
        HashSet hashSet = new HashSet();
        hashSet.add(MomentsRedEnvelopeTipManager.class.getCanonicalName());
        return hashSet;
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public View p(String str) {
        if (TextUtils.equals(str, MomentsRedEnvelopeTipManager.class.getCanonicalName())) {
            return this.c;
        }
        return com.xunmeng.pinduoduo.timeline.guidance.a.e.a(this, str);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public boolean q(String str) {
        if (TextUtils.equals(str, MomentsRedEnvelopeTipManager.class.getCanonicalName())) {
            boolean z = false;
            if (1 != com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.d).h(m.f23884a).j(0))) {
                z = true;
            }
            return !z;
        }
        return com.xunmeng.pinduoduo.timeline.guidance.a.e.b(this, str);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Object r(String str) {
        if (TextUtils.equals(str, MomentsRedEnvelopeTipManager.class.getCanonicalName())) {
            return this.d;
        }
        return com.xunmeng.pinduoduo.timeline.guidance.a.e.c(this, str);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public String s(String str) {
        if (TextUtils.equals(str, MomentsRedEnvelopeTipManager.class.getCanonicalName())) {
            return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.d).h(n.f23885a).j(null);
        }
        return com.xunmeng.pinduoduo.timeline.guidance.a.e.d(this, str);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Object t(String str) {
        if (TextUtils.equals(str, MomentsRedEnvelopeTipManager.class.getCanonicalName())) {
            return this.d;
        }
        return com.xunmeng.pinduoduo.timeline.guidance.a.e.e(this, str);
    }

    public l a(View view) {
        this.c = view;
        return this;
    }

    public l b(Moment moment) {
        this.d = moment;
        return this;
    }
}
