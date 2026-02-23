package com.xunmeng.pinduoduo.timeline.new_moments.base;

import android.content.Context;
import android.view.View;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.social.common.entity.AddRecUserFriends;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.new_moments.a.ab;
import com.xunmeng.pinduoduo.social.new_moments.event.SectionEvent;
import com.xunmeng.pinduoduo.timeline.entity.ModuleGuideStarFriendData;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.manager.k;
import com.xunmeng.pinduoduo.util.x;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class c<T extends ab> extends a<T> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f23880a;

    private void o(String str, AddRecUserFriends addRecUserFriends) {
        if (com.android.efix.d.c(new Object[]{str, addRecUserFriends}, this, f23880a, false, 23546).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rec_friends", addRecUserFriends);
            jSONObject.put("broadcast_sn", str);
        } catch (Exception e) {
            PLog.e("AbstractFallbackCell", "showAddFriendsComponent", e);
        }
        if (this.y != null) {
            this.y.h(SectionEvent.obtain("cell_action_add_friends_horizontal_scroll", jSONObject));
        }
    }

    public void f(Context context, Moment moment) {
        if (!com.android.efix.d.c(new Object[]{context, moment}, this, f23880a, false, 16744).f1422a && x.a(context) && moment != null) {
            if (!F()) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075in", "0");
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075ir", "0");
            }
        }
    }

    public void g(Moment moment) {
        if (!com.android.efix.d.c(new Object[]{moment}, this, f23880a, false, 16747).f1422a && F()) {
            com.xunmeng.pinduoduo.timeline.helper.e.c().e(this.itemView.getContext(), moment, true, null);
        }
    }

    public void h(Moment moment, ModuleServiceCallback<ModuleGuideStarFriendData> moduleServiceCallback) {
        if (!com.android.efix.d.c(new Object[]{moment, moduleServiceCallback}, this, f23880a, false, 23541).f1422a && F()) {
            com.xunmeng.pinduoduo.timeline.helper.e.c().e(this.itemView.getContext(), moment, true, moduleServiceCallback);
        }
    }

    public void l(Moment moment) {
        if (com.android.efix.d.c(new Object[]{moment}, this, f23880a, false, 16749).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.timeline.manager.k.c().d()) {
            final String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(d.f23881a).j(com.pushsdk.a.d);
            final com.xunmeng.pinduoduo.timeline.m.a aVar = new com.xunmeng.pinduoduo.timeline.m.a();
            h(moment, new ModuleServiceCallback(aVar) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.base.e

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.timeline.m.a f23882a;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    c.P(this.f23882a, (ModuleGuideStarFriendData) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23882a = aVar;
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str2) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str2);
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str2, String str3) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str2, str3);
                }
            });
            com.xunmeng.pinduoduo.timeline.manager.k.g(str, this, this.itemView.getContext(), this.x, this.y, new k.a(this, aVar, str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.base.f
                private final c b;
                private final com.xunmeng.pinduoduo.timeline.m.a c;
                private final String d;

                @Override // com.xunmeng.pinduoduo.timeline.manager.k.a
                public void a(boolean z, AddRecUserFriends addRecUserFriends) {
                    this.b.n(this.c, this.d, z, addRecUserFriends);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = aVar;
                    this.d = str;
                }
            });
            return;
        }
        g(moment);
    }

    public void m(Moment moment) {
        if (!com.android.efix.d.c(new Object[]{moment}, this, f23880a, false, 23548).f1422a && moment != null && moment.getRouteType() != 1 && !F()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075iY", "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void P(com.xunmeng.pinduoduo.timeline.m.a aVar, ModuleGuideStarFriendData moduleGuideStarFriendData) {
        aVar.b = moduleGuideStarFriendData;
        Boolean bool = aVar.f23475a;
        if (bool != null && !com.xunmeng.pinduoduo.aop_defensor.p.g(bool) && moduleGuideStarFriendData != null) {
            com.xunmeng.pinduoduo.timeline.helper.e.f(moduleGuideStarFriendData);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(com.xunmeng.pinduoduo.timeline.m.a aVar, String str, boolean z, AddRecUserFriends addRecUserFriends) {
        aVar.f23475a = Boolean.valueOf(z);
        if (z) {
            o(str, addRecUserFriends);
            return;
        }
        ModuleGuideStarFriendData moduleGuideStarFriendData = aVar.b;
        if (moduleGuideStarFriendData != null) {
            com.xunmeng.pinduoduo.timeline.helper.e.f(moduleGuideStarFriendData);
        }
    }

    public c(View view) {
        super(view);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    public void e(T t) {
    }
}
