package com.xunmeng.pinduoduo.sku_checkout.f;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.checkout_core.data.AdditionalDisplayVo;
import com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c;
import com.xunmeng.pinduoduo.goods.entity.CombineGroup;
import com.xunmeng.pinduoduo.pay_core.common.PayResult;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.b;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.l.q;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.b;
import com.xunmeng.pinduoduo.sku_checkout.e.a;
import com.xunmeng.pinduoduo.sku_service.entity.PayButtonContent;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.sku_service.entity.SkuIcon;
import com.xunmeng.pinduoduo.sku_service.entity.h;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements a.InterfaceC0876a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21644a;
    private Activity b;

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public View bm() {
        e c = d.c(new Object[0], this, f21644a, false, 13382);
        if (c.f1422a) {
            return (View) c.b;
        }
        return new View(this.b);
    }

    public a(Activity activity) {
        this.b = activity;
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void U(b bVar, SkuEntity skuEntity, boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void az(SkuItem skuItem, String str, String str2) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void bU(com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar, String str, boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bj(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar, List<PayButtonContent> list, List<PayButtonContent> list2) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bo(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a aVar, b bVar, boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void M(String str) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void V(b bVar) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void aA(String str) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void aB(boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void aD(int i) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void aT(Set<String> set) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void aW(boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void aZ(boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void ab(b bVar) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void au(int i) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void av(int i) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void bA(boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void bD(b.InterfaceC0868b interfaceC0868b) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public CharSequence bE(boolean z) {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void bG(com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void bZ(String str) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public boolean bb(List<h> list) {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bh(SkuItem skuItem) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bi(String str) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bl(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bn(String str) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bp(com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.a aVar) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bq(q qVar) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bs(AdditionalDisplayVo additionalDisplayVo) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bt(com.xunmeng.pinduoduo.sku_checkout.checkout.components.a.a aVar) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bu(boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bv(String str) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void ca(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void cc(PayResult payResult) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void ce(c cVar) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void cf(c cVar) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void cg(c cVar) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void cr(boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void cu(int i) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void cv(boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void aE(long j, long j2) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void aY(long j, CombineGroup combineGroup) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void aw(CharSequence charSequence, CharSequence charSequence2) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void ax(String str, SkuIcon skuIcon) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void ay(int i, CharSequence charSequence) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bw(String str, int i) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bx(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar2) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void ap(List<String> list, Map<String, List<SkuItem>> map, List<SkuEntity> list2, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar, com.xunmeng.pinduoduo.sku.oldForNew.a aVar2) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void L() {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void N() {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c, com.xunmeng.pinduoduo.sku.l.a
    public Window O() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c, com.xunmeng.pinduoduo.sku.l.a
    public View P() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void Q() {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void R() {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public PageStack T() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void W() {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void X() {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void Y() {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void aC() {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public long aF() {
        return 0L;
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public long aH() {
        return 0L;
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public String aJ() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void aK() {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void aL() {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public boolean aO() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void aU() {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void aV() {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public Context aX() {
        return this.b;
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void at() {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void bB() {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public int bF() {
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void bH() {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public long bI() {
        return 0L;
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void bJ() {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public Activity bK() {
        return this.b;
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public boolean bL() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.a.InterfaceC0869a
    public void bV() {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void ba() {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void be() {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bf() {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bg() {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public Window bk() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void cb() {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void cd() {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void cs() {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void dismiss() {
    }
}
