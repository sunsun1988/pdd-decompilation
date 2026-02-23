package com.xunmeng.pinduoduo.sku;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.drag.EasyTransitionOptions;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import com.xunmeng.router.Router;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class x extends bg {
    private s bD;

    @Override // com.xunmeng.pinduoduo.sku.bg, com.xunmeng.pinduoduo.sku.ISkuView
    public void C(int i, CharSequence charSequence, CharSequence charSequence2) {
        if (i != 1 && i != 2 && i != 4 && i != 5) {
            if (i != 6) {
                this.at.setVisibility(8);
                this.au.setVisibility(8);
                this.ap.setVisibility(8);
            } else {
                this.at.setVisibility(8);
                this.au.setVisibility(0);
                this.au.setTextColor(-10987173);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.au, charSequence);
                this.ap.setVisibility(0);
            }
        } else {
            this.at.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.at, charSequence);
            this.au.setVisibility(8);
            this.ap.setVisibility(0);
        }
        this.av.setVisibility(8);
        if (TextUtils.isEmpty(charSequence2)) {
            this.an.setVisibility(8);
            return;
        }
        ((ViewGroup.MarginLayoutParams) this.an.getLayoutParams()).leftMargin = ScreenUtil.dip2px(6.0f);
        this.an.setTextColor(-2085340);
        this.an.setTextSize(1, 14.0f);
        this.an.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.an, charSequence2);
    }

    private void bE(Map<String, EasyTransitionOptions.ViewAttrs> map, SkuItem skuItem) {
        boolean z;
        boolean z2;
        String str;
        if (this.aK == null) {
            return;
        }
        String af = this.aK.af(skuItem);
        LinkedList linkedList = new LinkedList();
        int q = com.xunmeng.pinduoduo.aop_defensor.l.q(this.aK);
        this.aK.ae(true, false, skuItem);
        this.aK.j = false;
        int W = this.aK.W(linkedList, af, true);
        EventTrackSafetyUtils.with(this.aJ).pageElSn(398684).click().track();
        JSONArray bl = bl(linkedList);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(linkedList) > 1) {
            z = true;
        } else {
            z = false;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(linkedList) > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        JSONObject bm = bm(bl, W, q, z, true, z2);
        try {
            str = JSONFormatUtils.toJson(map);
        } catch (Exception unused) {
            str = com.pushsdk.a.d;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074UN\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(W), Integer.valueOf(q), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(linkedList)));
        this.aJ.overridePendingTransition(0, 0);
        Bundle bundle = new Bundle();
        bundle.putString("photo_browse", bm.toString());
        bundle.putString("view_attrs", str);
        bundle.putString("start_label", skuItem.desc);
        bundle.putString("goods_name", this.aK.ap());
        bundle.putString("goods_id", this.aK.aq());
        bundle.putString("share_url", this.aK.av());
        Router.build("SkuPhotoBrowseActivity").with(bundle).anim(0, 0).go(this.aJ);
    }

    @Override // com.xunmeng.pinduoduo.sku.bg, com.xunmeng.pinduoduo.sku.ISkuView
    public void A(long j) {
        s sVar = this.bD;
        if (sVar != null) {
            sVar.b = j;
            this.bD.notifyDataSetChanged();
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.bg, com.xunmeng.pinduoduo.sku.ISkuView
    public void G(boolean z) {
        long currentNumber;
        s sVar = this.bD;
        if (sVar != null) {
            sVar.notifyDataSetChanged();
        }
        if (this.aK != null) {
            this.aH.g();
            long A = this.aK.A();
            if (this.aK.k) {
                currentNumber = this.aK.d;
                if (z && currentNumber >= this.aK.n) {
                    this.aK.y();
                    return;
                }
            } else {
                currentNumber = this.aH.getCurrentNumber();
            }
            PLog.logI("SkuPresenterImpl", "SkuGraphicWindow refresh  " + currentNumber + ":" + A, "0");
            if (currentNumber > A) {
                currentNumber = A;
            }
            this.aH.setMaxNumber(A);
            this.aH.b(currentNumber, true);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.bg, com.xunmeng.pinduoduo.sku.ISkuView
    public void M(SkuItem skuItem) {
        s sVar = this.bD;
        if (sVar == null) {
            return;
        }
        sVar.j(skuItem);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.sku.bg
    public void ad() {
        this.aH.setOnChangedListener(this.aK);
        this.aH.e(2, true);
        this.aK.w(1L);
        this.bD = new s(this.aJ, this);
        this.ax.setAdapter(this.bD);
        this.ax.setLayoutManager(new LinearLayoutManager(getContext()));
        this.ax.setNestedScrollingEnabled(false);
        this.ax.setFocusableInTouchMode(false);
        setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.xunmeng.pinduoduo.sku.x.1
            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (i == 4 && keyEvent.getAction() == 1) {
                    x.this.bj();
                    return false;
                }
                return false;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.sku.bg, com.xunmeng.pinduoduo.sku.l.a
    public void ae(Boolean bool, boolean z, SkuItem... skuItemArr) {
        if (this.aK != null) {
            this.aK.ae(bool, z, skuItemArr);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.bg, com.xunmeng.pinduoduo.sku.l.a
    public String af(SkuItem skuItem) {
        if (this.aK != null) {
            return this.aK.af(skuItem);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.sku.bg, com.xunmeng.pinduoduo.sku.l.a
    public String ag(SkuItem skuItem) {
        if (this.aK != null) {
            return this.aK.ag(skuItem);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.sku.bg, com.xunmeng.pinduoduo.sku.l.a
    public boolean ai() {
        if (this.aK != null && this.aK.ai()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.sku.bg, com.xunmeng.pinduoduo.sku.a
    public void j() {
        if (this.aI != null && this.aI.getLayoutParams() != null) {
            this.aI.getLayoutParams().width = ScreenUtil.getDisplayWidth(getContext());
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.bg, com.xunmeng.pinduoduo.sku.ISkuView
    public void z(List<String> list, Map<String, List<SkuItem>> map, boolean z) {
        List list2;
        s sVar;
        this.aQ = map;
        if (list != null && !list.isEmpty() && (list2 = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(map, (String) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0))) != null && !list2.isEmpty() && (sVar = this.bD) != null) {
            sVar.f20985a = z;
            this.bD.i(list, map);
        }
    }

    public x(Activity activity, int i) {
        super(activity, i);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.sku.k_5");
    }

    @Override // com.xunmeng.pinduoduo.sku.bg, com.xunmeng.pinduoduo.sku.a
    public void a(com.xunmeng.pinduoduo.goods.model.z zVar, com.xunmeng.pinduoduo.goods.model.aa aaVar, com.xunmeng.pinduoduo.interfaces.c cVar) {
        super.a(zVar, aaVar, cVar);
        s sVar = this.bD;
        if (sVar != null) {
            sVar.c = this.aU;
            this.bD.d = this.aV;
            this.bD.e = this.aW;
            this.bD.f = this.aX;
            this.bD.g = this.aY;
            this.bD.h = this.aZ;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.sku.bg
    public View aa(Context context) {
        return LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0541, (ViewGroup) null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.sku.bg
    public void ab(View view) {
        super.ab(view);
        this.aS.setVisibility(8);
        ac();
        if (com.xunmeng.pinduoduo.sku.n.c.m()) {
            ((ViewGroup.MarginLayoutParams) this.an.getLayoutParams()).bottomMargin += ScreenUtil.dip2px(1.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.sku.bg
    public void ac() {
        float screenHeight = (int) ScreenUtil.getScreenHeight();
        int i = (int) (0.23f * screenHeight);
        if (this.aT != null && this.aT.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = this.aT.getLayoutParams();
            layoutParams.height = i;
            if (this.be) {
                layoutParams.height = (int) (screenHeight * 0.1f);
                this.aT.setLayoutParams(layoutParams);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.bg
    public int aj() {
        return (ScreenUtil.getDisplayWidth(getContext()) - ScreenUtil.dip2px(24.0f)) - bo();
    }

    @Override // com.xunmeng.pinduoduo.sku.bg, com.xunmeng.pinduoduo.sku.l.a
    public void ah(Map<String, EasyTransitionOptions.ViewAttrs> map, SkuItem skuItem) {
        bE(map, skuItem);
    }
}
