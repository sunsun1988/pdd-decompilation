package com.xunmeng.pinduoduo.timeline.presenter;

import android.content.Context;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.timeline.entity.MomentResp;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.internal.BasePresenterImpl;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;
import java.util.List;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentsDetailPresenter extends BasePresenterImpl<bd, TimelineInternalServiceImpl> implements aw {
    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$requestMomentsDetail$0$MomentsDetailPresenter(MomentResp momentResp) {
        if (this.mView != 0 && momentResp != null) {
            PLog.logI("MomentsDetailPresenter", "requestMomentsDetail: resp = " + momentResp, "0");
            ((bd) this.mView).P(momentResp);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$requestTemplateInfoList$1$MomentsDetailPresenter(List list) {
        if (this.mView != 0 && !com.xunmeng.pinduoduo.social.common.util.a.c(list)) {
            ((bd) this.mView).Q(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$requestTemplateInfoList$2$MomentsDetailPresenter(final List list) {
        com.xunmeng.pinduoduo.social.common.h.a.a(new Runnable(this, list) { // from class: com.xunmeng.pinduoduo.timeline.presenter.i

            /* renamed from: a  reason: collision with root package name */
            private final MomentsDetailPresenter f24419a;
            private final List b;

            @Override // java.lang.Runnable
            public void run() {
                this.f24419a.lambda$requestTemplateInfoList$1$MomentsDetailPresenter(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24419a = this;
                this.b = list;
            }
        }, "MomentsDetailPresenter#requestTemplateInfoList");
    }

    public void requestMomentsDetail(Context context, String str, long j, String str2, boolean z) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("scid", str);
        jsonObject.addProperty("timestamp", Long.valueOf(j));
        jsonObject.addProperty("broadcast_sn", str2);
        jsonObject.addProperty("init_comment_num", Integer.valueOf(com.xunmeng.pinduoduo.social.common.e.a.b.i()));
        jsonObject.addProperty("init_quote_num", Integer.valueOf(com.xunmeng.pinduoduo.social.common.e.a.b.c()));
        jsonObject.addProperty("contact_permission", Boolean.valueOf(com.xunmeng.pinduoduo.social.common.util.b.c(context)));
        jsonObject.addProperty("from_push", Boolean.valueOf(z));
        jsonObject.addProperty("has_unpublished_album", (Boolean) false);
        if (this.serviceModel != 0) {
            ((TimelineInternalServiceImpl) this.serviceModel).requestMomentsDetailPage(getTag(), jsonObject.toString(), new ModuleServiceCallback(this) { // from class: com.xunmeng.pinduoduo.timeline.presenter.g

                /* renamed from: a  reason: collision with root package name */
                private final MomentsDetailPresenter f24417a;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f24417a.lambda$requestMomentsDetail$0$MomentsDetailPresenter((MomentResp) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24417a = this;
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str3) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str3);
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str3, String str4) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str3, str4);
                }
            });
        }
    }

    public void requestTemplateInfoList(Context context, String str, Set<String> set) {
        if (this.serviceModel != 0) {
            ((TimelineInternalServiceImpl) this.serviceModel).requestTemplateInfoList(context, str, set, new ModuleServiceCallback(this) { // from class: com.xunmeng.pinduoduo.timeline.presenter.h

                /* renamed from: a  reason: collision with root package name */
                private final MomentsDetailPresenter f24418a;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f24418a.lambda$requestTemplateInfoList$2$MomentsDetailPresenter((List) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24418a = this;
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str2) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str2);
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str2, String str3) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str2, str3);
                }
            });
        }
    }
}
