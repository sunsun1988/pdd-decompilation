package com.xunmeng.pinduoduo.timeline.presenter;

import android.util.Pair;
import com.xunmeng.pinduoduo.timeline.entity.MomentsGoodsListResponse;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.internal.BasePresenterImpl;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentsCommentGoodsSearchPresenter extends BasePresenterImpl<bb, TimelineInternalServiceImpl> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$queryCommentsGoodsList$0$MomentsCommentGoodsSearchPresenter(boolean z, Pair pair) {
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
            bb bbVar = (bb) this.mView;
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
            bbVar.m(momentsGoodsListResponse, b, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$queryNewCommentsGoodsList$1$MomentsCommentGoodsSearchPresenter(String str, Pair pair) {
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
            bb bbVar = (bb) this.mView;
            if (str == null) {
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
            bbVar.m(momentsGoodsListResponse, b, i);
        }
    }

    public void queryCommentsGoodsList(String str, int i, final boolean z) {
        if (this.serviceModel != 0) {
            ((TimelineInternalServiceImpl) this.serviceModel).queryCommentsGoodsList(str, i, getTag(), new ModuleServiceCallback(this, z) { // from class: com.xunmeng.pinduoduo.timeline.presenter.d

                /* renamed from: a  reason: collision with root package name */
                private final MomentsCommentGoodsSearchPresenter f24414a;
                private final boolean b;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f24414a.lambda$queryCommentsGoodsList$0$MomentsCommentGoodsSearchPresenter(this.b, (Pair) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24414a = this;
                    this.b = z;
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i2, String str2) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i2, str2);
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i2, String str2, String str3) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i2, str2, str3);
                }
            });
        }
    }

    public void queryNewCommentsGoodsList(String str, final String str2, boolean z, String str3) {
        if (this.serviceModel != 0) {
            ((TimelineInternalServiceImpl) this.serviceModel).queryNewCommentsGoodsList(str, str2, z, str3, getTag(), new ModuleServiceCallback(this, str2) { // from class: com.xunmeng.pinduoduo.timeline.presenter.e

                /* renamed from: a  reason: collision with root package name */
                private final MomentsCommentGoodsSearchPresenter f24415a;
                private final String b;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f24415a.lambda$queryNewCommentsGoodsList$1$MomentsCommentGoodsSearchPresenter(this.b, (Pair) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24415a = this;
                    this.b = str2;
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str4) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str4);
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str4, String str5) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str4, str5);
                }
            });
        }
    }
}
