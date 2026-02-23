package com.xunmeng.pinduoduo.timeline.presenter;

import android.util.Pair;
import com.xunmeng.pinduoduo.timeline.entity.MomentsGoodsListResponse;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.internal.BasePresenterImpl;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentsCommentGoodsPurchasedPresenter extends BasePresenterImpl<ba, TimelineInternalServiceImpl> implements au {
    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$queryPurchasedGoodsList$0$MomentsCommentGoodsPurchasedPresenter(boolean z, Pair pair) {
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
            ba baVar = (ba) this.mView;
            if (z) {
                if (momentsGoodsListResponse != null) {
                    i = 1;
                } else {
                    i = 2;
                }
            } else if (momentsGoodsListResponse != null) {
                i = 3;
            } else {
                i = 4;
            }
            baVar.t(momentsGoodsListResponse, b, i);
        }
    }

    public void queryPurchasedGoodsList(Object obj, int i, int i2, final boolean z) {
        if (this.serviceModel != 0) {
            ((TimelineInternalServiceImpl) this.serviceModel).queryPurchasedGoodsList(getTag(), false, i2, new ModuleServiceCallback(this, z) { // from class: com.xunmeng.pinduoduo.timeline.presenter.c

                /* renamed from: a  reason: collision with root package name */
                private final MomentsCommentGoodsPurchasedPresenter f24413a;
                private final boolean b;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj2) {
                    this.f24413a.lambda$queryPurchasedGoodsList$0$MomentsCommentGoodsPurchasedPresenter(this.b, (Pair) obj2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24413a = this;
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
