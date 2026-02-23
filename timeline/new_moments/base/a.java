package com.xunmeng.pinduoduo.timeline.new_moments.base;

import android.view.View;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.social.new_moments.a.ab;
import com.xunmeng.pinduoduo.timeline.b.ap;
import com.xunmeng.pinduoduo.timeline.h.be;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class a<T extends ab> extends be {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f23878a = ap.x();
    private int f;
    public T i;

    protected abstract void e(T t);

    private static void g(JsonElement jsonElement) {
        if (jsonElement == null) {
            return;
        }
        if (jsonElement.isJsonObject()) {
            Iterator<Map.Entry<String, JsonElement>> it = jsonElement.getAsJsonObject().entrySet().iterator();
            while (it.hasNext()) {
                JsonElement value = it.next().getValue();
                if (value.isJsonPrimitive()) {
                    com.google.gson.l asJsonPrimitive = value.getAsJsonPrimitive();
                    if (asJsonPrimitive.c() && !asJsonPrimitive.getAsBoolean()) {
                        it.remove();
                    } else if (asJsonPrimitive.d() && asJsonPrimitive.getAsNumber().intValue() == 0) {
                        it.remove();
                    }
                } else {
                    g(value);
                }
            }
        } else if (jsonElement.isJsonArray()) {
            Iterator<JsonElement> it2 = jsonElement.getAsJsonArray().iterator();
            while (it2.hasNext()) {
                JsonElement next = it2.next();
                if (next.isJsonPrimitive()) {
                    com.google.gson.l asJsonPrimitive2 = next.getAsJsonPrimitive();
                    if (asJsonPrimitive2.c() && !asJsonPrimitive2.getAsBoolean()) {
                        it2.remove();
                    } else if (asJsonPrimitive2.d() && asJsonPrimitive2.getAsNumber().intValue() == 0) {
                        it2.remove();
                    }
                } else {
                    g(next);
                }
            }
        }
    }

    private void h(T t) {
        if (this.itemView == null) {
            return;
        }
        this.itemView.setTag(R.id.pdd_res_0x7f0902b1, t);
    }

    public void j(T t) {
        if (t == null) {
            return;
        }
        this.f++;
        this.i = t;
        h(t);
        e(t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean k(View view) {
        T t = this.i;
        int i = 0;
        if (t == null || t.s == null) {
            return false;
        }
        int i2 = -1;
        if (this.y != null && this.i.t != null) {
            i2 = this.y.k(this.i.t);
            i = this.i.t.d();
        }
        int layoutPosition = getLayoutPosition();
        JsonObject jsonObject = (JsonObject) JSONFormatUtils.fromJson(JSONFormatUtils.toJson(this.i.s), JsonObject.class);
        g(jsonObject);
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("cell_name", getClass().getSimpleName() + "@" + Integer.toHexString(com.xunmeng.pinduoduo.aop_defensor.l.q(this)));
        jsonObject2.addProperty("cell_refresh_cnt", Integer.valueOf(this.f));
        jsonObject2.addProperty("cell_index", Integer.valueOf(layoutPosition));
        jsonObject2.addProperty("section_index", Integer.valueOf(i2));
        jsonObject2.addProperty("section_rows_cnt", Integer.valueOf(i));
        jsonObject2.add("section_data", jsonObject);
        RouterService.getInstance().go(view.getContext(), r.a(ImString.getString((int) R.string.app_timeline_json_debug_page_url)).buildUpon().appendQueryParameter("_lego_data_model", jsonObject2.toString()).toString(), null);
        return true;
    }

    public a(View view) {
        super(view);
        this.f = 0;
        if (f23878a) {
            Object tag = view.getTag(R.id.pdd_res_0x7f0902b0);
            if (tag instanceof PDDFragment) {
                this.v = (PDDFragment) tag;
            }
        }
        if (ci.bf()) {
            view.setOnLongClickListener(new View.OnLongClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.base.b

                /* renamed from: a  reason: collision with root package name */
                private final a f23879a;

                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view2) {
                    return this.f23879a.k(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23879a = this;
                }
            });
        }
    }
}
