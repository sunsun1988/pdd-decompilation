package com.xunmeng.pinduoduo.social.topic.viewmodel;

import android.arch.lifecycle.LiveData;
import android.arch.lifecycle.o;
import com.xunmeng.pinduoduo.social.topic.e.k;
import com.xunmeng.pinduoduo.social.topic.entity.TopicResponse;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TopicUserProfileViewModel extends BaseTopicViewModel<k> {
    private String U;

    @Override // com.xunmeng.pinduoduo.social.topic.base.BaseViewModel
    public boolean C(long j) {
        this.N = null;
        return super.C(j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ LiveData T(com.xunmeng.pinduoduo.social.topic.base.k kVar) {
        return ((k) this.z).a(kVar.f22406a, this.U, this.N);
    }

    public LiveData<com.xunmeng.pinduoduo.social.common.vo.b<TopicResponse>> R() {
        return o.a(F(), new android.arch.a.c.a(this) { // from class: com.xunmeng.pinduoduo.social.topic.viewmodel.f
            private final TopicUserProfileViewModel b;

            @Override // android.arch.a.c.a
            public Object a(Object obj) {
                return this.b.T((com.xunmeng.pinduoduo.social.topic.base.k) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    public void S(String str) {
        this.U = str;
    }
}
