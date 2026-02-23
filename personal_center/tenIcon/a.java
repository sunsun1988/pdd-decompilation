package com.xunmeng.pinduoduo.personal_center.tenIcon;

import android.app.Activity;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.google.gson.JsonObject;
import com.google.gson.g;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.personal_center.util.p;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.util.aa;
import java.util.HashMap;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    static final /* synthetic */ boolean f19201a = true;
    private final TextView d;
    private final ImageView e;

    public void b(final c cVar) {
        l.O(this.d, cVar.text);
        if (cVar.f19203a == null) {
            return;
        }
        GlideUtils.with(this.itemView.getContext()).load(cVar.imgUrl).into(this.e);
        this.itemView.setOnClickListener(new View.OnClickListener(cVar) { // from class: com.xunmeng.pinduoduo.personal_center.tenIcon.b

            /* renamed from: a  reason: collision with root package name */
            private final c f19202a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.c(this.f19202a, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19202a = cVar;
            }
        });
    }

    public a(View view) {
        super(view);
        this.e = (ImageView) view.findViewById(R.id.pdd_res_0x7f090034);
        this.d = (TextView) view.findViewById(R.id.name);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(c cVar, View view) {
        if (aa.a()) {
            return;
        }
        HashMap hashMap = new HashMap();
        p.a(hashMap, cVar.trackInfo);
        EventTrackSafetyUtils.trackEvent(view.getContext(), new EventWrapper(EventStat.Op.CLICK), hashMap);
        try {
            if ((view.getContext() instanceof Activity) && !TextUtils.isEmpty(cVar.url)) {
                Activity activity = (Activity) view.getContext();
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("title", cVar.text);
                g gVar = new g();
                for (int i = 0; i < cVar.f19203a.size(); i++) {
                    JsonObject jsonObject2 = (JsonObject) JSONFormatUtils.fromJson(JSONFormatUtils.toJson(cVar.f19203a.get(i)), JsonObject.class);
                    if (jsonObject2 != null) {
                        jsonObject2.add("red_dot_type", cVar.f19203a.get(i).redDotInfo);
                    }
                    gVar.d(jsonObject2);
                }
                jsonObject.add("android_icons", gVar);
                if (!f19201a && cVar.url == null) {
                    throw new AssertionError();
                }
                j.w().b(cVar.url).f(jsonObject).c("pdd_personal_fold_icons_pop").j().i().o(500).k(f19201a).A(activity);
            }
        } catch (Exception e) {
            PLog.e("FolderViewHolder", "popCollapse error, ", e);
        }
    }
}
