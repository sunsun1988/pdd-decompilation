package com.xunmeng.pinduoduo.social.common.search.a;

import com.xunmeng.pinduoduo.timeline.extension.friends.TimelineFriend;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i extends a {
    @Override // com.xunmeng.pinduoduo.social.common.search.a.a
    public String c() {
        if (this.f22101a != null) {
            return this.f22101a.getSelfIntroduction();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.social.common.search.a.a
    public List<TimelineFriend.PinyinEntity> d() {
        if (this.f22101a != null) {
            return this.f22101a.getSelfIntroductionPinyin();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.social.common.search.a.a
    public List<TimelineFriend.PinyinEntity> e(int i) {
        if ((i & 16) == 0) {
            return null;
        }
        return d();
    }

    @Override // com.xunmeng.pinduoduo.social.common.search.a.a
    public void f(String str) {
        if (this.f22101a != null) {
            this.f22101a.getMatchedWord().setMatchedSelfIntroduction(str);
        }
    }
}
