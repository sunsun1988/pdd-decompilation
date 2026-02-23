package com.xunmeng.pinduoduo.sku_service.util;

import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import com.xunmeng.router.ModuleService;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface ISkuManager extends ModuleService {

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void c(Object obj, e eVar);

        void d(int i, e eVar);
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public String f21755a;
        public String b;
        public String c;
        public String d;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface d {
        boolean b(c cVar);

        void c();

        @Deprecated
        void d();

        void e();

        void f(boolean z);

        void g();

        void k();

        void l();

        void p();

        boolean q(c cVar, int i);

        void r();

        boolean s(String str);
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public String f21756a;
    }

    ISkuManager canPopupSingle(boolean z);

    ISkuManager canShowPhotoBrowse(boolean z);

    @Deprecated
    ISkuManager canShowRemarks(boolean z);

    void dismissSku();

    String getGroupId(boolean z);

    CharSequence getRawPriceText();

    String getRemarks();

    long getSelectedNumber();

    SkuEntity getSelectedSku();

    Map<String, SkuItem> getSelectedSkuList();

    Map<String, List<SkuItem>> getSkuItemMap();

    d getSkuManagerListener();

    long getSkuSelectLimit(SkuEntity skuEntity, boolean z);

    ISkuManager hideGoodsAmount(boolean z);

    void hideLoading();

    ISkuManager listen(d dVar);

    ISkuManager openBtnEvent(Map<String, String> map);

    ISkuManager setButtonCopy(String str);

    ISkuManager setButtonCopyLeft(String str);

    void setCheckoutExtendMap(Map<String, String> map);

    void setLoadingAndBanClickEvent(boolean z);

    void setSelectedSkuMap(Map<String, String> map);

    void setShowGoodsNameStyle(boolean z);

    void showLoading();

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static abstract class b implements d {
        @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager.d
        public boolean b(c cVar) {
            return false;
        }

        @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager.d
        public void f(boolean z) {
        }

        @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager.d
        public boolean s(String str) {
            return false;
        }

        @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager.d
        public boolean q(c cVar, int i) {
            return false;
        }

        @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager.d
        public void c() {
        }

        @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager.d
        public void d() {
        }

        @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager.d
        public void e() {
        }

        @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager.d
        public void g() {
        }

        @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager.d
        public void k() {
        }

        @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager.d
        public void l() {
        }

        @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager.d
        public void p() {
        }

        @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager.d
        public void r() {
        }
    }
}
