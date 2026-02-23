package com.xunmeng.pinduoduo.timeline.friends_selection.business;

import android.app.Activity;
import android.os.Bundle;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.timeline.extension.selection.Selection;
import com.xunmeng.pinduoduo.timeline.share.service.ISocialTimelineService;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.x;
import com.xunmeng.router.Router;
import java.io.Serializable;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class i extends a {
    private JSONObject q;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e(int i, List list, Selection.a aVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(BotMessageConstants.SHARE_RESULT, i);
        bundle.putSerializable("share_friends", (Serializable) list);
        aVar.e(bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a(Activity activity, JSONObject jSONObject) {
        final int optInt = jSONObject.optInt(BotMessageConstants.SHARE_RESULT);
        final List j = a.b.h((List) jSONObject.opt("share_user_list")).m(n.f23175a).j();
        if (optInt == 0 || optInt == 1) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f).h(o.f23176a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(optInt, j) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.business.p
                private final int b;
                private final List c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    i.e(this.b, this.c, (Selection.a) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = optInt;
                    this.c = j;
                }
            });
            activity.finish();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.friends_selection.business.a
    public void b(Activity activity) {
        try {
            this.q = new JSONObject((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f).h(j.f23172a).j(null));
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        this.g = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f).h(k.f23173a).j(ImString.getString((int) R.string.app_timeline_share_chat_selected_title_v2));
    }

    @Override // com.xunmeng.pinduoduo.timeline.friends_selection.business.a
    public void d(final Activity activity, List<FriendInfo> list) {
        if (list != null && x.a(activity)) {
            ((ISocialTimelineService) Router.build("ITimelineService").getModuleService(ISocialTimelineService.class)).showChatShareDialog(activity, a.b.h(list).m(l.f23174a).j(), this.q, new com.xunmeng.pinduoduo.social.common.interfaces.c(this, activity) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.business.m
                private final i c;
                private final Activity d;

                @Override // com.xunmeng.pinduoduo.social.common.interfaces.c
                public void a(Object obj) {
                    this.c.a(this.d, (JSONObject) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.c = this;
                    this.d = activity;
                }

                @Override // com.xunmeng.pinduoduo.social.common.interfaces.c
                public void b() {
                    com.xunmeng.pinduoduo.social.common.interfaces.d.a(this);
                }
            });
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075cc", "0");
        }
    }

    public i(com.xunmeng.pinduoduo.timeline.extension.selection.d dVar) {
        super(dVar);
    }

    @Override // com.xunmeng.pinduoduo.timeline.friends_selection.business.a
    public void c(Activity activity) {
    }
}
