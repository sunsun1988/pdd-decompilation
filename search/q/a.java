package com.xunmeng.pinduoduo.search.q;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.PathInterpolator;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.meepo.core.model.AnimationItem;
import com.xunmeng.pinduoduo.search.entity.SearchDynamicViewEntity;
import com.xunmeng.pinduoduo.search.lego.b;
import com.xunmeng.pinduoduo.search.lego.i;
import com.xunmeng.pinduoduo.search.lego.n;
import com.xunmeng.pinduoduo.search.s.z;
import com.xunmeng.pinduoduo.search.viewmodel.MainSearchViewModel;
import com.xunmeng.pinduoduo.util.impr.LetterNumberListIdProvider;
import com.xunmeng.pinduoduo.util.impr.ListIdProvider;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private final Context g;
    private final PDDFragment h;
    private final ViewGroup i;
    private final View j;
    private ObjectAnimator k;
    private com.xunmeng.pinduoduo.app_dynamic_view.f.b l;
    private MainSearchViewModel m;
    private c n;
    private final ListIdProvider o = new LetterNumberListIdProvider();
    private String p;

    private void q(DynamicViewEntity dynamicViewEntity) {
        if (this.l == null) {
            return;
        }
        ObjectAnimator objectAnimator = this.k;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        int[] r = r(dynamicViewEntity);
        String listId = this.o.getListId();
        this.l.u(l.b(r, 0), l.b(r, 1));
        this.l.x(0);
        this.l.ad(null);
        if (listId != null) {
            this.l.H("list_id", listId);
        }
        this.l.bindData(dynamicViewEntity);
        ViewParent parent = this.l.itemView.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.l.itemView);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.j, AnimationItem.TYPE_ALPHA, 0.0f, 1.0f);
            this.k = ofFloat;
            ofFloat.setDuration(200L);
            this.k.setInterpolator(new PathInterpolator(0.25f, 0.1f, 0.25f, 0.1f));
            this.k.start();
        }
        ViewGroup viewGroup = this.i;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
            this.i.addView(this.l.itemView);
            c cVar = this.n;
            if (cVar != null) {
                cVar.a(true, l.b(r, 1));
            }
        }
    }

    private int[] r(DynamicViewEntity dynamicViewEntity) {
        String str;
        int displayWidth = ScreenUtil.getDisplayWidth(this.g);
        if (dynamicViewEntity instanceof SearchDynamicViewEntity) {
            str = ((SearchDynamicViewEntity) dynamicViewEntity).getPackageName();
        } else {
            str = null;
        }
        com.xunmeng.pinduoduo.app_dynamic_view.e.a aVar = new com.xunmeng.pinduoduo.app_dynamic_view.e.a(displayWidth, 0);
        ILegoModuleService.Biz biz = ILegoModuleService.Biz.SEARCH;
        if (str == null) {
            str = com.pushsdk.a.d;
        }
        return new int[]{displayWidth, com.xunmeng.pinduoduo.app_dynamic_view.e.d.g(dynamicViewEntity, aVar, biz, str).b()};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void f(List<Object> list, DynamicViewEntity dynamicViewEntity) {
        Object y;
        if (list != null && !list.isEmpty() && (y = l.y(list, 0)) != null && (y instanceof JSONObject)) {
            boolean optBoolean = ((JSONObject) y).optBoolean("card_collapse", false);
            JsonElement data = dynamicViewEntity.getData();
            if (data != null && data.isJsonObject()) {
                data.getAsJsonObject().addProperty("card_collapse", Boolean.valueOf(optBoolean));
                JSONObject jSONObjectData = dynamicViewEntity.getJSONObjectData();
                if (jSONObjectData != null) {
                    try {
                        jSONObjectData.put("card_collapse", optBoolean);
                        dynamicViewEntity.getClientExtraData().put("dynamic_view_size_height", -1);
                        q(dynamicViewEntity);
                    } catch (JSONException unused) {
                    }
                }
            }
        }
    }

    public void b(com.xunmeng.pinduoduo.search.q.a.a aVar, String str) {
        ViewGroup viewGroup;
        if (aVar != null && !z.i()) {
            final SearchDynamicViewEntity c = aVar.c();
            if (c == null) {
                c();
                return;
            }
            JsonElement data = c.getData();
            if (data != null && data.isJsonObject()) {
                if (!aVar.f()) {
                    JsonObject asJsonObject = data.getAsJsonObject();
                    if (asJsonObject.has("items")) {
                        JsonElement jsonElement = asJsonObject.get("items");
                        boolean z = false;
                        if (jsonElement == null || (jsonElement.isJsonArray() && jsonElement.getAsJsonArray().f() == 0)) {
                            z = true;
                        }
                        if (z) {
                            c();
                            return;
                        }
                    }
                }
                if (aVar.f() && (viewGroup = this.i) != null && viewGroup.getVisibility() == 0) {
                    return;
                }
                c.addBaseExtraData2Data(SearchDynamicViewEntity.LOC_INPUT_KB_AREA, str, null);
                i.d(c.getPackageName(), c.getDyTemplateFaasApi(), 1, new n() { // from class: com.xunmeng.pinduoduo.search.q.a.1
                    @Override // com.xunmeng.pinduoduo.search.lego.n
                    public void a(JsonElement jsonElement2) {
                        c.setDyTemplate(jsonElement2);
                        a.this.d(c);
                    }

                    @Override // com.xunmeng.pinduoduo.search.lego.n
                    public void b() {
                        a.this.c();
                    }
                });
                return;
            }
            c();
            return;
        }
        c();
    }

    public void c() {
        MainSearchViewModel mainSearchViewModel = this.m;
        if (mainSearchViewModel != null) {
            mainSearchViewModel.S(null);
            this.m.Q(null);
        }
        ViewGroup viewGroup = this.i;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            this.i.setVisibility(8);
        }
        c cVar = this.n;
        if (cVar != null) {
            cVar.a(false, 0);
        }
    }

    public void d(final DynamicViewEntity dynamicViewEntity) {
        boolean z = true;
        if (dynamicViewEntity instanceof SearchDynamicViewEntity) {
            String packageName = ((SearchDynamicViewEntity) dynamicViewEntity).getPackageName();
            if (packageName != null && l.R(packageName, this.p)) {
                z = false;
            }
            this.p = packageName;
        }
        if (this.l == null || z) {
            this.l = com.xunmeng.pinduoduo.app_dynamic_view.f.b.ac(LayoutInflater.from(this.g), this.i, 0, this.g, this.h, true);
            this.l.G(com.xunmeng.pinduoduo.app_search_common.f.c.a(this.h));
            com.xunmeng.pinduoduo.search.lego.b bVar = new com.xunmeng.pinduoduo.search.lego.b();
            bVar.g(this.l);
            bVar.e(this.l, new b.a(this, dynamicViewEntity) { // from class: com.xunmeng.pinduoduo.search.q.b
                private final a b;
                private final DynamicViewEntity c;

                @Override // com.xunmeng.pinduoduo.search.lego.b.a
                public void a(List list) {
                    this.b.f(this.c, list);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = dynamicViewEntity;
                }
            });
        }
        q(dynamicViewEntity);
    }

    public void e(boolean z, int i) {
        ViewGroup viewGroup = this.i;
        if (viewGroup == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams();
        if (!z) {
            i = 0;
        }
        marginLayoutParams.bottomMargin = i;
        this.i.setLayoutParams(marginLayoutParams);
    }

    public a(PDDFragment pDDFragment, View view, MainSearchViewModel mainSearchViewModel) {
        this.g = view.getContext();
        this.h = pDDFragment;
        this.m = mainSearchViewModel;
        this.i = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f09035b);
        this.j = view.findViewById(R.id.pdd_res_0x7f09035c);
    }

    public void a(c cVar) {
        this.n = cVar;
    }
}
