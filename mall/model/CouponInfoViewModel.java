package com.xunmeng.pinduoduo.mall.model;

import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.MutableLiveData;
import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModel;
import android.text.TextUtils;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.mall.entity.PromotionDialogCouponInfo;
import com.xunmeng.pinduoduo.mall.entity.aq;
import com.xunmeng.pinduoduo.mall.entity.ar;
import com.xunmeng.pinduoduo.mall.entity.q;
import com.xunmeng.pinduoduo.mall.entity.t;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CouponInfoViewModel extends ViewModel {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17797a;
    private final MutableLiveData<List<aq>> n = new MutableLiveData<>();
    private MutableLiveData<q> o = new MutableLiveData<>();
    private MutableLiveData<PromotionDialogCouponInfo> p = new MutableLiveData<>();
    private final List<aq> q = new ArrayList();

    private void r(q qVar) {
        if (d.c(new Object[]{qVar}, this, f17797a, false, 22382).f1422a) {
            return;
        }
        this.o.setValue(qVar);
    }

    private void s(PromotionDialogCouponInfo promotionDialogCouponInfo) {
        if (d.c(new Object[]{promotionDialogCouponInfo}, this, f17797a, false, 22383).f1422a) {
            return;
        }
        this.p.setValue(promotionDialogCouponInfo);
    }

    public boolean b() {
        List<q.a> list;
        e c = d.c(new Object[0], this, f17797a, false, 22377);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        q value = this.o.getValue();
        return (value == null || (list = value.b) == null || l.u(list) <= 0) ? false : true;
    }

    public boolean c() {
        e c = d.c(new Object[0], this, f17797a, false, 22378);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return l.u(this.q) > 0;
    }

    public void d(q qVar, PromotionDialogCouponInfo promotionDialogCouponInfo, List<aq> list) {
        if (d.c(new Object[]{qVar, promotionDialogCouponInfo, list}, this, f17797a, false, 22379).f1422a) {
            return;
        }
        r(qVar);
        s(promotionDialogCouponInfo);
        this.q.clear();
        this.q.addAll(list);
    }

    public void e(q qVar, List<aq> list) {
        if (d.c(new Object[]{qVar, list}, this, f17797a, false, 22380).f1422a) {
            return;
        }
        r(qVar);
        this.q.clear();
        this.q.addAll(list);
    }

    public void f(q qVar) {
        if (d.c(new Object[]{qVar}, this, f17797a, false, 22381).f1422a) {
            return;
        }
        r(qVar);
    }

    public void g(PromotionDialogCouponInfo.RegionPromotion regionPromotion, ar arVar) {
        List<PromotionDialogCouponInfo.RegionPromotion> specialTypeRegionPromotionList;
        if (d.c(new Object[]{regionPromotion, arVar}, this, f17797a, false, 22386).f1422a) {
            return;
        }
        PromotionDialogCouponInfo value = this.p.getValue();
        if (regionPromotion != null && value != null && (specialTypeRegionPromotionList = value.getSpecialTypeRegionPromotionList(1)) != null) {
            Iterator V = l.V(specialTypeRegionPromotionList);
            while (V.hasNext()) {
                PromotionDialogCouponInfo.RegionPromotion regionPromotion2 = (PromotionDialogCouponInfo.RegionPromotion) V.next();
                if (regionPromotion2 != null && TextUtils.equals(regionPromotion2.batchSn, regionPromotion.batchSn)) {
                    regionPromotion2.buttonClickable = regionPromotion.buttonClickable;
                    regionPromotion2.buttonDesc = regionPromotion.buttonDesc;
                    regionPromotion2.buttonSubDesc = regionPromotion.buttonSubDesc;
                }
            }
        }
        this.p.setValue(value);
    }

    public void h(LifecycleOwner lifecycleOwner, Observer<q> observer) {
        if (d.c(new Object[]{lifecycleOwner, observer}, this, f17797a, false, 22389).f1422a) {
            return;
        }
        this.o.observe(lifecycleOwner, observer);
    }

    public q i() {
        e c = d.c(new Object[0], this, f17797a, false, 22393);
        if (c.f1422a) {
            return (q) c.b;
        }
        return this.o.getValue();
    }

    public PromotionDialogCouponInfo j() {
        e c = d.c(new Object[0], this, f17797a, false, 22394);
        if (c.f1422a) {
            return (PromotionDialogCouponInfo) c.b;
        }
        return this.p.getValue();
    }

    public void k(String str, String str2, String str3, boolean z) {
        PromotionDialogCouponInfo value;
        List<PromotionDialogCouponInfo.RegionPromotion> specialTypeRegionPromotionList;
        if (d.c(new Object[]{str, str2, str3, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17797a, false, 22395).f1422a || (value = this.p.getValue()) == null || (specialTypeRegionPromotionList = value.getSpecialTypeRegionPromotionList(1)) == null) {
            return;
        }
        Iterator V = l.V(specialTypeRegionPromotionList);
        while (V.hasNext()) {
            PromotionDialogCouponInfo.RegionPromotion regionPromotion = (PromotionDialogCouponInfo.RegionPromotion) V.next();
            if (regionPromotion != null && regionPromotion.detailType == 6 && TextUtils.equals(regionPromotion.batchSn, str)) {
                regionPromotion.buttonDesc = str2;
                regionPromotion.buttonClickable = z;
                regionPromotion.buttonSubDesc = str3;
            }
        }
        this.p.setValue(value);
    }

    public void l(String str, String str2, String str3, boolean z) {
        PromotionDialogCouponInfo value;
        List<PromotionDialogCouponInfo.RegionPromotion> specialTypeRegionPromotionList;
        if (d.c(new Object[]{str, str2, str3, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17797a, false, 22396).f1422a || (value = this.p.getValue()) == null || (specialTypeRegionPromotionList = value.getSpecialTypeRegionPromotionList(1)) == null) {
            return;
        }
        Iterator V = l.V(specialTypeRegionPromotionList);
        while (V.hasNext()) {
            PromotionDialogCouponInfo.RegionPromotion regionPromotion = (PromotionDialogCouponInfo.RegionPromotion) V.next();
            if (regionPromotion != null && regionPromotion.detailType == 6) {
                regionPromotion.isMember = true;
                if (TextUtils.equals(regionPromotion.batchSn, str)) {
                    regionPromotion.buttonDesc = str2;
                    regionPromotion.buttonClickable = z;
                    regionPromotion.buttonSubDesc = str3;
                } else {
                    regionPromotion.buttonDesc = ImString.getString((int) R.string.app_mall_take);
                }
            }
        }
        this.p.setValue(value);
    }

    public void m(t tVar) {
        if (d.c(new Object[]{tVar}, this, f17797a, false, 22399).f1422a || tVar == null) {
            return;
        }
        q qVar = tVar.f17615a;
        PromotionDialogCouponInfo promotionDialogCouponInfo = tVar.b;
        if (promotionDialogCouponInfo != null && qVar != null) {
            this.o.setValue(qVar);
            this.p.setValue(promotionDialogCouponInfo);
        }
    }
}
