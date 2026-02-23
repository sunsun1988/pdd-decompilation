package com.xunmeng.pinduoduo.timeline.presenter;

import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.social.common.badge.NoticeEntity;
import com.xunmeng.pinduoduo.social.common.entity.HistoryEntranceInfo;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.ugc.UgcOutBean;
import com.xunmeng.pinduoduo.social.common.util.bn;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.entity.MomentAdditionModuleResponse;
import com.xunmeng.pinduoduo.timeline.entity.MomentListData;
import com.xunmeng.pinduoduo.timeline.entity.MomentsListResponse;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.internal.BasePresenterImpl;
import com.xunmeng.pinduoduo.timeline.presenter.MomentsPresenter;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;
import com.xunmeng.pinduoduo.timeline.service.da;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentsPresenter extends BasePresenterImpl<bf, TimelineInternalServiceImpl> implements ax {
    public static com.android.efix.a efixTag;
    private final boolean isEnableOptMomentsPresenter = da.A();
    private final int limit = com.xunmeng.pinduoduo.social.common.e.a.b.d();
    private MomentListData momentListData;
    private MomentListData tempMomentListData;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.presenter.MomentsPresenter$2  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass2 extends CMTCallback<MomentAdditionModuleResponse> {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f24392a;
        final /* synthetic */ Context b;
        final /* synthetic */ Map c;
        final /* synthetic */ boolean d;

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: f */
        public void onResponseSuccess(int i, final MomentAdditionModuleResponse momentAdditionModuleResponse) {
            if (!com.android.efix.d.c(new Object[]{new Integer(i), momentAdditionModuleResponse}, this, f24392a, false, 17387).f1422a && momentAdditionModuleResponse != null) {
                com.xunmeng.pinduoduo.timeline.b.ao.c(this.b, momentAdditionModuleResponse);
                ThreadPool threadPool = ThreadPool.getInstance();
                ThreadBiz threadBiz = ThreadBiz.PXQ;
                final Map map = this.c;
                final boolean z = this.d;
                threadPool.uiTask(threadBiz, "MomentsPresenter#requestAdditionModuleExtraData", new Runnable(this, momentAdditionModuleResponse, map, z) { // from class: com.xunmeng.pinduoduo.timeline.presenter.ah

                    /* renamed from: a  reason: collision with root package name */
                    private final MomentsPresenter.AnonymousClass2 f24402a;
                    private final MomentAdditionModuleResponse b;
                    private final Map c;
                    private final boolean d;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f24402a.g(this.b, this.c, this.d);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24402a = this;
                        this.b = momentAdditionModuleResponse;
                        this.c = map;
                        this.d = z;
                    }
                });
            }
        }

        AnonymousClass2(Context context, Map map, boolean z) {
            this.b = context;
            this.c = map;
            this.d = z;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void g(MomentAdditionModuleResponse momentAdditionModuleResponse, Map map, boolean z) {
            if (MomentsPresenter.this.mView != null) {
                ((bf) MomentsPresenter.this.mView).ak(momentAdditionModuleResponse.getCombineDataList(), momentAdditionModuleResponse.getAbTriggerList(), map, z);
            }
        }
    }

    private int getRecHistoryType(boolean z) {
        MomentsListResponse momentsListResponse;
        boolean z2;
        boolean z3 = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 17394);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        MomentListData momentListData = getMomentListData(z);
        if (momentListData != null) {
            momentsListResponse = momentListData.getTimelineData();
        } else {
            momentsListResponse = null;
        }
        if (momentsListResponse != null && !com.xunmeng.pinduoduo.social.common.util.a.c(momentsListResponse.getMomentList())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (momentListData != null && momentListData.getHistoryCursor() != null) {
            z3 = true;
        }
        if (z2) {
            return z3 ? 1 : 3;
        } else if (z3) {
            return 2;
        } else {
            return 4;
        }
    }

    private boolean hasMoreMoments(boolean z) {
        MomentsListResponse momentsListResponse;
        int i;
        boolean z2;
        boolean z3;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 17392);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        MomentListData momentListData = getMomentListData(z);
        String str = null;
        if (momentListData != null) {
            momentsListResponse = momentListData.getTimelineData();
        } else {
            momentsListResponse = null;
        }
        if (momentsListResponse != null) {
            i = momentsListResponse.getTimelineType();
        } else {
            i = 1;
        }
        if (i == 3) {
            JsonObject recCursor = momentsListResponse.getRecCursor();
            boolean isRequestHot = momentsListResponse.isRequestHot();
            if (recCursor == null && isRequestHot) {
                z3 = false;
            } else {
                z3 = true;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075l4\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z3), Integer.valueOf(i), recCursor, Boolean.valueOf(isRequestHot));
            return z3;
        } else if (i == 2) {
            JsonObject recCursor2 = momentsListResponse.getRecCursor();
            if (recCursor2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075lB\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Boolean.valueOf(z2), Integer.valueOf(i), recCursor2);
            return z2;
        } else {
            if (momentsListResponse != null) {
                str = momentsListResponse.getCursor();
            }
            boolean z4 = !TextUtils.isEmpty(str);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075lC\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Boolean.valueOf(z4), Integer.valueOf(i), str);
            return z4;
        }
    }

    private void onFirstLoadShow(Context context) {
        JsonObject jsonObject;
        List<com.xunmeng.pinduoduo.timeline.new_moments.d.ag> list;
        List<UgcOutBean> list2;
        JsonObject jsonObject2;
        HistoryEntranceInfo historyEntranceInfo;
        int i;
        if (com.android.efix.d.c(new Object[]{context}, this, efixTag, false, 17395).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075lE", "0");
        this.momentListData = this.tempMomentListData;
        com.xunmeng.pinduoduo.social.common.m.c.a().j(bn.a(context));
        bf bfVar = (bf) this.mView;
        MomentListData momentListData = this.momentListData;
        MomentsListResponse momentsListResponse = null;
        if (momentListData != null) {
            jsonObject = momentListData.getExtraParams();
        } else {
            jsonObject = null;
        }
        bfVar.W(jsonObject);
        bf bfVar2 = (bf) this.mView;
        MomentListData momentListData2 = this.momentListData;
        if (momentListData2 != null) {
            list = momentListData2.getModuleSectionModels();
        } else {
            list = null;
        }
        bfVar2.P(list);
        bf bfVar3 = (bf) this.mView;
        MomentListData momentListData3 = this.momentListData;
        if (momentListData3 != null) {
            list2 = momentListData3.getUgcOutBeans();
        } else {
            list2 = null;
        }
        bfVar3.V(list2);
        bf bfVar4 = (bf) this.mView;
        MomentListData momentListData4 = this.momentListData;
        if (momentListData4 != null) {
            jsonObject2 = momentListData4.getHistoryCursor();
        } else {
            jsonObject2 = null;
        }
        MomentListData momentListData5 = this.momentListData;
        if (momentListData5 != null) {
            historyEntranceInfo = momentListData5.getHistoryEntranceInfo();
        } else {
            historyEntranceInfo = null;
        }
        bfVar4.ar(jsonObject2, historyEntranceInfo);
        MomentListData momentListData6 = this.momentListData;
        if (momentListData6 != null) {
            momentsListResponse = momentListData6.getTimelineData();
        }
        bf bfVar5 = (bf) this.mView;
        if (momentsListResponse != null) {
            i = 1;
        } else {
            i = 2;
        }
        bfVar5.X(momentsListResponse, false, true, i);
        ((bf) this.mView).ac(this.momentListData);
    }

    private void setFriendSendList(List<User> list, boolean z) {
        MomentListData momentListData;
        if (!com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 17403).f1422a && (momentListData = getMomentListData(z)) != null) {
            momentListData.setFriendSendList(list);
            momentListData.setRequestFriendSend(true);
        }
    }

    public List<User> getFriendSendList() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 17401);
        if (c.f1422a) {
            return (List) c.b;
        }
        return (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.momentListData).h(o.f24425a).j(new ArrayList(0));
    }

    public JsonObject getHistoryCursor() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 17404);
        if (c.f1422a) {
            return (JsonObject) c.b;
        }
        return (JsonObject) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.momentListData).h(p.f24426a).j(null);
    }

    public HistoryEntranceInfo getHistoryEntranceInfo() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 17405);
        if (c.f1422a) {
            return (HistoryEntranceInfo) c.b;
        }
        return (HistoryEntranceInfo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.momentListData).h(q.f24427a).j(null);
    }

    public int getTimelineType() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 17406);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.momentListData).h(r.f24428a).h(s.f24429a).j(1));
    }

    public boolean hasMoreMoments() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 17393);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return hasMoreMoments(false);
    }

    public boolean isRequestHot() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 17407);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.momentListData).h(t.f24430a).h(u.f24431a).j(false));
    }

    public void loadMoreMoments(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, efixTag, false, 17390).f1422a) {
            return;
        }
        loadMoreMoments(context, false);
    }

    public void loadMoreMoments(Context context, boolean z) {
        MomentsListResponse momentsListResponse;
        String str;
        long j;
        int i = 1;
        if (com.android.efix.d.c(new Object[]{context, new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 17391).f1422a) {
            return;
        }
        MomentListData momentListData = getMomentListData(z);
        String str2 = null;
        if (momentListData != null) {
            momentsListResponse = momentListData.getTimelineData();
        } else {
            momentsListResponse = null;
        }
        if (momentsListResponse != null) {
            i = momentsListResponse.getTimelineType();
        }
        PLog.logI("MomentsPresenter", "loadMoreMoments isFirstLoad = " + z + ", timelineType = " + i, "0");
        if (i == 3) {
            JsonObject recCursor = momentsListResponse.getRecCursor();
            boolean isRequestHot = momentsListResponse.isRequestHot();
            if (recCursor != null && !isRequestHot) {
                requestRecMomentListV2(context, recCursor, z);
                return;
            }
            int recHistoryType = getRecHistoryType(z);
            if (recHistoryType == 4 && !momentListData.isRequestFriendSend()) {
                requestFriendSendList(context, z);
            } else {
                requestRecMallMomentList(context, recCursor, recHistoryType, z);
            }
        } else if (i == 2) {
            JsonObject recCursor2 = momentsListResponse.getRecCursor();
            if (recCursor2 != null) {
                requestRecMomentList(context, recCursor2, z);
            }
        } else {
            if (momentsListResponse != null) {
                str = momentsListResponse.getCursor();
            } else {
                str = null;
            }
            if (momentsListResponse != null) {
                j = momentsListResponse.getLastTimestamp();
            } else {
                j = 0;
            }
            long j2 = j;
            if (momentsListResponse != null) {
                str2 = momentsListResponse.getLastScid();
            }
            requestMomentList(context, j2, str, str2, this.limit, z);
        }
    }

    public void markMomentsUnread() {
        if (!com.android.efix.d.c(new Object[0], this, efixTag, false, 17396).f1422a && this.serviceModel != 0) {
            ((TimelineInternalServiceImpl) this.serviceModel).markMomentsUnread(getTag(), new ModuleServiceCallback(this) { // from class: com.xunmeng.pinduoduo.timeline.presenter.l

                /* renamed from: a  reason: collision with root package name */
                private final MomentsPresenter f24422a;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f24422a.lambda$markMomentsUnread$10$MomentsPresenter((JSONObject) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24422a = this;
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

    public void requestAdditionModuleExtraData(Context context, JSONObject jSONObject, Map<Integer, Integer> map, boolean z) {
        if (!com.android.efix.d.c(new Object[]{context, jSONObject, map, new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 17398).f1422a && this.serviceModel != 0) {
            ((TimelineInternalServiceImpl) this.serviceModel).requestAdditionModuleExtraData(context, jSONObject, new AnonymousClass2(context, map, z));
        }
    }

    public void requestFriendSendList(final Context context, final boolean z) {
        if (com.android.efix.d.c(new Object[]{context, new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 17400).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075md", "0");
        if (this.serviceModel != 0) {
            ((TimelineInternalServiceImpl) this.serviceModel).requestTlAggregateInfo(context, 1, 4, new ModuleServiceCallback(this, z, context) { // from class: com.xunmeng.pinduoduo.timeline.presenter.n

                /* renamed from: a  reason: collision with root package name */
                private final MomentsPresenter f24424a;
                private final boolean b;
                private final Context c;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f24424a.lambda$requestFriendSendList$13$MomentsPresenter(this.b, this.c, (String) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24424a = this;
                    this.b = z;
                    this.c = context;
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

    public void requestMomentList(final Context context, long j, String str, String str2, int i, final boolean z) {
        if (com.android.efix.d.c(new Object[]{context, new Long(j), str, str2, new Integer(i), new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 17382).f1422a) {
            return;
        }
        PLog.logI("MomentsPresenter", "requestMomentList timelineCursor = " + str + ", isFirstLoad = " + z, "0");
        if (this.serviceModel != 0) {
            if (this.isEnableOptMomentsPresenter) {
                ((TimelineInternalServiceImpl) this.serviceModel).requestMomentList(context, j, str, str2, i, new ModuleServiceCallback(this, z, context) { // from class: com.xunmeng.pinduoduo.timeline.presenter.j

                    /* renamed from: a  reason: collision with root package name */
                    private final MomentsPresenter f24420a;
                    private final boolean b;
                    private final Context c;

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onAction(Object obj) {
                        this.f24420a.lambda$requestMomentList$0$MomentsPresenter(this.b, this.c, (MomentsListResponse) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24420a = this;
                        this.b = z;
                        this.c = context;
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
            } else {
                ((TimelineInternalServiceImpl) this.serviceModel).requestMomentList(context, j, str, str2, i, new ModuleServiceCallback(this, z) { // from class: com.xunmeng.pinduoduo.timeline.presenter.k

                    /* renamed from: a  reason: collision with root package name */
                    private final MomentsPresenter f24421a;
                    private final boolean b;

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onAction(Object obj) {
                        this.f24421a.lambda$requestMomentList$1$MomentsPresenter(this.b, (MomentsListResponse) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24421a = this;
                        this.b = z;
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
    }

    public void requestMomentListWithAdditionModules(final Context context, String str, int i, final boolean z, int i2, List<UgcOutBean> list, JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{context, str, new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), new Integer(i2), list, jSONObject}, this, efixTag, false, 17389).f1422a) {
            return;
        }
        PLog.logI("MomentsPresenter", "requestMomentListWithAdditionModules sourceFrom = " + i + ", isUnAwareRefresh = " + z + ", requestScene = " + i2, "0");
        if (this.serviceModel != 0) {
            com.xunmeng.pinduoduo.social.common.apm.f.b().t();
            if (this.isEnableOptMomentsPresenter) {
                ((TimelineInternalServiceImpl) this.serviceModel).requestMomentListWidthAdditionModules(context, str, i, i2, list, jSONObject, new ModuleServiceCallback(this, z, context) { // from class: com.xunmeng.pinduoduo.timeline.presenter.af

                    /* renamed from: a  reason: collision with root package name */
                    private final MomentsPresenter f24400a;
                    private final boolean b;
                    private final Context c;

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onAction(Object obj) {
                        this.f24400a.lambda$requestMomentListWithAdditionModules$8$MomentsPresenter(this.b, this.c, (MomentListData) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24400a = this;
                        this.b = z;
                        this.c = context;
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onError(int i3, String str2) {
                        com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i3, str2);
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onError(int i3, String str2, String str3) {
                        com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i3, str2, str3);
                    }
                });
            } else {
                ((TimelineInternalServiceImpl) this.serviceModel).requestMomentListWidthAdditionModules(context, str, i, i2, list, jSONObject, new ModuleServiceCallback(this, z, context) { // from class: com.xunmeng.pinduoduo.timeline.presenter.ag

                    /* renamed from: a  reason: collision with root package name */
                    private final MomentsPresenter f24401a;
                    private final boolean b;
                    private final Context c;

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onAction(Object obj) {
                        this.f24401a.lambda$requestMomentListWithAdditionModules$9$MomentsPresenter(this.b, this.c, (MomentListData) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24401a = this;
                        this.b = z;
                        this.c = context;
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onError(int i3, String str2) {
                        com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i3, str2);
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onError(int i3, String str2, String str3) {
                        com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i3, str2, str3);
                    }
                });
            }
        }
    }

    public void requestRecMallMomentList(final Context context, JsonObject jsonObject, int i, final boolean z) {
        if (com.android.efix.d.c(new Object[]{context, jsonObject, new Integer(i), new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 17388).f1422a) {
            return;
        }
        PLog.logI("MomentsPresenter", "requestRecMallMomentList recCursor = " + jsonObject + ", recHistoryType = " + i + ", isFirstLoad = " + z, "0");
        if (this.serviceModel != 0) {
            if (this.isEnableOptMomentsPresenter) {
                ((TimelineInternalServiceImpl) this.serviceModel).requestRecMallMomentList(context, jsonObject, i, new ModuleServiceCallback(this, z, context) { // from class: com.xunmeng.pinduoduo.timeline.presenter.ad

                    /* renamed from: a  reason: collision with root package name */
                    private final MomentsPresenter f24398a;
                    private final boolean b;
                    private final Context c;

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onAction(Object obj) {
                        this.f24398a.lambda$requestRecMallMomentList$6$MomentsPresenter(this.b, this.c, (MomentsListResponse) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24398a = this;
                        this.b = z;
                        this.c = context;
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onError(int i2, String str) {
                        com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i2, str);
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onError(int i2, String str, String str2) {
                        com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i2, str, str2);
                    }
                });
            } else {
                ((TimelineInternalServiceImpl) this.serviceModel).requestRecMallMomentList(context, jsonObject, i, new ModuleServiceCallback(this, z) { // from class: com.xunmeng.pinduoduo.timeline.presenter.ae

                    /* renamed from: a  reason: collision with root package name */
                    private final MomentsPresenter f24399a;
                    private final boolean b;

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onAction(Object obj) {
                        this.f24399a.lambda$requestRecMallMomentList$7$MomentsPresenter(this.b, (MomentsListResponse) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24399a = this;
                        this.b = z;
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onError(int i2, String str) {
                        com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i2, str);
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onError(int i2, String str, String str2) {
                        com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i2, str, str2);
                    }
                });
            }
        }
    }

    public void requestRecMomentList(final Context context, JsonObject jsonObject, final boolean z) {
        if (com.android.efix.d.c(new Object[]{context, jsonObject, new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 17385).f1422a) {
            return;
        }
        PLog.logI("MomentsPresenter", "requestRecMomentList recCursor = " + jsonObject + ", isFirstLoad = " + z, "0");
        if (this.serviceModel != 0) {
            if (this.isEnableOptMomentsPresenter) {
                ((TimelineInternalServiceImpl) this.serviceModel).requestRecMomentList(context, jsonObject, new ModuleServiceCallback(this, z, context) { // from class: com.xunmeng.pinduoduo.timeline.presenter.v

                    /* renamed from: a  reason: collision with root package name */
                    private final MomentsPresenter f24432a;
                    private final boolean b;
                    private final Context c;

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onAction(Object obj) {
                        this.f24432a.lambda$requestRecMomentList$2$MomentsPresenter(this.b, this.c, (MomentsListResponse) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24432a = this;
                        this.b = z;
                        this.c = context;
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
            } else {
                ((TimelineInternalServiceImpl) this.serviceModel).requestRecMomentList(context, jsonObject, new ModuleServiceCallback(this, z) { // from class: com.xunmeng.pinduoduo.timeline.presenter.aa

                    /* renamed from: a  reason: collision with root package name */
                    private final MomentsPresenter f24395a;
                    private final boolean b;

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onAction(Object obj) {
                        this.f24395a.lambda$requestRecMomentList$3$MomentsPresenter(this.b, (MomentsListResponse) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24395a = this;
                        this.b = z;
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

    public void requestRecMomentListV2(final Context context, JsonObject jsonObject, final boolean z) {
        if (com.android.efix.d.c(new Object[]{context, jsonObject, new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 17386).f1422a) {
            return;
        }
        PLog.logI("MomentsPresenter", "requestRecMomentListV2 recCursor = " + jsonObject + ", isFirstLoad = " + z, "0");
        if (this.serviceModel != 0) {
            if (this.isEnableOptMomentsPresenter) {
                ((TimelineInternalServiceImpl) this.serviceModel).requestRecMomentListV2(context, jsonObject, new ModuleServiceCallback(this, z, context) { // from class: com.xunmeng.pinduoduo.timeline.presenter.ab

                    /* renamed from: a  reason: collision with root package name */
                    private final MomentsPresenter f24396a;
                    private final boolean b;
                    private final Context c;

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onAction(Object obj) {
                        this.f24396a.lambda$requestRecMomentListV2$4$MomentsPresenter(this.b, this.c, (MomentsListResponse) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24396a = this;
                        this.b = z;
                        this.c = context;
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
            } else {
                ((TimelineInternalServiceImpl) this.serviceModel).requestRecMomentListV2(context, jsonObject, new ModuleServiceCallback(this, z) { // from class: com.xunmeng.pinduoduo.timeline.presenter.ac

                    /* renamed from: a  reason: collision with root package name */
                    private final MomentsPresenter f24397a;
                    private final boolean b;

                    @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                    public void onAction(Object obj) {
                        this.f24397a.lambda$requestRecMomentListV2$5$MomentsPresenter(this.b, (MomentsListResponse) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24397a = this;
                        this.b = z;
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

    public void requestReviewTrendsPublishByPull(Context context, JSONObject jSONObject) {
        if (!com.android.efix.d.c(new Object[]{context, jSONObject}, this, efixTag, false, 17397).f1422a && this.serviceModel != 0) {
            ((TimelineInternalServiceImpl) this.serviceModel).requestReviewTrendsPublishByPull(context, jSONObject, new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.presenter.MomentsPresenter.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f24391a;

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: c */
                public void onResponseSuccess(int i, JSONObject jSONObject2) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), jSONObject2}, this, f24391a, false, 17381).f1422a) {
                        return;
                    }
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075lz\u0005\u0007%s", "0", jSONObject2);
                    if (MomentsPresenter.this.mView != null) {
                        if (jSONObject2 == null) {
                            jSONObject2 = new JSONObject();
                        }
                        boolean optBoolean = jSONObject2.optBoolean("is_success", false);
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075lG\u0005\u0007%s", "0", Boolean.valueOf(optBoolean));
                        ((bf) MomentsPresenter.this.mView).ae(optBoolean);
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    if (com.android.efix.d.c(new Object[]{exc}, this, f24391a, false, 17383).f1422a) {
                        return;
                    }
                    super.onFailure(exc);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075lH", "0");
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f24391a, false, 17384).f1422a) {
                        return;
                    }
                    super.onResponseError(i, httpError);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075lI", "0");
                }
            });
        }
    }

    public void requestTemplateInfoList(Context context, String str, Set<String> set) {
        if (!com.android.efix.d.c(new Object[]{context, str, set}, this, efixTag, false, 17399).f1422a && this.serviceModel != 0) {
            ((TimelineInternalServiceImpl) this.serviceModel).requestTemplateInfoList(context, str, set, new ModuleServiceCallback(this) { // from class: com.xunmeng.pinduoduo.timeline.presenter.m

                /* renamed from: a  reason: collision with root package name */
                private final MomentsPresenter f24423a;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f24423a.lambda$requestTemplateInfoList$12$MomentsPresenter((List) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24423a = this;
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

    public void setFriendSendList(List<User> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, efixTag, false, 17402).f1422a) {
            return;
        }
        setFriendSendList(list, false);
    }

    public void setMomentListData(MomentListData momentListData, boolean z) {
        boolean z2 = false;
        if (com.android.efix.d.c(new Object[]{momentListData, new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 23934).f1422a) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("setMomentListData data != null is ");
        if (momentListData != null) {
            z2 = true;
        }
        sb.append(z2);
        sb.append(", is3MinCache = ");
        sb.append(z);
        PLog.logI("MomentsPresenter", sb.toString(), "0");
        this.momentListData = momentListData;
    }

    private MomentListData getMomentListData(boolean z) {
        if (z) {
            return this.tempMomentListData;
        }
        return this.momentListData;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$requestFriendSendList$13$MomentsPresenter(boolean z, Context context, String str) {
        JSONException e;
        List<User> list;
        JSONObject optJSONObject;
        if (this.mView != 0) {
            List<User> arrayList = new ArrayList<>(0);
            if (str != null && !TextUtils.isEmpty(str)) {
                try {
                    optJSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(str).optJSONObject("apply_user_list_response");
                } catch (JSONException e2) {
                    e = e2;
                    list = arrayList;
                }
                if (optJSONObject != null) {
                    list = JSONFormatUtils.fromJson2List(optJSONObject.optString("list"), User.class);
                    try {
                        PLog.logI("MomentsPresenter", "requestFriendSendList: request send List size = " + com.xunmeng.pinduoduo.aop_defensor.l.u(list), "0");
                    } catch (JSONException e3) {
                        e = e3;
                        ThrowableExtension.printStackTrace(e);
                        PLog.logE(com.pushsdk.a.d, "\u0005\u00075mg", "0");
                        arrayList = list;
                        setFriendSendList(arrayList, z);
                        loadMoreMoments(context, z);
                    }
                    arrayList = list;
                } else {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075mf", "0");
                }
            }
            setFriendSendList(arrayList, z);
            loadMoreMoments(context, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$requestMomentList$0$MomentsPresenter(boolean z, Context context, MomentsListResponse momentsListResponse) {
        boolean z2;
        int i;
        boolean z3;
        int i2;
        if (this.mView == 0) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("requestMomentList response != null is ");
        if (momentsListResponse != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        sb.append(", momentListSize = ");
        if (momentsListResponse != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.u(momentsListResponse.getMomentList());
        } else {
            i = 0;
        }
        sb.append(i);
        sb.append(", momentListData != null is ");
        if (getMomentListData(z) != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        sb.append(z3);
        sb.append(", isFirstLoad = ");
        sb.append(z);
        PLog.logI("MomentsPresenter", sb.toString(), "0");
        if (momentsListResponse != null) {
            MomentListData momentListData = getMomentListData(z);
            if (momentListData != null && momentListData.getTimelineData() != null) {
                MomentsListResponse timelineData = momentListData.getTimelineData();
                timelineData.getMomentList().addAll(momentsListResponse.getMomentList());
                timelineData.getMomentSectionModels().addAll(momentsListResponse.getMomentSectionModels());
                timelineData.setLastTimestamp(momentsListResponse.getLastTimestamp());
                timelineData.setLastScid(momentsListResponse.getLastScid());
                timelineData.setCursor(momentsListResponse.getCursor());
            }
            if (z) {
                if (com.xunmeng.pinduoduo.social.common.util.a.c(momentsListResponse.getMomentList()) && hasMoreMoments()) {
                    loadMoreMoments(context, true);
                    return;
                } else {
                    onFirstLoadShow(context);
                    return;
                }
            }
            ((bf) this.mView).X(momentsListResponse, false, false, 3);
            return;
        }
        bf bfVar = (bf) this.mView;
        if (z) {
            i2 = 2;
        } else {
            i2 = 4;
        }
        bfVar.X(null, false, z, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$requestMomentList$1$MomentsPresenter(boolean z, MomentsListResponse momentsListResponse) {
        int i;
        if (this.mView != 0) {
            bf bfVar = (bf) this.mView;
            if (z) {
                if (momentsListResponse != null) {
                    i = 1;
                } else {
                    i = 2;
                }
            } else if (momentsListResponse != null) {
                i = 3;
            } else {
                i = 4;
            }
            bfVar.X(momentsListResponse, false, false, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$requestMomentListWithAdditionModules$8$MomentsPresenter(boolean z, Context context, MomentListData momentListData) {
        if (this.mView == 0) {
            return;
        }
        boolean z2 = false;
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(momentListData).h(x.f24434a).h(y.f24435a).h(z.f24436a).j(0));
        StringBuilder sb = new StringBuilder();
        sb.append("requestMomentListWithAdditionModules isUnAwareRefresh = ");
        sb.append(z);
        sb.append(", momentListData != null is ");
        if (momentListData != null) {
            z2 = true;
        }
        sb.append(z2);
        sb.append(", momentListSize = ");
        sb.append(b);
        PLog.logI("MomentsPresenter", sb.toString(), "0");
        int i = 2;
        if (momentListData != null) {
            MomentsListResponse timelineData = momentListData.getTimelineData();
            if (z) {
                com.xunmeng.pinduoduo.timeline.b.at.e(momentListData.getTimelineAdditionList(), (bf) this.mView);
                bf bfVar = (bf) this.mView;
                if (timelineData != null) {
                    i = 1;
                }
                bfVar.X(timelineData, true, true, i);
                return;
            }
            this.tempMomentListData = momentListData;
            if (timelineData != null && com.xunmeng.pinduoduo.social.common.util.a.c(timelineData.getMomentList()) && hasMoreMoments(true)) {
                loadMoreMoments(context, true);
                return;
            } else {
                onFirstLoadShow(context);
                return;
            }
        }
        ((bf) this.mView).X(null, z, true, 2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$requestMomentListWithAdditionModules$9$MomentsPresenter(boolean z, Context context, MomentListData momentListData) {
        if (this.mView == 0) {
            return;
        }
        int i = 2;
        if (momentListData != null) {
            MomentsListResponse timelineData = momentListData.getTimelineData();
            if (!z) {
                com.xunmeng.pinduoduo.social.common.m.c.a().j(bn.a(context));
                ((bf) this.mView).W(momentListData.getExtraParams());
                ((bf) this.mView).P(momentListData.getModuleSectionModels());
                ((bf) this.mView).V(momentListData.getUgcOutBeans());
                ((bf) this.mView).ar(momentListData.getHistoryCursor(), momentListData.getHistoryEntranceInfo());
            } else {
                com.xunmeng.pinduoduo.timeline.b.at.e(momentListData.getTimelineAdditionList(), (bf) this.mView);
            }
            bf bfVar = (bf) this.mView;
            if (timelineData != null) {
                i = 1;
            }
            bfVar.X(timelineData, z, true, i);
            if (!z) {
                ((bf) this.mView).ac(momentListData);
                return;
            }
            return;
        }
        ((bf) this.mView).X(null, z, true, 2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$requestRecMallMomentList$6$MomentsPresenter(boolean z, Context context, MomentsListResponse momentsListResponse) {
        boolean z2;
        int i;
        boolean z3;
        int i2;
        if (this.mView == 0) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("requestRecMallMomentList response != null is ");
        if (momentsListResponse != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        sb.append(", momentListSize = ");
        if (momentsListResponse != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.u(momentsListResponse.getMomentList());
        } else {
            i = 0;
        }
        sb.append(i);
        sb.append(", momentListData != null is ");
        if (getMomentListData(z) != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        sb.append(z3);
        sb.append(", isFirstLoad = ");
        sb.append(z);
        PLog.logI("MomentsPresenter", sb.toString(), "0");
        if (momentsListResponse != null) {
            MomentListData momentListData = getMomentListData(z);
            if (momentListData != null && momentListData.getTimelineData() != null) {
                MomentsListResponse timelineData = momentListData.getTimelineData();
                timelineData.getMomentList().addAll(momentsListResponse.getMomentList());
                timelineData.getMomentSectionModels().addAll(momentsListResponse.getMomentSectionModels());
                timelineData.setRecCursor(momentsListResponse.getRecCursor());
                timelineData.setRequestHot(momentsListResponse.isRequestHot());
            }
            if (z) {
                if (com.xunmeng.pinduoduo.social.common.util.a.c(momentsListResponse.getMomentList()) && hasMoreMoments()) {
                    loadMoreMoments(context, true);
                    return;
                } else {
                    onFirstLoadShow(context);
                    return;
                }
            }
            ((bf) this.mView).X(momentsListResponse, false, false, 3);
            return;
        }
        bf bfVar = (bf) this.mView;
        if (z) {
            i2 = 2;
        } else {
            i2 = 4;
        }
        bfVar.X(null, false, z, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$requestRecMallMomentList$7$MomentsPresenter(boolean z, MomentsListResponse momentsListResponse) {
        int i;
        if (this.mView != 0) {
            bf bfVar = (bf) this.mView;
            if (z) {
                if (momentsListResponse != null) {
                    i = 1;
                } else {
                    i = 2;
                }
            } else if (momentsListResponse != null) {
                i = 3;
            } else {
                i = 4;
            }
            bfVar.X(momentsListResponse, false, false, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$requestRecMomentList$2$MomentsPresenter(boolean z, Context context, MomentsListResponse momentsListResponse) {
        boolean z2;
        int i;
        boolean z3;
        int i2;
        if (this.mView == 0) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("requestRecMomentList response != null is ");
        if (momentsListResponse != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        sb.append(", momentListSize = ");
        if (momentsListResponse != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.u(momentsListResponse.getMomentList());
        } else {
            i = 0;
        }
        sb.append(i);
        sb.append(", momentListData != null is ");
        if (getMomentListData(z) != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        sb.append(z3);
        sb.append(", isFirstLoad = ");
        sb.append(z);
        PLog.logI("MomentsPresenter", sb.toString(), "0");
        if (momentsListResponse != null) {
            MomentListData momentListData = getMomentListData(z);
            if (momentListData != null && momentListData.getTimelineData() != null) {
                MomentsListResponse timelineData = momentListData.getTimelineData();
                timelineData.getMomentList().addAll(momentsListResponse.getMomentList());
                timelineData.getMomentSectionModels().addAll(momentsListResponse.getMomentSectionModels());
                timelineData.setRecCursor(momentsListResponse.getRecCursor());
            }
            if (z) {
                if (com.xunmeng.pinduoduo.social.common.util.a.c(momentsListResponse.getMomentList()) && hasMoreMoments()) {
                    loadMoreMoments(context, true);
                    return;
                } else {
                    onFirstLoadShow(context);
                    return;
                }
            }
            ((bf) this.mView).X(momentsListResponse, false, false, 3);
            return;
        }
        bf bfVar = (bf) this.mView;
        if (z) {
            i2 = 2;
        } else {
            i2 = 4;
        }
        bfVar.X(null, false, z, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$requestRecMomentList$3$MomentsPresenter(boolean z, MomentsListResponse momentsListResponse) {
        int i;
        if (this.mView != 0) {
            bf bfVar = (bf) this.mView;
            if (z) {
                if (momentsListResponse != null) {
                    i = 1;
                } else {
                    i = 2;
                }
            } else if (momentsListResponse != null) {
                i = 3;
            } else {
                i = 4;
            }
            bfVar.X(momentsListResponse, false, false, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$requestRecMomentListV2$4$MomentsPresenter(boolean z, Context context, MomentsListResponse momentsListResponse) {
        boolean z2;
        int i;
        boolean z3;
        int i2;
        if (this.mView == 0) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("requestRecMomentListV2 response != null is ");
        if (momentsListResponse != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        sb.append(", momentListSize = ");
        if (momentsListResponse != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.u(momentsListResponse.getMomentList());
        } else {
            i = 0;
        }
        sb.append(i);
        sb.append(", momentListData != null is ");
        if (getMomentListData(z) != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        sb.append(z3);
        sb.append(", isFirstLoad = ");
        sb.append(z);
        PLog.logI("MomentsPresenter", sb.toString(), "0");
        if (momentsListResponse != null) {
            MomentListData momentListData = getMomentListData(z);
            if (momentListData != null && momentListData.getTimelineData() != null) {
                MomentsListResponse timelineData = momentListData.getTimelineData();
                timelineData.getMomentList().addAll(momentsListResponse.getMomentList());
                timelineData.getMomentSectionModels().addAll(momentsListResponse.getMomentSectionModels());
                timelineData.setRecCursor(momentsListResponse.getRecCursor());
            }
            if (z) {
                if (com.xunmeng.pinduoduo.social.common.util.a.c(momentsListResponse.getMomentList()) && hasMoreMoments()) {
                    loadMoreMoments(context, true);
                    return;
                } else {
                    onFirstLoadShow(context);
                    return;
                }
            }
            ((bf) this.mView).X(momentsListResponse, false, false, 3);
            return;
        }
        bf bfVar = (bf) this.mView;
        if (z) {
            i2 = 2;
        } else {
            i2 = 4;
        }
        bfVar.X(null, false, z, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$requestRecMomentListV2$5$MomentsPresenter(boolean z, MomentsListResponse momentsListResponse) {
        int i;
        if (this.mView != 0) {
            bf bfVar = (bf) this.mView;
            if (z) {
                if (momentsListResponse != null) {
                    i = 1;
                } else {
                    i = 2;
                }
            } else if (momentsListResponse != null) {
                i = 3;
            } else {
                i = 4;
            }
            bfVar.X(momentsListResponse, false, false, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$requestTemplateInfoList$11$MomentsPresenter(List list) {
        if (this.mView != 0 && !com.xunmeng.pinduoduo.social.common.util.a.c(list)) {
            ((bf) this.mView).ap(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$markMomentsUnread$10$MomentsPresenter(JSONObject jSONObject) {
        if (com.xunmeng.pinduoduo.timeline.b.ap.ao()) {
            boolean A = com.xunmeng.pinduoduo.social.common.util.y.A();
            if (com.xunmeng.pinduoduo.timeline.b.ap.aN()) {
                NoticeEntity noticeEntity = com.xunmeng.pinduoduo.timeline.badge.a.m().e;
                if (A && noticeEntity != null) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075mP", "0");
                } else {
                    com.xunmeng.pinduoduo.timeline.b.aw.r(0, 4);
                }
            } else if (A) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075mP", "0");
            } else {
                com.xunmeng.pinduoduo.timeline.b.aw.r(0, 4);
            }
        } else {
            com.xunmeng.pinduoduo.timeline.b.aw.r(0, 4);
        }
        if (this.mView != 0) {
            ((bf) this.mView).ab();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$requestTemplateInfoList$12$MomentsPresenter(final List list) {
        ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "MomentsPresenter#requestTemplateInfoList", new Runnable(this, list) { // from class: com.xunmeng.pinduoduo.timeline.presenter.w

            /* renamed from: a  reason: collision with root package name */
            private final MomentsPresenter f24433a;
            private final List b;

            @Override // java.lang.Runnable
            public void run() {
                this.f24433a.lambda$requestTemplateInfoList$11$MomentsPresenter(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24433a = this;
                this.b = list;
            }
        });
    }

    public MomentListData getMomentListData() {
        return this.momentListData;
    }
}
