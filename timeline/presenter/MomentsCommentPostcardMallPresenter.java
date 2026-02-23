package com.xunmeng.pinduoduo.timeline.presenter;

import android.util.Pair;
import com.xunmeng.pinduoduo.timeline.entity.MomentsMallListResponse;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.internal.BasePresenterImpl;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentsCommentPostcardMallPresenter extends BasePresenterImpl<bc, TimelineInternalServiceImpl> implements av {
    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$queryFavoriteMallList$0$MomentsCommentPostcardMallPresenter(boolean z, Pair pair) {
        MomentsMallListResponse momentsMallListResponse;
        int b;
        int i;
        if (this.mView != 0) {
            if (pair == null) {
                momentsMallListResponse = null;
            } else {
                momentsMallListResponse = (MomentsMallListResponse) pair.first;
            }
            if (pair == null) {
                b = 0;
            } else {
                b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) pair.second);
            }
            bc bcVar = (bc) this.mView;
            if (z) {
                if (momentsMallListResponse != null) {
                    i = 1;
                } else {
                    i = 2;
                }
            } else if (momentsMallListResponse != null) {
                i = 3;
            } else {
                i = 4;
            }
            bcVar.t(momentsMallListResponse, b, i);
        }
    }

    public void queryFavoriteMallList(Object obj, int i, int i2, final boolean z) {
        if (this.serviceModel != 0) {
            ((TimelineInternalServiceImpl) this.serviceModel).queryFavoriteMallList(getTag(), i, i2, new ModuleServiceCallback(this, z) { // from class: com.xunmeng.pinduoduo.timeline.presenter.f

                /* renamed from: a  reason: collision with root package name */
                private final MomentsCommentPostcardMallPresenter f24416a;
                private final boolean b;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj2) {
                    this.f24416a.lambda$queryFavoriteMallList$0$MomentsCommentPostcardMallPresenter(this.b, (Pair) obj2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24416a = this;
                    this.b = z;
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i3, String str) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i3, str);
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i3, String str, String str2) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i3, str, str2);
                }
            });
        }
    }
}
