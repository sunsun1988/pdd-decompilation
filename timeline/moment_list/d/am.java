package com.xunmeng.pinduoduo.timeline.moment_list.d;

import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.timeline.entity.MomentsListResponse;
import com.xunmeng.pinduoduo.timeline.moment_list.base.BaseMomentListChildFragment;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class am extends com.xunmeng.pinduoduo.timeline.moment_list.base.f {
    public MomentsListResponse l;
    public int m;
    private String v;
    private Boolean w;
    private int x;

    static /* synthetic */ int p(am amVar) {
        int i = amVar.m;
        amVar.m = i - 1;
        return i;
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_list.base.f
    public void e(JSONObject jSONObject) {
        if (jSONObject != null && com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.b).h(ap.f23735a).j(false))) {
            String optString = jSONObject.optString("broadcast_sn");
            PLog.logI("MomentsHistoryController", "deleteMoment: broadcastSn = " + optString, "0");
            com.xunmeng.pinduoduo.timeline.c.j J = this.b.J();
            if (J instanceof com.xunmeng.pinduoduo.timeline.moment_list.a.b) {
                ((com.xunmeng.pinduoduo.timeline.moment_list.a.b) J).av(optString);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_list.base.h
    public void i(final boolean z) {
        PLog.logI("MomentsHistoryController", "loadData: loadMore = " + z, "0");
        if (z && com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.l).h(an.f23733a).j(null) == null) {
            this.b.L(new ArrayList(0), false, false);
            return;
        }
        JsonObject jsonObject = new JsonObject();
        try {
            jsonObject.addProperty("init_comment_num", Integer.valueOf(com.xunmeng.pinduoduo.social.common.e.a.b.g()));
            jsonObject.addProperty("init_quote_num", Integer.valueOf(com.xunmeng.pinduoduo.social.common.e.a.b.c()));
            if (z) {
                jsonObject.addProperty("first_page", (Boolean) false);
                JsonObject jsonObject2 = (JsonObject) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.l).h(ao.f23734a).j(null);
                if (jsonObject2 != null) {
                    jsonObject.add("cursor", jsonObject2);
                }
            } else {
                jsonObject.addProperty("first_page", (Boolean) true);
                String str = this.v;
                if (str != null && !TextUtils.isEmpty(str)) {
                    jsonObject.add("cursor", (JsonElement) com.xunmeng.pinduoduo.apm.common.utils.g.d(this.v, JsonObject.class));
                }
            }
        } catch (Exception e) {
            PLog.e("MomentsHistoryController", "loadData", e);
        }
        HttpCall.get().method("POST").tag(this.b.requestTag()).url(com.xunmeng.pinduoduo.timeline.constant.b.aY()).header(com.xunmeng.pinduoduo.aj.c.b()).params(jsonObject.toString()).callback(new CMTCallback<MomentsListResponse>() { // from class: com.xunmeng.pinduoduo.timeline.moment_list.d.am.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, MomentsListResponse momentsListResponse) {
                PLog.logI("MomentsHistoryController", "loadData: onResponseSuccess code = " + i, "0");
                am.this.l = momentsListResponse;
                if (momentsListResponse != null) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("loadData: onResponseSuccess, recCursor = ");
                    sb.append(momentsListResponse.getRecCursor());
                    sb.append(", momentSize = ");
                    boolean z2 = false;
                    sb.append(com.xunmeng.pinduoduo.arch.foundation.b.f.c(momentsListResponse.getMomentList()).h(aq.f23736a).j(0));
                    PLog.logI("MomentsHistoryController", sb.toString(), "0");
                    if (!com.xunmeng.pinduoduo.social.common.util.a.c(momentsListResponse.getMomentList())) {
                        com.xunmeng.pinduoduo.social.common.util.ai.a(momentsListResponse.getMomentList(), 36);
                    }
                    if (am.this.n()) {
                        if (momentsListResponse.getRecCursor() != null && com.xunmeng.pinduoduo.social.common.util.a.c(momentsListResponse.getMomentList()) && am.this.m > 0) {
                            am.p(am.this);
                            am.this.i(true);
                            return;
                        }
                        am.this.o();
                        BaseMomentListChildFragment baseMomentListChildFragment = am.this.b;
                        List<Moment> momentList = momentsListResponse.getMomentList();
                        if (momentsListResponse.getRecCursor() != null) {
                            z2 = true;
                        }
                        baseMomentListChildFragment.L(momentList, z2, !z);
                        return;
                    }
                    BaseMomentListChildFragment baseMomentListChildFragment2 = am.this.b;
                    List<Moment> momentList2 = momentsListResponse.getMomentList();
                    if (momentsListResponse.getRecCursor() != null) {
                        z2 = true;
                    }
                    baseMomentListChildFragment2.L(momentList2, z2, !z);
                    return;
                }
                am.this.o();
                am.this.b.O(-1);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075hu", "0");
                am.this.b.O(-1);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                int error_code;
                PLog.logI("MomentsHistoryController", "loadData: onResponseError code = " + i + ", httpError = " + httpError, "0");
                BaseMomentListChildFragment baseMomentListChildFragment = am.this.b;
                if (httpError == null) {
                    error_code = -1;
                } else {
                    error_code = httpError.getError_code();
                }
                baseMomentListChildFragment.O(error_code);
            }
        }).build().execute();
    }

    public boolean n() {
        if (this.w == null) {
            this.w = Boolean.valueOf(com.xunmeng.pinduoduo.timeline.b.ap.aF());
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(this.w);
    }

    public void o() {
        this.m = this.x;
    }

    public am(BaseMomentListChildFragment baseMomentListChildFragment, JSONObject jSONObject) {
        super(baseMomentListChildFragment, jSONObject);
        this.x = com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("timeline.rec_history_auto_load_cnt", GalerieService.APPID_OTHERS), 10);
        this.m = 10;
        if (jSONObject != null) {
            this.v = jSONObject.optString("algo_history_timeline_info");
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_list.base.f
    public void f(LoadingFooterHolder loadingFooterHolder) {
        loadingFooterHolder.setNoMoreViewText(ImString.get(R.string.app_timeline_moments_rec_history_footer_hint));
        loadingFooterHolder.getNoMoreView().setPadding(0, 0, 0, ScreenUtil.dip2px(8.0f));
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_list.base.h
    public void h(View view) {
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_list.base.f
    public int d() {
        return 3;
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_list.base.h
    public int j() {
        return 90;
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_list.base.h
    public String k() {
        return "131255";
    }
}
