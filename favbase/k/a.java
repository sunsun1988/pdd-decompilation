package com.xunmeng.pinduoduo.favbase.k;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.util.ActivityToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.config.GoodsConfig;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.favbase.FavListAdapter;
import com.xunmeng.pinduoduo.favbase.entity.RecEntity;
import com.xunmeng.pinduoduo.favbase.model.FavListModel;
import com.xunmeng.pinduoduo.favbase.model.i;
import com.xunmeng.pinduoduo.router.preload.c;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.CommonListIdProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public String f15153a;
    public int b;
    public int c;
    public boolean d = true;
    public FavListAdapter e;
    public boolean f;
    private FavListModel l;
    private CommonListIdProvider m;

    public void g() {
        this.b = 0;
        this.d = true;
        this.c = GoodsConfig.getPageSize();
        this.m.generateListId();
        this.f15153a = this.m.getListId();
    }

    public void i(List<Object> list, boolean z, i iVar) {
        j(list, z, iVar, null, false);
    }

    public void j(List<Object> list, boolean z, i iVar, Bundle bundle, boolean z2) {
        k(list, z, iVar, null, false, false);
    }

    public void h(i iVar) {
        i(new ArrayList(), false, iVar);
    }

    public void k(final List<Object> list, final boolean z, final i iVar, Bundle bundle, boolean z2, final boolean z3) {
        if (this.f) {
            return;
        }
        this.f = true;
        if (com.xunmeng.pinduoduo.favbase.n.a.b("fav_list") && bundle != null) {
            String string = bundle.getString("pre_fav_load_param_rec_list_id");
            if (!TextUtils.isEmpty(string)) {
                this.f15153a = string;
            }
            b.m(this.b, this.c, this.f15153a, bundle, new c<RecEntity>() { // from class: com.xunmeng.pinduoduo.favbase.k.a.1
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: f */
                public void onResponseSuccess(int i, RecEntity recEntity) {
                    boolean z4;
                    boolean z5;
                    if (recEntity != null) {
                        i iVar2 = iVar;
                        if (iVar2 != null) {
                            iVar2.h = false;
                        }
                        ArrayList arrayList = new ArrayList();
                        if (a.this.b == 0 && !z3) {
                            List list2 = list;
                            if (list2 != null && l.u(list2) > 0) {
                                a.this.e.t(list, z);
                            }
                            arrayList.add(4);
                        }
                        a.this.b += a.this.c;
                        Iterator V = l.V(recEntity.getList());
                        boolean z6 = false;
                        while (V.hasNext()) {
                            Goods goods = (Goods) V.next();
                            if (goods != null) {
                                arrayList.add(goods);
                                z6 = true;
                            }
                        }
                        FavListAdapter favListAdapter = a.this.e;
                        if (a.this.b == a.this.c && !z3) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z3 && z6) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        favListAdapter.v(arrayList, false, z4, z5);
                        a.this.d = !arrayList.isEmpty();
                        if (!a.this.d) {
                            a.this.e.x(false);
                        }
                    }
                    a.this.e.stopLoadingMore(true);
                    i iVar3 = iVar;
                    if (iVar3 != null) {
                        iVar3.k(a.this);
                    }
                    a.this.f = false;
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    List list2;
                    super.onFailure(exc);
                    a.this.e.stopLoadingMore(false);
                    ActivityToastUtil.showActivityToast((Activity) a.this.e.b, ImString.get(R.string.app_favorite_no_network));
                    PLog.logE("RecService", exc.toString(), "0");
                    if (a.this.b == 0 && (list2 = list) != null && l.u(list2) > 0) {
                        a.this.e.t(list, z);
                    }
                    a.this.f = false;
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    String error_msg;
                    List list2;
                    super.onResponseError(i, httpError);
                    StringBuilder sb = new StringBuilder();
                    sb.append("code:");
                    sb.append(i);
                    sb.append(", msg:");
                    if (httpError == null) {
                        error_msg = "null";
                    } else {
                        error_msg = httpError.getError_msg();
                    }
                    sb.append(error_msg);
                    PLog.logE("RecService", sb.toString(), "0");
                    if (a.this.b == 0 && (list2 = list) != null && l.u(list2) > 0) {
                        a.this.e.t(list, z);
                    }
                    a.this.e.stopLoadingMore(false);
                    a.this.f = false;
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onEndCall() {
                    super.onEndCall();
                }
            });
            return;
        }
        b.l(this.b, this.c, this.f15153a, new CMTCallback<RecEntity>() { // from class: com.xunmeng.pinduoduo.favbase.k.a.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: f */
            public void onResponseSuccess(int i, RecEntity recEntity) {
                boolean z4;
                boolean z5;
                if (recEntity != null) {
                    i iVar2 = iVar;
                    if (iVar2 != null) {
                        iVar2.h = false;
                    }
                    ArrayList arrayList = new ArrayList();
                    if (a.this.b == 0 && !z3) {
                        List list2 = list;
                        if (list2 != null && l.u(list2) > 0) {
                            a.this.e.t(list, z);
                        }
                        arrayList.add(4);
                    }
                    a.this.b += a.this.c;
                    Iterator V = l.V(recEntity.getList());
                    boolean z6 = false;
                    while (V.hasNext()) {
                        Goods goods = (Goods) V.next();
                        if (goods != null) {
                            arrayList.add(goods);
                            z6 = true;
                        }
                    }
                    FavListAdapter favListAdapter = a.this.e;
                    if (a.this.b == a.this.c && !z3) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z3 && z6) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    favListAdapter.v(arrayList, false, z4, z5);
                    a.this.d = !arrayList.isEmpty();
                    if (!a.this.d) {
                        a.this.e.x(false);
                    }
                }
                a.this.e.stopLoadingMore(true);
                i iVar3 = iVar;
                if (iVar3 != null) {
                    iVar3.k(a.this);
                }
                a.this.f = false;
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                List list2;
                super.onFailure(exc);
                a.this.e.stopLoadingMore(false);
                ActivityToastUtil.showActivityToast((Activity) a.this.e.b, ImString.get(R.string.app_favorite_no_network));
                PLog.logE("RecService", exc.toString(), "0");
                if (a.this.b == 0 && (list2 = list) != null && l.u(list2) > 0) {
                    a.this.e.t(list, z);
                }
                a.this.f = false;
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                String error_msg;
                List list2;
                super.onResponseError(i, httpError);
                StringBuilder sb = new StringBuilder();
                sb.append("code:");
                sb.append(i);
                sb.append(", msg:");
                if (httpError == null) {
                    error_msg = "null";
                } else {
                    error_msg = httpError.getError_msg();
                }
                sb.append(error_msg);
                PLog.logE("RecService", sb.toString(), "0");
                if (a.this.b == 0 && (list2 = list) != null && l.u(list2) > 0) {
                    a.this.e.t(list, z);
                }
                a.this.e.stopLoadingMore(false);
                a.this.f = false;
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                super.onEndCall();
            }
        });
    }

    public a(FavListAdapter favListAdapter, FavListModel favListModel) {
        CommonListIdProvider commonListIdProvider = new CommonListIdProvider();
        this.m = commonListIdProvider;
        commonListIdProvider.generateListId();
        this.f15153a = this.m.getListId();
        this.c = GoodsConfig.getPageSize();
        this.e = favListAdapter;
        this.l = favListModel;
    }
}
