package com.xunmeng.pinduoduo.mall.comment;

import android.os.Bundle;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.mvp.MvpBasePresenter;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.mall.c.ah;
import com.xunmeng.pinduoduo.mall.entity.MallCommentAnonymous;
import com.xunmeng.pinduoduo.mall.entity.MallCommentInfoEntity;
import com.xunmeng.pinduoduo.mall.entity.am;
import com.xunmeng.pinduoduo.mall.entity.ao;
import com.xunmeng.pinduoduo.util.ImString;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class u implements MvpBasePresenter<v> {
    private static final List<MallCommentInfoEntity.CommentEntity> n = new ArrayList();

    /* renamed from: a  reason: collision with root package name */
    public v f17534a;
    private ao m;

    public static void d(List<MallCommentInfoEntity.CommentEntity> list) {
        if (list != null && !list.isEmpty()) {
            e();
            n.addAll(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void e() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073U3", "0");
        n.clear();
    }

    public static void j(BaseFragment baseFragment, int i, final MallCommentInfoEntity.CommentEntity commentEntity, final int i2, String str, final com.xunmeng.pinduoduo.mall.d.a aVar) {
        String str2;
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(commentEntity.getReviewId())) {
            str2 = commentEntity.getReviewId();
        } else {
            str2 = com.pushsdk.a.d;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "review_id", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "update_type", String.valueOf(i));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "msn", str);
        String r = ah.r(hashMap);
        PLog.logI("MallCommentPresenter", "handleAnonymousComment Url " + r, "0");
        HttpCall.get().method("GET").tag(baseFragment.requestTag()).url(r).header(com.xunmeng.pinduoduo.t.a.c()).callback(new CMTCallback<MallCommentAnonymous>() { // from class: com.xunmeng.pinduoduo.mall.comment.u.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i3, MallCommentAnonymous mallCommentAnonymous) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073Uv", "0");
                com.xunmeng.pinduoduo.mall.d.a.this.l(mallCommentAnonymous, commentEntity, i2);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                super.onEndCall();
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073V0", "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073Uw", "0");
                ToastUtil.showCustomToast(ImString.get(R.string.app_mall_comment_anonymous_result_failed));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i3, HttpError httpError) {
                super.onResponseError(i3, httpError);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073Uw", "0");
                ToastUtil.showCustomToast(ImString.get(R.string.app_mall_comment_anonymous_result_failed));
            }
        }).build().execute();
    }

    public static void l(BaseFragment baseFragment, String str, String str2, int i, String str3, final int i2, final com.xunmeng.pinduoduo.mall.d.a aVar) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_id", str2);
        }
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "review_id", str);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page", "1");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "size", String.valueOf(i));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, Consts.PAGE_SOURCE, "1");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_sn", "31284");
        if (!TextUtils.isEmpty(str3)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "append_id", str3);
        }
        String z = ah.z(hashMap);
        if (baseFragment != null) {
            HttpCall.get().method("GET").tag(baseFragment.requestTag()).url(z).header(com.xunmeng.pinduoduo.t.a.c()).callback(new CMTCallback<com.xunmeng.pinduoduo.mall.entity.b>() { // from class: com.xunmeng.pinduoduo.mall.comment.u.3
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: c */
                public void onResponseSuccess(int i3, com.xunmeng.pinduoduo.mall.entity.b bVar) {
                    if (bVar == null) {
                        return;
                    }
                    com.xunmeng.pinduoduo.mall.d.a.this.m(bVar, i2);
                }
            }).build().execute();
        }
    }

    private HttpCall.Builder o(final am amVar) {
        String m;
        BaseFragment baseFragment;
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mall_id", this.m.d());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "msn", this.m.e());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page", String.valueOf(amVar.k()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "size", String.valueOf(10));
        if (amVar.p() == 2) {
            if (!TextUtils.isEmpty(amVar.m())) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "cursor", amVar.m());
            }
            m = ah.n(hashMap);
        } else {
            if (!TextUtils.isEmpty(this.m.f())) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_id", this.m.f());
            }
            if (!TextUtils.isEmpty(amVar.q())) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "list_id", amVar.q());
            }
            if (!TextUtils.isEmpty(amVar.r())) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "refer_page_sn", amVar.r());
            }
            if (!TextUtils.isEmpty(amVar.l())) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "label_id", amVar.l());
            }
            if (!TextUtils.isEmpty(amVar.n())) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "label_name", amVar.n());
            }
            m = ah.m(hashMap);
        }
        WeakReference<BaseFragment> j = amVar.j();
        Object obj = null;
        if (j != null) {
            baseFragment = j.get();
        } else {
            baseFragment = null;
        }
        HttpCall.Builder method = HttpCall.get().method("GET");
        if (baseFragment != null) {
            obj = baseFragment.requestTag();
        }
        return method.tag(obj).url(m).header(com.xunmeng.pinduoduo.t.a.c()).callback(new com.xunmeng.pinduoduo.router.preload.c<MallCommentInfoEntity>() { // from class: com.xunmeng.pinduoduo.mall.comment.u.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, MallCommentInfoEntity mallCommentInfoEntity) {
                u.this.f17534a.i(mallCommentInfoEntity, amVar.k(), amVar.l());
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                super.onEndCall();
                u.this.f17534a.k();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                u.this.f17534a.j(-1, amVar.o());
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                u.this.f17534a.j(i, amVar.o());
            }
        });
    }

    public void i(BaseFragment baseFragment, int i, MallCommentInfoEntity.CommentEntity commentEntity, int i2) {
        j(baseFragment, i, commentEntity, i2, this.m.e(), this.f17534a);
    }

    public void k(BaseFragment baseFragment, String str, String str2, int i, String str3, int i2) {
        l(baseFragment, str, str2, i, str3, i2, this.f17534a);
    }

    public void g(am amVar) {
        BaseFragment baseFragment;
        HttpCall.Builder o;
        WeakReference<BaseFragment> j = amVar.j();
        if (j != null) {
            baseFragment = j.get();
        } else {
            baseFragment = null;
        }
        if (baseFragment != null && (o = o(amVar)) != null) {
            o.build().execute();
        }
    }

    public void h(am amVar, Bundle bundle) {
        HttpCall.Builder o = o(amVar);
        if (o != null && bundle != null) {
            o.priority(Integer.MAX_VALUE);
            bundle.putString("route_preload_id", "app_mall_loadMallComment");
            com.xunmeng.pinduoduo.router.preload.d.b(bundle, o);
        }
    }

    @Override // com.aimi.android.common.mvp.MvpBasePresenter
    /* renamed from: b */
    public void attachView(v vVar) {
        this.f17534a = vVar;
    }

    @Override // com.aimi.android.common.mvp.MvpBasePresenter
    public void detachView(boolean z) {
    }

    public void f(ao aoVar) {
        this.m = aoVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<MallCommentInfoEntity.CommentEntity> c() {
        return n;
    }
}
