package com.xunmeng.pinduoduo.timeline.presenter;

import android.util.Pair;
import com.xunmeng.pinduoduo.timeline.entity.MomentsGoodsListResponse;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.internal.BasePresenterImpl;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentsCommentGoodsBrowseHistoryPresenter extends BasePresenterImpl<ay, TimelineInternalServiceImpl> implements as {
    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$queryGoodsBrowseHistoryList$0$MomentsCommentGoodsBrowseHistoryPresenter(Pair pair) {
        MomentsGoodsListResponse momentsGoodsListResponse;
        int b;
        int i;
        if (this.mView != 0) {
            if (pair == null) {
                momentsGoodsListResponse = null;
            } else {
                momentsGoodsListResponse = (MomentsGoodsListResponse) pair.first;
            }
            if (pair == null) {
                b = 0;
            } else {
                b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) pair.second);
            }
            ay ayVar = (ay) this.mView;
            if (momentsGoodsListResponse != null) {
                i = 1;
            } else {
                i = 2;
            }
            ayVar.t(momentsGoodsListResponse, b, i);
        }
    }

    public void queryGoodsBrowseHistoryList(Object obj) {
        if (this.serviceModel != 0) {
            ((TimelineInternalServiceImpl) this.serviceModel).queryBrowseHistoryList(getTag(), new ModuleServiceCallback(this) { // from class: com.xunmeng.pinduoduo.timeline.presenter.a

                /* renamed from: a  reason: collision with root package name */
                private final MomentsCommentGoodsBrowseHistoryPresenter f24394a;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj2) {
                    this.f24394a.lambda$queryGoodsBrowseHistoryList$0$MomentsCommentGoodsBrowseHistoryPresenter((Pair) obj2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24394a = this;
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str);
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str, String str2) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str, str2);
                }
            });
        }
    }
}
