package com.xunmeng.pinduoduo.lego.v8.component;

import com.xunmeng.pinduoduo.app_default_home.banner.ActivityBannerInfo;
import com.xunmeng.pinduoduo.event.error.ErrorCode;
import com.xunmeng.pinduoduo.lego.interfaces.ILegoMainAppService;
import com.xunmeng.pinduoduo.lego.v8.component.a;
import com.xunmeng.pinduoduo.lego.v8.component.ae;
import com.xunmeng.pinduoduo.lego.v8.component.ag;
import com.xunmeng.pinduoduo.lego.v8.component.ah;
import com.xunmeng.pinduoduo.lego.v8.component.aj;
import com.xunmeng.pinduoduo.lego.v8.component.al;
import com.xunmeng.pinduoduo.lego.v8.component.an;
import com.xunmeng.pinduoduo.lego.v8.component.ap;
import com.xunmeng.pinduoduo.lego.v8.component.l;
import com.xunmeng.pinduoduo.lego.v8.component.p;
import com.xunmeng.pinduoduo.lego.v8.component.r;
import com.xunmeng.pinduoduo.lego.v8.component.t;
import com.xunmeng.pinduoduo.lego.v8.component.v;
import com.xunmeng.router.Router;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class n implements com.xunmeng.pinduoduo.lego.dependency.b {
    @Override // com.xunmeng.pinduoduo.lego.dependency.b
    public void a(Map<Integer, a.InterfaceC0700a> map, Map<Integer, Class> map2) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, 82, new an.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(map2, 82, an.class);
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, 87, new l.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(map2, 87, l.class);
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, 85, new aj.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(map2, 85, aj.class);
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, 2, new ah.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(map2, 2, ah.class);
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, 80, new t.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(map2, 80, t.class);
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, 3, new al.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(map2, 3, al.class);
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, 170, new ae.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(map2, 170, ae.class);
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, 30, new p.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(map2, 30, p.class);
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, 286, new ap.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(map2, 286, ap.class);
        ((ILegoMainAppService) Router.build("ILegoMainAppService").getModuleService(ILegoMainAppService.class)).injectExtraMainAppComponent(map, map2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, 339, new r.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(map2, 339, r.class);
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, 120, new v.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(map2, 120, v.class);
        Integer valueOf = Integer.valueOf((int) ActivityBannerInfo.CHANNEL_DOUBLE_FLIP);
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, valueOf, new an.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(map2, valueOf, an.class);
        Integer valueOf2 = Integer.valueOf((int) ErrorCode.EVENT_NETWORK_NO_CALLBACK);
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, valueOf2, new ag.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(map2, valueOf2, ag.class);
    }
}
