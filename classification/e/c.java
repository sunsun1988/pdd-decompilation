package com.xunmeng.pinduoduo.classification.e;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.classification.entity.BrandDiscountEntity;
import com.xunmeng.pinduoduo.classification.entity.BrandDiscountListEntity;
import com.xunmeng.pinduoduo.classification.widgets.BrandDiscountItem;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import java.util.ArrayList;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c extends SimpleHolder<BrandDiscountListEntity> {
    private static int[] f = {R.id.pdd_res_0x7f09097c, R.id.pdd_res_0x7f09097d, R.id.pdd_res_0x7f09097e};

    /* renamed from: a  reason: collision with root package name */
    public BrandDiscountListEntity f13277a;

    public int e() {
        try {
            BrandDiscountListEntity brandDiscountListEntity = this.f13277a;
            if (brandDiscountListEntity == null) {
                return 0;
            }
            return Integer.parseInt(brandDiscountListEntity.getOprCate3Idx());
        } catch (Exception unused) {
            PLog.logE("BrandDiscountListHolder", "parseInt Error" + this.f13277a.getOprCate3Idx(), "0");
            return 0;
        }
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: c */
    public void bindData(BrandDiscountListEntity brandDiscountListEntity) {
        this.f13277a = brandDiscountListEntity;
        if (brandDiscountListEntity == null) {
            return;
        }
        ArrayList<BrandDiscountEntity> children = brandDiscountListEntity.getChildren();
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(children);
        int i = 0;
        while (true) {
            int[] iArr = f;
            if (i < iArr.length) {
                BrandDiscountItem brandDiscountItem = (BrandDiscountItem) findById(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i));
                if (i < u) {
                    brandDiscountItem.setVisibility(0);
                    brandDiscountItem.a((BrandDiscountEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(children, i));
                } else {
                    brandDiscountItem.setVisibility(8);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void d(String str, int i, String str2) {
        if (this.f13277a != null) {
            NewEventTrackerUtils.with(this.itemView.getContext()).pageElSn(738861).appendSafely("opt_cate1_id", this.f13277a.getOprCate1Id()).appendSafely("opt_cate1_idx", this.f13277a.getOprCate1Idx()).appendSafely("opt_cate2_id", this.f13277a.getOprCate2Id()).appendSafely("opt_cate2_idx", this.f13277a.getOprCate2Idx()).appendSafely("opt_cate3_id", str).appendSafely("opt_cate3_idx", (Object) Integer.valueOf(i)).appendSafely("opt_cate3_name", str2).click().track();
        }
    }

    public c(final View view) {
        super(view);
        setOnClickListener(R.id.pdd_res_0x7f0902c1, new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.classification.e.c.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (c.this.f13277a != null) {
                    c cVar = c.this;
                    cVar.d("2000001", (cVar.e() * 4) + 3, "to_see_more");
                    com.xunmeng.pinduoduo.classification.j.e.a(view.getContext(), c.this.f13277a.getLinkUrl());
                }
            }
        });
        final int i = 0;
        while (true) {
            int[] iArr = f;
            if (i < iArr.length) {
                setOnClickListener(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i), new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.classification.e.c.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        BrandDiscountEntity brandDiscountEntity;
                        if (c.this.f13277a != null) {
                            ArrayList<BrandDiscountEntity> children = c.this.f13277a.getChildren();
                            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(children);
                            int i2 = i;
                            if (i2 < u && (brandDiscountEntity = (BrandDiscountEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(children, i2)) != null) {
                                c cVar = c.this;
                                cVar.d(com.pushsdk.a.d + brandDiscountEntity.getBrandId(), (c.this.e() * 4) + i, null);
                                com.xunmeng.pinduoduo.classification.j.e.a(view.getContext(), brandDiscountEntity.getLinkUrl());
                            }
                        }
                    }
                });
                i++;
            } else {
                return;
            }
        }
    }

    public static c b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new c(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0179, viewGroup, false));
    }
}
