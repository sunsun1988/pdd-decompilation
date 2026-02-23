package com.xunmeng.pinduoduo.chat.foundation.legoFunction;

import android.content.Context;
import com.google.gson.JsonObject;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.biz.lego.common.ChatLegoFunctionRegister;
import com.xunmeng.pinduoduo.chat.biz.recommend.ITimeRecommendService;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.DefaultMessage;
import com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.legocard.props.LegoCardProps;
import com.xunmeng.router.Router;
import java.util.HashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class nh extends a {
    private final ChatLegoFunctionRegister E = new ChatLegoFunctionRegister();

    private com.xunmeng.pinduoduo.lego.v8.g.a F(com.xunmeng.pinduoduo.chat.base.lego.au auVar) {
        return this.E.H(auVar.f9003a, auVar.b);
    }

    private com.xunmeng.pinduoduo.lego.v8.g.a gr(com.xunmeng.pinduoduo.chat.base.lego.au auVar) {
        Object b = m.b.a(auVar.e).g(np.f11345a).b();
        if (b instanceof LegoCardProps) {
            return this.E.G(auVar.f9003a, (LegoCardProps) b);
        }
        return nq.b;
    }

    private com.xunmeng.pinduoduo.lego.v8.g.a gs(final com.xunmeng.pinduoduo.chat.base.lego.au auVar) {
        return new com.xunmeng.pinduoduo.lego.v8.g.a(auVar) { // from class: com.xunmeng.pinduoduo.chat.foundation.legoFunction.nr
            private final com.xunmeng.pinduoduo.chat.base.lego.au b;

            @Override // com.xunmeng.pinduoduo.lego.v8.g.a
            public Object a(List list, Context context) {
                return nh.gh(this.b, list, context);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = auVar;
            }
        };
    }

    private com.xunmeng.pinduoduo.lego.service.a gt(final com.xunmeng.pinduoduo.chat.base.lego.au auVar) {
        return new com.xunmeng.pinduoduo.lego.service.a(auVar) { // from class: com.xunmeng.pinduoduo.chat.foundation.legoFunction.ns
            private final com.xunmeng.pinduoduo.chat.base.lego.au b;

            @Override // com.xunmeng.pinduoduo.lego.service.a
            public Object a(List list, Context context) {
                return nh.gg(this.b, list, context);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = auVar;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ com.xunmeng.pinduoduo.chat.base.lego.a gn(com.xunmeng.pinduoduo.chat.base.lego.au auVar) {
        return new com.xunmeng.pinduoduo.chat.base.lego.a(gt(auVar), null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ com.xunmeng.pinduoduo.chat.base.lego.a go(com.xunmeng.pinduoduo.chat.base.lego.au auVar) {
        return new com.xunmeng.pinduoduo.chat.base.lego.a(null, gs(auVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ com.xunmeng.pinduoduo.chat.base.lego.a gp(com.xunmeng.pinduoduo.chat.base.lego.au auVar) {
        return new com.xunmeng.pinduoduo.chat.base.lego.a(null, gr(auVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ com.xunmeng.pinduoduo.chat.base.lego.a gq(com.xunmeng.pinduoduo.chat.base.lego.au auVar) {
        return new com.xunmeng.pinduoduo.chat.base.lego.a(null, F(auVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object gg(com.xunmeng.pinduoduo.chat.base.lego.au auVar, List list, Context context) throws Exception {
        Integer num;
        if (!com.xunmeng.pinduoduo.chat.base.c.b.b(list) && list.size() >= 1) {
            JsonObject jsonObject = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(list.get(0).toString(), JsonObject.class);
            boolean m = com.xunmeng.pinduoduo.basekit.util.l.m(jsonObject, "isGroup");
            boolean m2 = com.xunmeng.pinduoduo.basekit.util.l.m(jsonObject, "isInterestGroup");
            String j = com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, GroupMemberFTSPO.GROUP_ID);
            if (jsonObject != null && jsonObject.has("groupTag")) {
                num = Integer.valueOf(com.xunmeng.pinduoduo.basekit.util.l.q(jsonObject, "groupTag"));
            } else {
                num = null;
            }
            if (auVar.b instanceof PDDFragment) {
                ((ITimeRecommendService) Router.build("ITimeRecommendService").getModuleService(ITimeRecommendService.class)).jumpToTimeLineGoodsSelectPage((PDDFragment) auVar.b, m, m2, j, num);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object gh(com.xunmeng.pinduoduo.chat.base.lego.au auVar, List list, Context context) throws Exception {
        if (!com.xunmeng.pinduoduo.chat.base.c.b.b(list)) {
            JsonObject jsonObject = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(((Parser.Node) list.get(0)).toString(), JsonObject.class);
            int intValue = ((Integer) m.b.a(jsonObject).g(nt.f11346a).g(nu.f11347a).c(0)).intValue();
            JsonObject jsonObject2 = (JsonObject) m.b.a(jsonObject).g(nk.f11340a).g(nl.f11341a).b();
            Object b = m.b.a(auVar.e).g(nm.f11342a).b();
            if (b instanceof MsgPageProps) {
                JsonObject jsonObject3 = new JsonObject();
                jsonObject3.add("info", jsonObject2);
                jsonObject3.addProperty("type", Integer.valueOf(intValue));
                MsgPageProps msgPageProps = (MsgPageProps) b;
                DefaultMessage.sendMessage(msgPageProps.identifier, intValue, msgPageProps.selfUserId, msgPageProps.uid, jsonObject3);
                return null;
            }
            return null;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.legoFunction.a, com.xunmeng.pinduoduo.chat.base.lego.b
    public HashMap<Integer, com.xunmeng.pinduoduo.arch.foundation.a.c<com.xunmeng.pinduoduo.chat.base.lego.au, com.xunmeng.pinduoduo.chat.base.lego.a>> k() {
        HashMap<Integer, com.xunmeng.pinduoduo.arch.foundation.a.c<com.xunmeng.pinduoduo.chat.base.lego.au, com.xunmeng.pinduoduo.chat.base.lego.a>> k = super.k();
        if (k == null) {
            k = new HashMap<>();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(k, 8059, new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.chat.foundation.legoFunction.ni

            /* renamed from: a  reason: collision with root package name */
            private final nh f11338a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f11338a.gq((com.xunmeng.pinduoduo.chat.base.lego.au) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11338a = this;
            }
        });
        com.xunmeng.pinduoduo.aop_defensor.l.K(k, 8081, new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.chat.foundation.legoFunction.nj

            /* renamed from: a  reason: collision with root package name */
            private final nh f11339a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f11339a.gp((com.xunmeng.pinduoduo.chat.base.lego.au) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11339a = this;
            }
        });
        com.xunmeng.pinduoduo.aop_defensor.l.K(k, 8100, new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.chat.foundation.legoFunction.nn

            /* renamed from: a  reason: collision with root package name */
            private final nh f11343a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f11343a.go((com.xunmeng.pinduoduo.chat.base.lego.au) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11343a = this;
            }
        });
        com.xunmeng.pinduoduo.aop_defensor.l.K(k, 8111, new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.chat.foundation.legoFunction.no

            /* renamed from: a  reason: collision with root package name */
            private final nh f11344a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f11344a.gn((com.xunmeng.pinduoduo.chat.base.lego.au) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11344a = this;
            }
        });
        return k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object gl(List list, Context context) throws Exception {
        return null;
    }
}
