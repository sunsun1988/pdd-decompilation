package com.xunmeng.pinduoduo.glide.monitor;

import android.text.TextUtils;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.glide.config.model.GlideOptimizeParams;
import com.xunmeng.pinduoduo.msg_floating.data.FloatingData;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ImageMonitorParams {
    private static final String VALUE_EMPTY = "empty";
    private final com.bumptech.glide.load.b.b businessOptions;
    private String result;
    private int screenWidthPixels;

    private String downloadOnlyDesc() {
        if (this.businessOptions.l) {
            return "true";
        }
        return "false";
    }

    private String getBusinessDiskCacheStrategy() {
        if (this.businessOptions.ag != null) {
            return this.businessOptions.ag.getTypeName();
        }
        return VALUE_EMPTY;
    }

    private String getImageFormat() {
        if (this.businessOptions.ad != null) {
            return this.businessOptions.ad;
        }
        return VALUE_EMPTY;
    }

    private String getRealDiskCacheStrategy() {
        if (this.businessOptions.ah != null) {
            return this.businessOptions.ah.getTypeName();
        }
        return VALUE_EMPTY;
    }

    private String getRequestBeginTimes() {
        return this.businessOptions.E + com.pushsdk.a.d;
    }

    private String getRequestUrl() {
        return this.businessOptions.aD;
    }

    private long getResourceSize() {
        long j = this.businessOptions.aS;
        if (j <= 0) {
            return this.businessOptions.Z;
        }
        return j;
    }

    private String getResourceType() {
        if (this.businessOptions.ab != null) {
            return this.businessOptions.ab;
        }
        return VALUE_EMPTY;
    }

    private boolean isReachScreenWidthLimitTimes() {
        if (this.screenWidthPixels == 0 || this.businessOptions.N == 0 || !this.businessOptions.v || this.businessOptions.N / this.screenWidthPixels < GlideOptimizeParams.getInstance().getScreenWidthTimes()) {
            return false;
        }
        return true;
    }

    private boolean isReachViewWidthLimitTimes() {
        if (this.businessOptions.N == 0 || this.businessOptions.J == 0 || !this.businessOptions.v || this.businessOptions.N / this.businessOptions.J < GlideOptimizeParams.getInstance().getViewWidthTimes()) {
            return false;
        }
        return true;
    }

    private String stageDesc() {
        long j = this.businessOptions.e;
        if (j >= 0 && j < 150) {
            return "launch";
        }
        if (j >= 150 && j < 300) {
            return "close_launch";
        }
        return FloatingData.BIZ_TYPE_NORMAL;
    }

    public boolean checkValid() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        if (this.businessOptions.F >= 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.businessOptions.am >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && this.businessOptions.an >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 && this.businessOptions.ao >= 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4 && this.businessOptions.as >= 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5 && this.businessOptions.at >= 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6 && this.businessOptions.aw >= 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (z7 && this.businessOptions.ax >= 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (z8 && this.businessOptions.aT >= 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9 && this.businessOptions.aV >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && this.businessOptions.aq >= 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 && this.businessOptions.ar >= 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12 && this.businessOptions.ap >= 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (z13 && this.businessOptions.aY >= 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (z14 && this.businessOptions.aZ >= 0) {
            z15 = true;
        } else {
            z15 = false;
        }
        if (z15 && this.businessOptions.ba >= 0) {
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16 && this.businessOptions.bb >= 0) {
            return true;
        }
        return false;
    }

    public Map<String, Long> getLongMap() {
        HashMap hashMap = new HashMap(64);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_requestBeginTimes", Long.valueOf(this.businessOptions.E));
        if (this.businessOptions.E > 1) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_beginInterval", Long.valueOf(this.businessOptions.F));
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_startLoadToBegin", Long.valueOf(this.businessOptions.am));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_beginToSizeReady", Long.valueOf(this.businessOptions.an));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_submitToDecodeFromCache", Long.valueOf(this.businessOptions.ao));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_decodeFromCacheToOnLoadFailed", Long.valueOf(this.businessOptions.as));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_submitToDecodeFromSource", Long.valueOf(this.businessOptions.at));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_loadData", Long.valueOf(this.businessOptions.aw));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_cdnCost", Long.valueOf(this.businessOptions.aE));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_findComponent", Long.valueOf(this.businessOptions.ax));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_writeSource", Long.valueOf(this.businessOptions.aT));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_writeResult", Long.valueOf(this.businessOptions.aV));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_diskFirstOpen", Long.valueOf(this.businessOptions.aq));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_diskGet", Long.valueOf(this.businessOptions.ar));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "loadId", Long.valueOf(this.businessOptions.e));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "diskIo", Long.valueOf(this.businessOptions.ap));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "decode", Long.valueOf(this.businessOptions.aY));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "transform", Long.valueOf(this.businessOptions.aZ));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "threadSwitch", Long.valueOf(this.businessOptions.ba));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "total", Long.valueOf(this.businessOptions.bb));
        if (!TextUtils.isEmpty(getRequestUrl())) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "dns", Long.valueOf(this.businessOptions.aL));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "connect", Long.valueOf(this.businessOptions.aM));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "tlsConnect", Long.valueOf(this.businessOptions.aN));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "latency", Long.valueOf(this.businessOptions.aP));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "receive", Long.valueOf(this.businessOptions.aQ));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_responseCode", Long.valueOf(this.businessOptions.aR));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_netTimes", Long.valueOf(this.businessOptions.ay));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "request_dispatch", Long.valueOf(this.businessOptions.au));
        }
        if (this.businessOptions.ae >= 1) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "frameCount", Long.valueOf(this.businessOptions.ae));
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "resourceSize", Long.valueOf(getResourceSize()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "originWidth", Long.valueOf(this.businessOptions.Q));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "originHeight", Long.valueOf(this.businessOptions.R));
        if (this.businessOptions.t != this.businessOptions.u) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "oldQuality", Long.valueOf(this.businessOptions.t));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "expQuality", Long.valueOf(this.businessOptions.u));
        }
        if (!TextUtils.isEmpty(this.businessOptions.ai)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_pdicFailedCode", Long.valueOf(this.businessOptions.aj));
        }
        if (this.businessOptions.b > 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_bizId", Long.valueOf(this.businessOptions.b));
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_cacheKeyWidth", Long.valueOf(this.businessOptions.H));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_cacheKeyHeight", Long.valueOf(this.businessOptions.I));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_sampleSize", Long.valueOf(this.businessOptions.T));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_decodeWidth", Long.valueOf(this.businessOptions.L));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_decodeHeight", Long.valueOf(this.businessOptions.M));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_displayWidth", Long.valueOf(this.businessOptions.N));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_displayHeight", Long.valueOf(this.businessOptions.O));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_viewWidth", Long.valueOf(this.businessOptions.J));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_viewHeight", Long.valueOf(this.businessOptions.K));
        if (isReachScreenWidthLimitTimes()) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_screenWidthTimes", Long.valueOf(GlideOptimizeParams.getInstance().getScreenWidthTimes()));
        }
        if (isReachViewWidthLimitTimes()) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_viewWidthTimes", Long.valueOf(GlideOptimizeParams.getInstance().getViewWidthTimes()));
        }
        if (this.businessOptions.bd >= 1) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_onExceptionTimes", Long.valueOf(this.businessOptions.bd));
        }
        return hashMap;
    }

    public String getResult() {
        String str = this.result;
        if (str == null) {
            return VALUE_EMPTY;
        }
        return str;
    }

    public Map<String, String> getStrMap() {
        HashMap hashMap = new HashMap(16);
        if (this.businessOptions.A != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "originUrl", this.businessOptions.A);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "rewriteUrl", this.businessOptions.B);
        if (this.businessOptions.aD != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "requestUrl", this.businessOptions.aD);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_dnsParseType", this.businessOptions.aG);
        }
        if (!TextUtils.isEmpty(this.businessOptions.ak)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "transformId", this.businessOptions.ak);
        }
        if (!TextUtils.isEmpty(this.businessOptions.aI)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "protocol", this.businessOptions.aI);
        }
        if (this.businessOptions.r != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pageSN", this.businessOptions.r);
        }
        if (!TextUtils.isEmpty(this.businessOptions.bB())) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_bizInfo", this.businessOptions.bB());
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_resourceType", getResourceType());
        if (i.c()) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_isPNetBad", "true");
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_isReloadDecode", String.valueOf(this.businessOptions.h));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_reloadDecodeResult", String.valueOf(this.businessOptions.i));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_asyncWriteSource", String.valueOf(this.businessOptions.aU));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_asyncWriteResult", String.valueOf(this.businessOptions.aW));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_isSupportLocal", String.valueOf(this.businessOptions.bt));
        Exception exc = this.businessOptions.bu;
        if (exc != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_fallbackException", exc.toString());
        }
        if (!TextUtils.isEmpty(this.businessOptions.az)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_netLibrary", this.businessOptions.az);
        }
        if (!TextUtils.isEmpty(this.businessOptions.aA)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_netLibraryReason", this.businessOptions.aA);
        }
        if (!TextUtils.isEmpty(this.businessOptions.aH)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_dnsIps", this.businessOptions.aH);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "reuseConn", String.valueOf(this.businessOptions.aO));
        if (!TextUtils.isEmpty(this.businessOptions.aB)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_allUsedDomains", this.businessOptions.aB);
        }
        if (!TextUtils.isEmpty(this.businessOptions.aC)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_cdnMonitorCodes", this.businessOptions.aC);
        }
        if (!TextUtils.isEmpty(this.businessOptions.aF)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_remoteIp", this.businessOptions.aF);
        }
        if (!TextUtils.isEmpty(this.businessOptions.aJ)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_connectE", this.businessOptions.aJ);
        }
        if (!TextUtils.isEmpty(this.businessOptions.aK)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_callE", this.businessOptions.aK);
        }
        if (!TextUtils.isEmpty(this.businessOptions.ai)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_pdicFailedM", this.businessOptions.ai);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_pdicFailedUrl", this.businessOptions.B);
        }
        if (!TextUtils.isEmpty(this.businessOptions.bc)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_finallyFailedE", this.businessOptions.bc);
        }
        if (this.businessOptions.c != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_businessType", this.businessOptions.c);
        }
        if (com.xunmeng.pinduoduo.glide.config.d.c().B()) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_isUseGifLib", String.valueOf(com.xunmeng.pinduoduo.glide.e.a.l(NewBaseApplication.getContext(), "giflib")));
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_abRelationCache", String.valueOf(com.xunmeng.pinduoduo.glide.config.d.c().C()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_tryRelationCache", String.valueOf(this.businessOptions.br));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_hitRelationCache", String.valueOf(this.businessOptions.bs));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_relationCacheUrl", this.businessOptions.bq);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_ipStack", String.valueOf(this.businessOptions.bj));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_cdnCacheStatus", this.businessOptions.av);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "h3Url", this.businessOptions.bv);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "loadThumbnailResult", this.businessOptions.bk);
        return hashMap;
    }

    public Map<String, String> getTagsMap() {
        HashMap hashMap = new HashMap(8);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "sourceType", com.xunmeng.pinduoduo.glide.util.d.a(this.businessOptions.ab));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "imageFormat", getImageFormat());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "result", getResult());
        if (this.businessOptions.v) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, Consts.DOMAIN, com.xunmeng.basiccomponent.cdn.j.f.c(this.businessOptions.A));
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_diskCacheType", getBusinessDiskCacheStrategy());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_realDiskCacheType", getRealDiskCacheStrategy());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_downloadOnly", downloadOnlyDesc());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_process", com.xunmeng.pinduoduo.glide.util.b.b());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_stage", stageDesc());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "a_beginTimes", getRequestBeginTimes());
        return hashMap;
    }

    public String toString() {
        return "ImageMonitorParams tagsMap:" + getTagsMap().toString() + ", strMap:" + getStrMap().toString() + ", longMap:" + getLongMap().toString();
    }

    public ImageMonitorParams(com.bumptech.glide.load.b.b bVar) {
        this.businessOptions = bVar;
    }

    public void setResult(String str) {
        this.result = str;
    }

    public void setScreenWidthPixels(int i) {
        this.screenWidthPixels = i;
    }

    public com.bumptech.glide.load.b.b getBusinessOptions() {
        return this.businessOptions;
    }
}
