package com.xunmeng.pinduoduo.app_base_category.back;

import android.arch.lifecycle.DefaultLifecycleObserver;
import android.arch.lifecycle.LifecycleOwner;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.foundation.a.c;
import com.xunmeng.pinduoduo.entity.DisplayedTagEntity;
import com.xunmeng.pinduoduo.entity.Goods;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public String b;
    public final com.xunmeng.pinduoduo.arch.foundation.a.a<Integer> c;
    public final com.xunmeng.pinduoduo.arch.foundation.a.a<Goods> d;
    public final c<Integer, com.xunmeng.pinduoduo.app_base_category.entity.a> e;
    private final Fragment i;
    private final boolean j;
    private boolean h = false;

    /* renamed from: a  reason: collision with root package name */
    public int f6945a = -1;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_base_category.back.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0392a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f6946a;
        public String b;

        public C0392a(boolean z, String str) {
            this.f6946a = z;
            this.b = str;
        }
    }

    private static HashMap<String, String> k(JsonObject jsonObject) {
        Set<Map.Entry<String, JsonElement>> entrySet;
        if (jsonObject != null && (entrySet = jsonObject.entrySet()) != null && !entrySet.isEmpty()) {
            HashMap<String, String> hashMap = new HashMap<>();
            for (Map.Entry<String, JsonElement> entry : entrySet) {
                l.K(hashMap, entry.getKey(), com.xunmeng.pinduoduo.basekit.util.l.b(entry.getValue()));
            }
            return hashMap;
        }
        return null;
    }

    public void f(int i, String str) {
        this.f6945a = i;
        this.b = str;
    }

    public C0392a g(Goods goods, Map<String, String> map) {
        boolean z = true;
        String str = null;
        if (this.j && com.xunmeng.android_ui.util.a.ax() && goods.getBackCommentTagEntity() != null && goods.getDisplayedTagEntity().getDisplayedTagType() == 1) {
            String linkUrl = goods.getBackCommentTagEntity().getLinkUrl();
            if (!TextUtils.isEmpty(linkUrl)) {
                str = linkUrl;
            }
            HashMap<String, String> k = k(goods.getBackCommentTagEntity().getBackTagTrackInfoEntity());
            if (k != null) {
                map.putAll(k);
            }
        } else {
            z = false;
        }
        return new C0392a(z, str);
    }

    public a(Fragment fragment, com.xunmeng.pinduoduo.arch.foundation.a.a<Integer> aVar, c<Integer, com.xunmeng.pinduoduo.app_base_category.entity.a> cVar, com.xunmeng.pinduoduo.arch.foundation.a.a<Goods> aVar2) {
        boolean isTrue = AbTest.isTrue("ab_opt_back_comment_6830", true);
        this.j = isTrue;
        this.i = fragment;
        this.c = aVar;
        this.e = cVar;
        this.d = aVar2;
        if (isTrue) {
            l();
        }
    }

    private void l() {
        Fragment fragment;
        if (com.xunmeng.android_ui.util.a.ax() && (fragment = this.i) != null && !this.h) {
            this.h = true;
            fragment.getLifecycle().a(new DefaultLifecycleObserver() { // from class: com.xunmeng.pinduoduo.app_base_category.back.BackComment$1
                @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
                public void onResume(LifecycleOwner lifecycleOwner) {
                    com.xunmeng.pinduoduo.app_base_category.entity.a apply;
                    android.arch.lifecycle.c.b(this, lifecycleOwner);
                    if (a.this.e != null && a.this.c != null && a.this.f6945a >= 0 && (apply = a.this.e.apply(Integer.valueOf(a.this.f6945a))) != null && TextUtils.equals(apply.getGoodsId(), a.this.b) && apply.getBackCommentTagEntity() != null && apply.getDisplayedTagEntity().getDisplayedTagType() != 1 && apply.rankingListTag == null && apply.b == null) {
                        a.this.d.a(apply);
                        apply.setDisplayedTagEntity(DisplayedTagEntity.getBuilder().setDisplayedTagType(1).setSwitchDisplayedTagTypeAnim(1).build());
                        a.this.c.a(Integer.valueOf(a.this.f6945a));
                    }
                    a.this.b = null;
                    a.this.f6945a = -1;
                }

                @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
                public void onCreate(LifecycleOwner lifecycleOwner) {
                    android.arch.lifecycle.c.a(this, lifecycleOwner);
                }

                @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
                public void onDestroy(LifecycleOwner lifecycleOwner) {
                    android.arch.lifecycle.c.f(this, lifecycleOwner);
                }

                @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
                public void onPause(LifecycleOwner lifecycleOwner) {
                    android.arch.lifecycle.c.d(this, lifecycleOwner);
                }

                @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
                public void onStart(LifecycleOwner lifecycleOwner) {
                    android.arch.lifecycle.c.b(this, lifecycleOwner);
                }

                @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
                public void onStop(LifecycleOwner lifecycleOwner) {
                    android.arch.lifecycle.c.e(this, lifecycleOwner);
                }
            });
        }
    }
}
