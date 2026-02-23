package com.xunmeng.pinduoduo.album.plugin.support.service;

import android.text.TextUtils;
import com.xunmeng.effect_core_api.foundation.d;
import com.xunmeng.effect_core_api.foundation.o;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.effect.e_component.b.c;
import com.xunmeng.pinduoduo.effect.e_component.b.g;
import com.xunmeng.pinduoduo.effect.e_component.c.a;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class EEffectComponentLoad {

    /* renamed from: a  reason: collision with root package name */
    private final c f6260a = new c();
    private String b;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface LoadCallback {
        void onResult(int i, Map<String, String> map);
    }

    public String getLuaComponentDir() {
        return this.f6260a.m();
    }

    public Boolean isBaseResourceFileReady(String str, String str2) {
        this.b = str;
        boolean z = true;
        if (TextUtils.isEmpty(str2)) {
            return true;
        }
        if (this.f6260a.f(str, EEffectResource.prepareResourceList(str2)) != 10000) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public void loadBaseResource(String str, final CountDownLatch countDownLatch, final AtomicBoolean atomicBoolean) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f6260a.e(EEffectResource.prepareResourceList(str), true, new c.b() { // from class: com.xunmeng.pinduoduo.album.plugin.support.service.EEffectComponentLoad.1
            @Override // com.xunmeng.pinduoduo.effect.e_component.b.c.b
            public void onResult(int i, Map<String, String> map) {
                boolean z;
                countDownLatch.countDown();
                o LOG = d.a().LOG();
                LOG.e("ResourceMaterialLoad", "loadEffectResource code = " + i + ";msgMap = " + map.toString());
                AtomicBoolean atomicBoolean2 = atomicBoolean;
                if (i == 10000) {
                    z = true;
                } else {
                    z = false;
                }
                atomicBoolean2.set(z);
            }
        });
    }

    public boolean loadNativeSO(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Iterator V = l.V(EEffectResource.prepareResourceList(str));
        while (V.hasNext()) {
            g gVar = (g) V.next();
            if (TextUtils.equals(gVar.f14396a, "so")) {
                try {
                    d.a().SO_LOADER().a(d.a().APP_TOOLS().a(), gVar.b);
                    o LOG = d.a().LOG();
                    LOG.e("ResourceMaterialLoad", "loadSOList success called : " + gVar.b);
                } catch (Throwable th) {
                    o LOG2 = d.a().LOG();
                    LOG2.e("ResourceMaterialLoad", "loadSOList fail called : " + gVar.b);
                    a.e().g(th);
                    return false;
                }
            } else if (TextUtils.equals("scripX", gVar.f14396a)) {
                try {
                    d.a().SO_LOADER().d(this.b);
                    o LOG3 = d.a().LOG();
                    LOG3.e("ResourceMaterialLoad", "loadScriptX() success called : " + gVar.b);
                } catch (Throwable th2) {
                    o LOG4 = d.a().LOG();
                    LOG4.e("ResourceMaterialLoad", "loadScriptX() fail called : " + gVar.b);
                    a.e().g(th2);
                    return false;
                }
            } else {
                continue;
            }
        }
        return true;
    }
}
