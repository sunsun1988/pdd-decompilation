package com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder;

import android.arch.lifecycle.DefaultLifecycleObserver;
import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.lego.am;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.HomePageProps;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder.LegoHeadBannerBinder;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.lego.v8.view.LegoView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class LegoHeadBannerBinder implements com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e<com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e<String>, LegoHeadBannerBinderViewHolder> {
    private HomePageProps f;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class LegoHeadBannerBinderViewHolder extends RecyclerView.ViewHolder implements DefaultLifecycleObserver {
        private final FrameLayout bannerContainer;
        private LegoView headBannerLegoView;
        private final HomePageProps props;

        private Map<String, String> getStringAsMap(String str) {
            try {
                final HashMap hashMap = new HashMap();
                m.a.a(str).g(bc.f10180a).g(bd.f10181a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(hashMap) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder.be

                    /* renamed from: a  reason: collision with root package name */
                    private final Map f10182a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        LegoHeadBannerBinder.LegoHeadBannerBinderViewHolder.lambda$getStringAsMap$22$LegoHeadBannerBinder$LegoHeadBannerBinderViewHolder(this.f10182a, (Set) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10182a = hashMap;
                    }
                });
                return hashMap;
            } catch (Exception e) {
                PLog.e("LegoHeadBannerBinder", "getStringAsMap error: ", e);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ JsonObject lambda$bindData$0$LegoHeadBannerBinder$LegoHeadBannerBinderViewHolder(String str) {
            return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ JsonObject lambda$bindData$12$LegoHeadBannerBinder$LegoHeadBannerBinderViewHolder(String str) {
            return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ JsonObject lambda$bindData$14$LegoHeadBannerBinder$LegoHeadBannerBinderViewHolder(String str) {
            return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ JsonObject lambda$bindData$16$LegoHeadBannerBinder$LegoHeadBannerBinderViewHolder(String str) {
            return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ JsonObject lambda$bindData$3$LegoHeadBannerBinder$LegoHeadBannerBinderViewHolder(String str) {
            return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ JsonObject lambda$bindData$6$LegoHeadBannerBinder$LegoHeadBannerBinderViewHolder(String str) {
            return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ JsonObject lambda$bindData$9$LegoHeadBannerBinder$LegoHeadBannerBinderViewHolder(String str) {
            return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ JsonObject lambda$getStringAsMap$19$LegoHeadBannerBinder$LegoHeadBannerBinderViewHolder(String str) {
            return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
        }

        private void renderBanner(String str, String str2, final JsonObject jsonObject, String str3, String str4) throws Exception {
            if (this.headBannerLegoView == null) {
                this.bannerContainer.removeAllViews();
                com.xunmeng.pinduoduo.lego.v8.view.c b = com.xunmeng.pinduoduo.lego.v8.view.c.b();
                Context context = this.bannerContainer.getContext();
                ILegoModuleService.Biz biz = ILegoModuleService.Biz.CHAT;
                LegoView c = b.c(context, biz, "app_chat_scene_lego_banner_" + str4);
                this.headBannerLegoView = c;
                this.bannerContainer.addView(c, new FrameLayout.LayoutParams(-1, -2));
                HashMap<String, Object> hashMap = new HashMap<>();
                hashMap.put(BaseFragment.EXTRA_KEY_PROPS, this.props);
                com.xunmeng.pinduoduo.chat.foundation.legoFunction.a aVar = new com.xunmeng.pinduoduo.chat.foundation.legoFunction.a() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder.LegoHeadBannerBinder.LegoHeadBannerBinderViewHolder.1
                    @Override // com.xunmeng.pinduoduo.chat.base.lego.b
                    public HashMap<Integer, Integer> l() {
                        return com.xunmeng.pinduoduo.chat.base.lego.b.e;
                    }
                };
                if (this.headBannerLegoView != null) {
                    new am.a().h(this.headBannerLegoView).k(str2).l(aVar).j(this.bannerContainer.getContext()).n(hashMap).o().a();
                }
            }
            if (jsonObject != null) {
                m.a.a(this.props).g(ax.f10175a).g(az.f10177a).g(ba.f10178a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(jsonObject) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder.bb

                    /* renamed from: a  reason: collision with root package name */
                    private final JsonObject f10179a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        Integer num = (Integer) obj;
                        this.f10179a.addProperty("maxWidth", Integer.valueOf(ScreenUtil.px2dip(com.xunmeng.pinduoduo.aop_defensor.p.b(num))));
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10179a = jsonObject;
                    }
                });
                jsonObject.addProperty("description", str3);
            }
            com.xunmeng.pinduoduo.lego.service.n nVar = new com.xunmeng.pinduoduo.lego.service.n();
            nVar.i(false);
            nVar.g("app_chat_scene_lego_banner");
            if (com.xunmeng.pinduoduo.chat.base.c.a.p()) {
                this.headBannerLegoView.setConfig(nVar);
            } else {
                this.headBannerLegoView.getLegoContext().bt(nVar);
            }
            this.headBannerLegoView.j(str);
            this.headBannerLegoView.l(jsonObject);
        }

        public void bindData(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    String str2 = (String) m.a.a(str).g(ab.f10153a).g(ac.f10154a).g(an.f10165a).g(ay.f10176a).g(bj.f10187a).b();
                    String str3 = (String) m.a.a(str).g(bl.f10189a).g(bm.f10190a).g(bn.f10191a).g(bo.f10192a).g(bp.f10193a).b();
                    JsonObject jsonObject = (JsonObject) m.b.a(str).g(ad.f10155a).g(ae.f10156a).g(af.f10157a).g(ag.f10158a).g(ah.f10159a).g(ai.f10160a).b();
                    String str4 = (String) m.b.a(jsonObject).g(aj.f10161a).g(ak.f10162a).b();
                    String str5 = (String) m.b.a(jsonObject).g(al.f10163a).g(am.f10164a).b();
                    JsonObject jsonObject2 = (JsonObject) m.a.a(str).g(ao.f10166a).g(ap.f10167a).g(aq.f10168a).b();
                    String str6 = (String) m.a.a(str).g(ar.f10169a).g(as.f10170a).g(at.f10171a).c(com.pushsdk.a.d);
                    String str7 = (String) m.a.a(str).g(au.f10172a).g(av.f10173a).g(aw.f10174a).c(com.pushsdk.a.d);
                    if (!TextUtils.isEmpty(str4)) {
                        renderBanner(str4, str5, jsonObject2, str6, str7);
                    }
                }
            } catch (Exception e) {
                PLog.e("LegoHeadBannerBinder", "bind data error: ", e);
                com.xunmeng.pinduoduo.apm.crash.core.a.l().x(e);
            }
        }

        @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
        public void onDestroy(LifecycleOwner lifecycleOwner) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.headBannerLegoView, bf.f10183a);
        }

        public LegoHeadBannerBinderViewHolder(View view, HomePageProps homePageProps) {
            super(view);
            this.props = homePageProps;
            this.bannerContainer = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f090717);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ JsonElement lambda$getStringAsMap$20$LegoHeadBannerBinder$LegoHeadBannerBinderViewHolder(JsonElement jsonElement) {
            if (jsonElement.isJsonPrimitive()) {
                return jsonElement;
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void lambda$getStringAsMap$22$LegoHeadBannerBinder$LegoHeadBannerBinderViewHolder(final Map map, Set set) {
            if (!com.xunmeng.pinduoduo.chat.base.c.b.b(set)) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    final Map.Entry entry = (Map.Entry) it.next();
                    m.a.a(entry).g(bg.f10184a).g(bh.f10185a).g(bi.f10186a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(map, entry) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder.bk

                        /* renamed from: a  reason: collision with root package name */
                        private final Map f10188a;
                        private final Map.Entry b;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj) {
                            com.xunmeng.pinduoduo.aop_defensor.l.I(this.f10188a, (String) this.b.getKey(), (String) obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f10188a = map;
                            this.b = entry;
                        }
                    });
                }
            }
        }

        @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
        public void onCreate(LifecycleOwner lifecycleOwner) {
            android.arch.lifecycle.c.a(this, lifecycleOwner);
        }

        @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
        public void onPause(LifecycleOwner lifecycleOwner) {
            android.arch.lifecycle.c.d(this, lifecycleOwner);
        }

        @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
        public void onResume(LifecycleOwner lifecycleOwner) {
            android.arch.lifecycle.c.c(this, lifecycleOwner);
        }

        @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
        public void onStart(LifecycleOwner lifecycleOwner) {
            android.arch.lifecycle.c.b(this, lifecycleOwner);
        }

        @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
        public void onStop(LifecycleOwner lifecycleOwner) {
            android.arch.lifecycle.c.e(this, lifecycleOwner);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    /* renamed from: d */
    public LegoHeadBannerBinderViewHolder b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new LegoHeadBannerBinderViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0133, viewGroup, false), this.f);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    /* renamed from: e */
    public void c(LegoHeadBannerBinderViewHolder legoHeadBannerBinderViewHolder, com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e<String> eVar, int i) {
        if (eVar.b() != null) {
            legoHeadBannerBinderViewHolder.bindData(eVar.b());
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.e
    public void a(HomePageProps homePageProps) {
        this.f = homePageProps;
    }
}
