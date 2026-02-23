package com.xunmeng.pinduoduo.timeline.presenter;

import android.content.Context;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.timeline.b.bl;
import com.xunmeng.pinduoduo.timeline.entity.MomentResp;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import com.xunmeng.pinduoduo.timeline.entity.PublishBroadcastModuleData;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.internal.BasePresenterImpl;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentsProfilePresenter extends BasePresenterImpl<be, TimelineInternalServiceImpl> {
    private boolean profileInfoGotten = false;

    public void requestFirstPageSilent(Context context, String str, boolean z, String str2, String str3, int i) {
        if (this.serviceModel != 0) {
            ((TimelineInternalServiceImpl) this.serviceModel).requestMomentUserProfileFirstPage(context, str, z, str2, com.xunmeng.pinduoduo.social.common.e.a.b.d(), true, str3, i, false, new ModuleServiceCallback(this) { // from class: com.xunmeng.pinduoduo.timeline.presenter.al

                /* renamed from: a  reason: collision with root package name */
                private final MomentsProfilePresenter f24406a;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f24406a.lambda$requestFirstPageSilent$3$MomentsProfilePresenter((MomentsUserProfileInfo) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24406a = this;
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i2, String str4) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i2, str4);
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i2, String str4, String str5) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i2, str4, str5);
                }
            });
        }
    }

    public void requestMomentList(Context context, long j, String str, String str2, boolean z, int i, final boolean z2) {
        if (this.serviceModel != 0) {
            ((TimelineInternalServiceImpl) this.serviceModel).requestMyMomentList(context, j, str, str2, z, i, new ModuleServiceCallback(this, z2) { // from class: com.xunmeng.pinduoduo.timeline.presenter.ai

                /* renamed from: a  reason: collision with root package name */
                private final MomentsProfilePresenter f24403a;
                private final boolean b;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f24403a.lambda$requestMomentList$0$MomentsProfilePresenter(this.b, (MomentResp) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24403a = this;
                    this.b = z2;
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i2, String str3) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i2, str3);
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i2, String str3, String str4) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i2, str3, str4);
                }
            });
        }
    }

    public void requestOtherMomentList(Context context, long j, String str, String str2, boolean z, int i, final boolean z2) {
        if (this.serviceModel != 0) {
            ((TimelineInternalServiceImpl) this.serviceModel).requestOtherMomentList(context, j, str, str2, z, i, new ModuleServiceCallback(this, z2) { // from class: com.xunmeng.pinduoduo.timeline.presenter.aj

                /* renamed from: a  reason: collision with root package name */
                private final MomentsProfilePresenter f24404a;
                private final boolean b;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f24404a.lambda$requestOtherMomentList$1$MomentsProfilePresenter(this.b, (MomentResp) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24404a = this;
                    this.b = z2;
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i2, String str3) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i2, str3);
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i2, String str3, String str4) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i2, str3, str4);
                }
            });
        }
    }

    public void requestUserMomentFirstPageInfo(Context context, String str, boolean z, String str2, int i, boolean z2, String str3, int i2, boolean z3) {
        if (this.serviceModel != 0) {
            ((TimelineInternalServiceImpl) this.serviceModel).requestMomentUserProfileFirstPage(context, str, z, str2, i, z2, str3, i2, z3, new ModuleServiceCallback(this) { // from class: com.xunmeng.pinduoduo.timeline.presenter.ak

                /* renamed from: a  reason: collision with root package name */
                private final MomentsProfilePresenter f24405a;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f24405a.lambda$requestUserMomentFirstPageInfo$2$MomentsProfilePresenter((MomentsUserProfileInfo) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24405a = this;
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i3, String str4) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i3, str4);
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i3, String str4, String str5) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i3, str4, str5);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$requestFirstPageSilent$3$MomentsProfilePresenter(MomentsUserProfileInfo momentsUserProfileInfo) {
        if (this.mView != 0) {
            ((be) this.mView).X(momentsUserProfileInfo);
            ((be) this.mView).ak((PublishBroadcastModuleData) com.xunmeng.pinduoduo.arch.foundation.b.f.c(momentsUserProfileInfo).h(ap.f24409a).j(null));
        }
        this.profileInfoGotten = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$requestMomentList$0$MomentsProfilePresenter(boolean z, MomentResp momentResp) {
        int i;
        if (this.mView != 0) {
            be beVar = (be) this.mView;
            if (z) {
                if (momentResp != null) {
                    i = 1;
                } else {
                    i = 2;
                }
            } else if (momentResp != null) {
                i = 3;
            } else {
                i = 4;
            }
            beVar.Y(momentResp, false, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$requestOtherMomentList$1$MomentsProfilePresenter(boolean z, MomentResp momentResp) {
        int i;
        if (this.mView != 0) {
            be beVar = (be) this.mView;
            if (z) {
                if (momentResp != null) {
                    i = 1;
                } else {
                    i = 2;
                }
            } else if (momentResp != null) {
                i = 3;
            } else {
                i = 4;
            }
            beVar.Y(momentResp, false, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$requestUserMomentFirstPageInfo$2$MomentsProfilePresenter(MomentsUserProfileInfo momentsUserProfileInfo) {
        if (this.mView != 0) {
            ((be) this.mView).W(momentsUserProfileInfo, false);
            ((be) this.mView).ak((PublishBroadcastModuleData) com.xunmeng.pinduoduo.arch.foundation.b.f.c(momentsUserProfileInfo).h(aq.f24410a).j(null));
        }
        this.profileInfoGotten = true;
    }

    public void requestEditPopup(Fragment fragment, String str, final ModuleServiceCallback<JSONObject> moduleServiceCallback) {
        Object obj;
        if (fragment == null) {
            return;
        }
        Context context = fragment.getContext();
        if (!com.xunmeng.pinduoduo.timeline.b.ax.c(str)) {
            PLog.logI(TAG, "\u0005\u00075lJ", "0");
            return;
        }
        HttpCall.Builder builder = HttpCall.get();
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        builder.tag(obj).url(com.xunmeng.pinduoduo.timeline.constant.b.b()).method("get").header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.presenter.MomentsProfilePresenter.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(jSONObject);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }
        }).build().execute();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$loadProfileCache$5$MomentsProfilePresenter(String str, final long j, final Context context, com.xunmeng.pinduoduo.amui.cache.a aVar) {
        aVar.h(bl.a(str), new com.xunmeng.pinduoduo.amui.cache.l<String>() { // from class: com.xunmeng.pinduoduo.timeline.presenter.MomentsProfilePresenter.1
            @Override // com.xunmeng.pinduoduo.amui.cache.l
            public void b() {
                PLog.logI(MomentsProfilePresenter.TAG, "\u0005\u00075lQ\u0005\u0007%s", "0", Long.valueOf(com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) - j));
            }

            @Override // com.xunmeng.pinduoduo.amui.cache.l
            /* renamed from: f */
            public void a(String str2) {
                String str3 = MomentsProfilePresenter.TAG;
                PLog.logI(str3, "loadMomentUserProfile cache is " + str2, "0");
                if (!TextUtils.isEmpty(str2) && !MomentsProfilePresenter.this.profileInfoGotten) {
                    try {
                        PLog.logI(MomentsProfilePresenter.TAG, "\u0005\u00075lp\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(TimeStamp.getRealLocalTime().longValue() - j), Boolean.valueOf(MomentsProfilePresenter.this.profileInfoGotten));
                        MomentsUserProfileInfo momentsUserProfileInfo = (MomentsUserProfileInfo) JSONFormatUtils.fromJson(str2, MomentsUserProfileInfo.class);
                        if (momentsUserProfileInfo != null && !com.xunmeng.pinduoduo.social.common.util.a.c(momentsUserProfileInfo.getList())) {
                            com.xunmeng.pinduoduo.timeline.b.av.c(momentsUserProfileInfo.getList());
                            momentsUserProfileInfo.setMomentSectionModels(com.xunmeng.pinduoduo.timeline.b.be.g(context, momentsUserProfileInfo.getList()));
                        }
                        if (MomentsProfilePresenter.this.mView != null) {
                            ((be) MomentsProfilePresenter.this.mView).W(momentsUserProfileInfo, true);
                            ((be) MomentsProfilePresenter.this.mView).ak((PublishBroadcastModuleData) com.xunmeng.pinduoduo.arch.foundation.b.f.c(momentsUserProfileInfo).h(ar.f24411a).j(null));
                        }
                    } catch (Exception e) {
                        ThrowableExtension.printStackTrace(e);
                    }
                }
            }
        });
    }

    public void loadProfileCache(final Context context, final String str) {
        if (TextUtils.isEmpty(str)) {
            PLog.logI(TAG, "\u0005\u00075lx", "0");
            return;
        }
        final long c = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
        PLog.logI(TAG, "\u0005\u00075ly\u0005\u0007%s", "0", Long.valueOf(c));
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(context).h(am.f24407a).h(an.f24408a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, str, c, context) { // from class: com.xunmeng.pinduoduo.timeline.presenter.ao
            private final MomentsProfilePresenter b;
            private final String c;
            private final long d;
            private final Context e;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.lambda$loadProfileCache$5$MomentsProfilePresenter(this.c, this.d, this.e, (com.xunmeng.pinduoduo.amui.cache.a) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = str;
                this.d = c;
                this.e = context;
            }
        });
    }
}
