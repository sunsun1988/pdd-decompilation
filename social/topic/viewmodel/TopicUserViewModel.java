package com.xunmeng.pinduoduo.social.topic.viewmodel;

import android.arch.lifecycle.LiveData;
import android.arch.lifecycle.MutableLiveData;
import android.arch.lifecycle.o;
import com.xunmeng.pinduoduo.social.topic.base.k;
import com.xunmeng.pinduoduo.social.topic.e.l;
import com.xunmeng.pinduoduo.social.topic.entity.TopicResponse;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TopicUserViewModel extends BaseTopicViewModel<l> {
    private LiveData<com.xunmeng.pinduoduo.social.common.vo.b<TopicResponse>> T = new MutableLiveData();

    @Override // com.xunmeng.pinduoduo.social.topic.base.BaseViewModel
    public boolean C(long j) {
        this.N = null;
        return super.C(j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ LiveData S(k kVar) {
        return ((l) this.z).a(kVar.f22406a, this.N);
    }

    public LiveData<com.xunmeng.pinduoduo.social.common.vo.b<TopicResponse>> R() {
        LiveData<com.xunmeng.pinduoduo.social.common.vo.b<TopicResponse>> a2 = o.a(F(), new android.arch.a.c.a(this) { // from class: com.xunmeng.pinduoduo.social.topic.viewmodel.g
            private final TopicUserViewModel b;

            @Override // android.arch.a.c.a
            public Object a(Object obj) {
                return this.b.S((k) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.T = a2;
        return a2;
    }
}
