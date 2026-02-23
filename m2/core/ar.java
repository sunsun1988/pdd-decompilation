package com.xunmeng.pinduoduo.m2.core;

import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.app_default_home.banner.ActivityBannerInfo;
import com.xunmeng.pinduoduo.entity.Coupon;
import com.xunmeng.pinduoduo.m2.core.BaseTValue;
import com.xunmeng.pinduoduo.m2.m2function.M2DigestFunctions;
import com.xunmeng.pinduoduo.m2.m2function.M2Error;
import com.xunmeng.pinduoduo.popup.highlayer.model.CompleteModel;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.timeline.constant.Consts;
import com.xunmeng.pinduoduo.timeline.extension.utils.urlcompare.LangUtils;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ar {
    private static ao q;

    public static void a(com.xunmeng.el.v8.core.f fVar, int i, int i2, int i3, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
        com.xunmeng.pinduoduo.m2.m2function.k kVar;
        ak akVar = fVar.d.f17259a;
        akVar.l = false;
        akVar.m = i;
        akVar.n = i2;
        akVar.o = -1;
        akVar.p = false;
        try {
            if (fVar.r.c) {
                switch (i3) {
                    case 1002:
                    case 1003:
                    case 1004:
                    case 1005:
                        break;
                    default:
                        bg.g("0", i3, 2, fVar.r);
                        break;
                }
            }
            if (i3 != 91) {
                if (i3 != 92) {
                    if (i3 != 130) {
                        if (i3 != 131) {
                            switch (i3) {
                                case 11:
                                    com.xunmeng.pinduoduo.m2.core.a.f.a(fVar);
                                    break;
                                case 14:
                                    com.xunmeng.pinduoduo.m2.core.a.e.b(fVar);
                                    break;
                                case 42:
                                    com.xunmeng.pinduoduo.m2.m2function.j.e(fVar);
                                    break;
                                case 43:
                                    com.xunmeng.pinduoduo.m2.m2function.j.f(fVar);
                                    break;
                                case 44:
                                    com.xunmeng.pinduoduo.m2.m2function.j.j(fVar);
                                    break;
                                case 45:
                                    com.xunmeng.pinduoduo.m2.m2function.j.g(fVar);
                                    break;
                                case 46:
                                    com.xunmeng.pinduoduo.m2.m2function.j.h(fVar);
                                    break;
                                case 47:
                                    com.xunmeng.pinduoduo.m2.m2function.j.k(fVar);
                                    break;
                                case 48:
                                    com.xunmeng.pinduoduo.m2.m2function.j.i(fVar);
                                    break;
                                case 49:
                                    com.xunmeng.pinduoduo.m2.m2function.j.o(fVar);
                                    break;
                                case 50:
                                    com.xunmeng.pinduoduo.m2.m2function.j.p(fVar);
                                    break;
                                case 51:
                                    com.xunmeng.pinduoduo.m2.m2function.j.n(fVar);
                                    break;
                                case 52:
                                    com.xunmeng.pinduoduo.m2.m2function.j.q(fVar);
                                    break;
                                case 53:
                                    com.xunmeng.pinduoduo.m2.m2function.j.l(fVar);
                                    break;
                                case 54:
                                    com.xunmeng.pinduoduo.m2.m2function.j.m(fVar);
                                    break;
                                case 56:
                                    com.xunmeng.pinduoduo.m2.core.a.i.A(fVar);
                                    break;
                                case 87:
                                    com.xunmeng.pinduoduo.m2.core.a.k.r(fVar);
                                    break;
                                case 89:
                                    com.xunmeng.pinduoduo.m2.core.a.h.v(fVar);
                                    break;
                                case TDnsSourceType.kDSourceSession /* 128 */:
                                    fVar.d.f = n(0, fVar);
                                    fVar.d.g = fVar.v();
                                    throw new M2Error.JSError(fVar);
                                case 158:
                                    com.xunmeng.pinduoduo.m2.core.a.a.d(fVar);
                                    break;
                                case 166:
                                    com.xunmeng.pinduoduo.m2.core.a.j.d(fVar);
                                    break;
                                case 167:
                                    com.xunmeng.pinduoduo.m2.m2function.r.a(fVar);
                                    break;
                                case 168:
                                    com.xunmeng.pinduoduo.m2.m2function.r.b(fVar);
                                    break;
                                case 169:
                                    com.xunmeng.pinduoduo.m2.m2function.r.c(fVar);
                                    break;
                                case 170:
                                    com.xunmeng.pinduoduo.m2.m2function.r.d(fVar);
                                    break;
                                case 172:
                                    com.xunmeng.pinduoduo.m2.core.a.i.b(fVar);
                                    break;
                                case 189:
                                    com.xunmeng.pinduoduo.m2.core.a.h.u(fVar);
                                    break;
                                case 190:
                                    com.xunmeng.pinduoduo.m2.core.a.k.p(fVar);
                                    break;
                                case 192:
                                    com.xunmeng.pinduoduo.m2.core.a.k.b(fVar);
                                    break;
                                case 196:
                                    com.xunmeng.pinduoduo.m2.core.a.k.m(fVar);
                                    break;
                                case 199:
                                    com.xunmeng.pinduoduo.m2.core.a.k.c(fVar);
                                    break;
                                case CommandConfig.VIDEO_DUMP /* 200 */:
                                    com.xunmeng.pinduoduo.m2.m2function.e.d(fVar);
                                    break;
                                case 201:
                                    com.xunmeng.pinduoduo.m2.core.a.k.e(fVar);
                                    break;
                                case 202:
                                    com.xunmeng.pinduoduo.m2.core.a.k.f(fVar);
                                    break;
                                case 203:
                                    com.xunmeng.pinduoduo.m2.core.a.k.g(fVar);
                                    break;
                                case 204:
                                    com.xunmeng.pinduoduo.m2.core.a.k.h(fVar);
                                    break;
                                case 205:
                                    com.xunmeng.pinduoduo.m2.core.a.k.i(fVar);
                                    break;
                                case 206:
                                    com.xunmeng.pinduoduo.m2.core.a.k.n(fVar);
                                    break;
                                case 207:
                                    com.xunmeng.pinduoduo.m2.m2function.e.e(fVar);
                                    break;
                                case 208:
                                    com.xunmeng.pinduoduo.m2.core.a.k.d(fVar);
                                    break;
                                case 209:
                                    com.xunmeng.pinduoduo.m2.m2function.e.f(fVar);
                                    break;
                                case 279:
                                    com.xunmeng.pinduoduo.m2.m2function.o.h(fVar, cVar);
                                    break;
                                case 280:
                                    com.xunmeng.pinduoduo.m2.core.a.i.c(fVar);
                                    break;
                                case 281:
                                    com.xunmeng.pinduoduo.m2.core.a.i.e(fVar);
                                    break;
                                case 283:
                                    com.xunmeng.pinduoduo.m2.core.a.i.g(fVar);
                                    break;
                                case 284:
                                    com.xunmeng.pinduoduo.m2.core.a.i.h(fVar);
                                    break;
                                case 285:
                                    com.xunmeng.pinduoduo.m2.core.a.i.i(fVar);
                                    break;
                                case 287:
                                    com.xunmeng.pinduoduo.m2.m2function.y.e(fVar, cVar);
                                    break;
                                case 288:
                                    com.xunmeng.pinduoduo.m2.m2function.y.g(fVar, cVar);
                                    break;
                                case 289:
                                    com.xunmeng.pinduoduo.m2.m2function.y.h(fVar, cVar);
                                    break;
                                case 290:
                                    com.xunmeng.pinduoduo.m2.m2function.y.i(fVar, cVar);
                                    break;
                                case 291:
                                    com.xunmeng.pinduoduo.m2.m2function.z.q(fVar);
                                    break;
                                case 292:
                                    com.xunmeng.pinduoduo.m2.m2function.y.j(fVar, cVar);
                                    break;
                                case 293:
                                    com.xunmeng.pinduoduo.m2.m2function.y.k(fVar, cVar);
                                    break;
                                case 294:
                                    com.xunmeng.pinduoduo.m2.m2function.p.B(fVar, cVar);
                                    break;
                                case 296:
                                    com.xunmeng.pinduoduo.m2.m2function.c.b(fVar, cVar);
                                    break;
                                case 299:
                                    com.xunmeng.pinduoduo.m2.m2function.aj.a(fVar, cVar);
                                    break;
                                case 300:
                                    com.xunmeng.pinduoduo.m2.m2function.p.D(fVar, cVar);
                                    break;
                                case 301:
                                    com.xunmeng.pinduoduo.m2.m2function.p.E(fVar, cVar);
                                    break;
                                case 302:
                                    com.xunmeng.pinduoduo.m2.m2function.f.c(fVar, cVar);
                                    break;
                                case 303:
                                    com.xunmeng.pinduoduo.m2.m2function.f.d(fVar, cVar);
                                    break;
                                case 304:
                                    com.xunmeng.pinduoduo.m2.m2function.f.e(fVar, cVar);
                                    break;
                                case 305:
                                    com.xunmeng.pinduoduo.m2.m2function.aj.b(fVar, cVar);
                                    break;
                                case 306:
                                    com.xunmeng.pinduoduo.m2.m2function.p.F(fVar, cVar);
                                    break;
                                case 307:
                                    com.xunmeng.pinduoduo.m2.m2function.f.f(fVar, cVar);
                                    break;
                                case 316:
                                    aq.a(fVar);
                                    break;
                                case 317:
                                    com.xunmeng.pinduoduo.m2.m2function.o.c(fVar, cVar);
                                    break;
                                case 318:
                                    com.xunmeng.pinduoduo.m2.m2function.o.d(fVar, cVar);
                                    break;
                                case 319:
                                    com.xunmeng.pinduoduo.m2.m2function.o.e(fVar, cVar);
                                    break;
                                case 320:
                                    com.xunmeng.pinduoduo.m2.m2function.aj.c(fVar, cVar);
                                    break;
                                case 321:
                                    com.xunmeng.pinduoduo.m2.m2function.ai.c(fVar, cVar);
                                    break;
                                case 322:
                                    com.xunmeng.pinduoduo.m2.m2function.ai.d(fVar, cVar);
                                    break;
                                case 324:
                                    com.xunmeng.pinduoduo.m2.m2function.o.j(fVar, cVar);
                                    break;
                                case 325:
                                    com.xunmeng.pinduoduo.m2.m2function.o.f(fVar, cVar);
                                    break;
                                case 326:
                                    com.xunmeng.pinduoduo.m2.m2function.o.g(fVar, cVar);
                                    break;
                                case 327:
                                    com.xunmeng.pinduoduo.m2.m2function.p.I(fVar, cVar);
                                    break;
                                case 330:
                                    com.xunmeng.pinduoduo.m2.m2function.c.b(fVar, cVar);
                                    break;
                                case 332:
                                    com.xunmeng.pinduoduo.m2.m2function.w.p(fVar);
                                    break;
                                case 333:
                                    com.xunmeng.pinduoduo.m2.m2function.w.q(fVar);
                                    break;
                                case 334:
                                    com.xunmeng.pinduoduo.m2.m2function.f.a(fVar, cVar);
                                    break;
                                case 335:
                                    com.xunmeng.pinduoduo.m2.m2function.f.b(fVar, cVar);
                                    break;
                                case 336:
                                    com.xunmeng.pinduoduo.m2.m2function.w.s(fVar, cVar);
                                    break;
                                case 337:
                                    com.xunmeng.pinduoduo.m2.m2function.w.t(fVar, cVar);
                                    break;
                                case 398:
                                    com.xunmeng.pinduoduo.m2.core.a.h.g(fVar);
                                    break;
                                case 399:
                                    com.xunmeng.pinduoduo.m2.core.a.h.h(fVar);
                                    break;
                                case 400:
                                    com.xunmeng.pinduoduo.m2.core.a.h.i(fVar);
                                    break;
                                case 401:
                                    com.xunmeng.pinduoduo.m2.core.a.h.j(fVar);
                                    break;
                                case 402:
                                    com.xunmeng.pinduoduo.m2.core.a.h.k(fVar);
                                    break;
                                case 403:
                                    com.xunmeng.pinduoduo.m2.core.a.h.l(fVar);
                                    break;
                                case 404:
                                    com.xunmeng.pinduoduo.m2.core.a.h.m(fVar);
                                    break;
                                case 437:
                                    com.xunmeng.pinduoduo.m2.core.a.h.n(fVar);
                                    break;
                                case 438:
                                    com.xunmeng.pinduoduo.m2.core.a.h.p(fVar);
                                    break;
                                case 439:
                                    com.xunmeng.pinduoduo.lego.v8.g.g.a(fVar, cVar);
                                    break;
                                case 440:
                                    com.xunmeng.pinduoduo.m2.core.a.h.q(fVar);
                                    break;
                                case 441:
                                    com.xunmeng.pinduoduo.m2.core.a.h.t(fVar);
                                    break;
                                case 442:
                                    com.xunmeng.pinduoduo.m2.core.a.h.s(fVar);
                                    break;
                                case 443:
                                    com.xunmeng.pinduoduo.m2.m2function.o.b(fVar, cVar);
                                    break;
                                case 444:
                                    com.xunmeng.pinduoduo.m2.m2function.ac.a(fVar, cVar);
                                    break;
                                case 445:
                                    com.xunmeng.pinduoduo.m2.m2function.y.l(fVar, cVar);
                                    break;
                                case 446:
                                    com.xunmeng.pinduoduo.m2.m2function.z.g(fVar, cVar);
                                    break;
                                case 447:
                                    com.xunmeng.pinduoduo.m2.m2function.y.m(fVar, cVar);
                                    break;
                                case 452:
                                    com.xunmeng.pinduoduo.m2.m2function.w.c(fVar);
                                    break;
                                case 453:
                                    com.xunmeng.pinduoduo.m2.m2function.w.g(fVar);
                                    break;
                                case 454:
                                    com.xunmeng.pinduoduo.m2.m2function.w.k(fVar);
                                    break;
                                case 455:
                                    com.xunmeng.pinduoduo.m2.m2function.w.i(fVar);
                                    break;
                                case 456:
                                    com.xunmeng.pinduoduo.m2.m2function.w.o(fVar);
                                    break;
                                case 462:
                                    com.xunmeng.pinduoduo.m2.m2function.y.n(fVar, cVar);
                                    break;
                                case 463:
                                    com.xunmeng.pinduoduo.m2.m2function.o.k(fVar, cVar);
                                    break;
                                case 464:
                                    com.xunmeng.pinduoduo.m2.m2function.o.l(fVar, cVar);
                                    break;
                                case 465:
                                    com.xunmeng.pinduoduo.m2.m2function.w.b(fVar);
                                    break;
                                case 466:
                                    com.xunmeng.pinduoduo.m2.m2function.w.f(fVar);
                                    break;
                                case 467:
                                    com.xunmeng.pinduoduo.m2.m2function.w.j(fVar);
                                    break;
                                case 468:
                                    com.xunmeng.pinduoduo.m2.m2function.w.h(fVar);
                                    break;
                                case 469:
                                    com.xunmeng.pinduoduo.m2.core.a.h.r(fVar);
                                    break;
                                case 475:
                                    com.xunmeng.pinduoduo.lego.v8.g.c.g(fVar, cVar);
                                    break;
                                case 481:
                                    com.xunmeng.pinduoduo.m2.m2function.w.l(fVar);
                                    break;
                                case 482:
                                    com.xunmeng.pinduoduo.m2.m2function.w.n(fVar);
                                    break;
                                case 483:
                                    com.xunmeng.pinduoduo.m2.m2function.o.m(fVar, cVar);
                                    break;
                                case 484:
                                    com.xunmeng.pinduoduo.m2.m2function.o.n(fVar, cVar);
                                    break;
                                case 485:
                                    com.xunmeng.pinduoduo.m2.m2function.o.A(fVar, cVar);
                                    break;
                                case 486:
                                    com.xunmeng.pinduoduo.m2.m2function.y.b(fVar, cVar);
                                    break;
                                case 487:
                                    com.xunmeng.pinduoduo.m2.m2function.o.v(fVar, cVar);
                                    break;
                                case 488:
                                    com.xunmeng.pinduoduo.m2.m2function.o.w(fVar, cVar);
                                    break;
                                case 489:
                                    com.xunmeng.pinduoduo.m2.m2function.p.G(fVar, cVar);
                                    break;
                                case 490:
                                    com.xunmeng.pinduoduo.m2.m2function.p.H(fVar, cVar);
                                    break;
                                case 491:
                                    com.xunmeng.pinduoduo.lego.v8.g.w.b(fVar, cVar);
                                    break;
                                case 492:
                                    com.xunmeng.pinduoduo.m2.m2function.ak.b(fVar, cVar);
                                    break;
                                case 493:
                                    com.xunmeng.pinduoduo.m2.m2function.ak.a(fVar, cVar);
                                    break;
                                case 494:
                                    com.xunmeng.pinduoduo.m2.m2function.ak.c(fVar);
                                    break;
                                case 495:
                                    com.xunmeng.pinduoduo.m2.m2function.ak.d(fVar);
                                    break;
                                case 496:
                                    com.xunmeng.pinduoduo.m2.m2function.ak.e(fVar);
                                    break;
                                case 497:
                                    com.xunmeng.pinduoduo.m2.m2function.ak.f(fVar);
                                    break;
                                case 498:
                                    com.xunmeng.pinduoduo.m2.m2function.ak.g(fVar);
                                    break;
                                case 499:
                                    com.xunmeng.pinduoduo.lego.v8.g.w.h(fVar, cVar);
                                    break;
                                case 500:
                                    com.xunmeng.pinduoduo.m2.m2function.ai.e(fVar, cVar);
                                    break;
                                case 501:
                                    com.xunmeng.pinduoduo.m2.m2function.y.o(fVar, cVar);
                                    break;
                                case 502:
                                    com.xunmeng.pinduoduo.m2.m2function.ai.b(fVar);
                                    break;
                                case 503:
                                    com.xunmeng.pinduoduo.m2.m2function.ai.a(fVar);
                                    break;
                                case 504:
                                    com.xunmeng.pinduoduo.lego.v8.view.b.b.b(fVar, cVar);
                                    break;
                                case 505:
                                    com.xunmeng.pinduoduo.lego.v8.view.b.b.d(fVar, cVar);
                                    break;
                                case 506:
                                    com.xunmeng.pinduoduo.m2.m2function.o.B(fVar, cVar);
                                    break;
                                case 507:
                                    com.xunmeng.pinduoduo.m2.m2function.o.C(fVar, cVar);
                                    break;
                                case 508:
                                    com.xunmeng.pinduoduo.m2.m2function.o.D(fVar, cVar);
                                    break;
                                case 509:
                                    com.xunmeng.pinduoduo.m2.core.a.k.j(fVar);
                                    break;
                                case 510:
                                    com.xunmeng.pinduoduo.m2.m2function.e.k(fVar);
                                    break;
                                case 511:
                                    com.xunmeng.pinduoduo.m2.m2function.e.l(fVar);
                                    break;
                                case 512:
                                    com.xunmeng.pinduoduo.m2.m2function.e.o(fVar);
                                    break;
                                case 513:
                                    com.xunmeng.pinduoduo.m2.m2function.e.p(fVar);
                                    break;
                                case 514:
                                    com.xunmeng.pinduoduo.m2.m2function.e.q(fVar);
                                    break;
                                case 515:
                                    com.xunmeng.pinduoduo.m2.m2function.e.r(fVar);
                                    break;
                                case 516:
                                    com.xunmeng.pinduoduo.m2.m2function.e.s(fVar);
                                    break;
                                case 517:
                                    com.xunmeng.pinduoduo.m2.m2function.e.t(fVar);
                                    break;
                                case 518:
                                    com.xunmeng.pinduoduo.m2.m2function.e.u(fVar);
                                    break;
                                case 520:
                                    com.xunmeng.pinduoduo.m2.m2function.e.v(fVar);
                                    break;
                                case 521:
                                    com.xunmeng.pinduoduo.m2.m2function.w.d(fVar);
                                    break;
                                case 522:
                                    com.xunmeng.pinduoduo.m2.m2function.g.a(fVar, cVar);
                                    break;
                                case 523:
                                    com.xunmeng.pinduoduo.m2.m2function.g.b(fVar, cVar);
                                    break;
                                case 524:
                                    com.xunmeng.pinduoduo.m2.m2function.ad.a(fVar, cVar);
                                    break;
                                case 525:
                                    com.xunmeng.pinduoduo.m2.m2function.ad.b(fVar, cVar);
                                    break;
                                case 526:
                                    com.xunmeng.pinduoduo.m2.m2function.ad.c(fVar, cVar);
                                    break;
                                case 533:
                                    com.xunmeng.pinduoduo.m2.m2function.ad.d(fVar, cVar);
                                    break;
                                case 534:
                                    com.xunmeng.pinduoduo.m2.m2function.ad.e(fVar, cVar);
                                    break;
                                case 535:
                                    com.xunmeng.pinduoduo.m2.m2function.ad.f(fVar, cVar);
                                    break;
                                case 536:
                                    com.xunmeng.pinduoduo.m2.m2function.ad.g(fVar, cVar);
                                    break;
                                case 537:
                                    com.xunmeng.pinduoduo.m2.m2function.ad.h(fVar, cVar);
                                    break;
                                case 538:
                                    com.xunmeng.pinduoduo.m2.m2function.ad.i(fVar, cVar);
                                    break;
                                case 539:
                                    com.xunmeng.pinduoduo.m2.m2function.ad.j(fVar, cVar);
                                    break;
                                case 540:
                                    com.xunmeng.pinduoduo.m2.m2function.ad.l(fVar, cVar);
                                    break;
                                case 541:
                                    com.xunmeng.pinduoduo.m2.m2function.ad.k(fVar, cVar);
                                    break;
                                case 542:
                                    com.xunmeng.pinduoduo.m2.m2function.s.a(fVar, cVar);
                                    break;
                                case 543:
                                    com.xunmeng.pinduoduo.m2.m2function.s.b(fVar, cVar);
                                    break;
                                case 544:
                                    com.xunmeng.pinduoduo.m2.m2function.s.c(fVar, cVar);
                                    break;
                                case 545:
                                    com.xunmeng.pinduoduo.m2.m2function.s.d(fVar, cVar);
                                    break;
                                case 546:
                                    com.xunmeng.pinduoduo.m2.m2function.s.g(fVar, cVar);
                                    break;
                                case 547:
                                    bb.k(fVar);
                                    break;
                                case 548:
                                    bb.j(fVar);
                                    break;
                                case 549:
                                    bb.i(fVar);
                                    break;
                                case 550:
                                    com.xunmeng.pinduoduo.m2.m2function.ag.a(i3, fVar, cVar);
                                    break;
                                case 551:
                                    com.xunmeng.pinduoduo.m2.m2function.ag.b(i3, fVar, cVar);
                                    break;
                                case 552:
                                    com.xunmeng.pinduoduo.m2.m2function.ag.c(i3, fVar, cVar);
                                    break;
                                case 553:
                                    com.xunmeng.pinduoduo.m2.m2function.ag.d(i3, fVar, cVar);
                                    break;
                                case 554:
                                    com.xunmeng.pinduoduo.m2.m2function.ag.e(i3, fVar, cVar);
                                    break;
                                case 555:
                                    com.xunmeng.pinduoduo.m2.m2function.ag.f(i3, fVar, cVar);
                                    break;
                                case 556:
                                    com.xunmeng.pinduoduo.m2.m2function.ag.g(i3, fVar, cVar);
                                    break;
                                case 557:
                                    com.xunmeng.pinduoduo.m2.m2function.ag.h(i3, fVar, cVar);
                                    break;
                                case 558:
                                    com.xunmeng.pinduoduo.m2.m2function.ag.i(i3, fVar, cVar);
                                    break;
                                case 559:
                                    com.xunmeng.pinduoduo.m2.m2function.ag.j(i3, fVar, cVar);
                                    break;
                                case 560:
                                    com.xunmeng.pinduoduo.m2.m2function.ag.k(i3, fVar, cVar);
                                    break;
                                case 561:
                                    com.xunmeng.pinduoduo.m2.m2function.ag.l(i3, fVar, cVar);
                                    break;
                                case 562:
                                    com.xunmeng.pinduoduo.m2.m2function.ag.m(i3, fVar, cVar);
                                    break;
                                case 563:
                                    com.xunmeng.pinduoduo.m2.m2function.ag.n(i3, fVar, cVar);
                                    break;
                                case 568:
                                    com.xunmeng.pinduoduo.m2.core.a.i.S(fVar);
                                    break;
                                case 569:
                                    com.xunmeng.pinduoduo.m2.core.a.i.R(fVar);
                                    break;
                                case 570:
                                    com.xunmeng.pinduoduo.m2.m2function.m.b(fVar);
                                    break;
                                case 571:
                                    com.xunmeng.pinduoduo.m2.m2function.m.d(fVar);
                                    break;
                                case 572:
                                    com.xunmeng.pinduoduo.m2.m2function.m.e(fVar);
                                    break;
                                case 573:
                                    com.xunmeng.pinduoduo.m2.m2function.m.p(fVar);
                                    break;
                                case 574:
                                    com.xunmeng.pinduoduo.m2.m2function.m.q(fVar);
                                    break;
                                case 575:
                                    com.xunmeng.pinduoduo.m2.m2function.m.s(fVar);
                                    break;
                                case 576:
                                    com.xunmeng.pinduoduo.m2.m2function.m.r(fVar);
                                    break;
                                case 577:
                                    com.xunmeng.pinduoduo.m2.m2function.m.i(fVar);
                                    break;
                                case 578:
                                    com.xunmeng.pinduoduo.m2.m2function.m.t(fVar);
                                    break;
                                case 579:
                                    com.xunmeng.pinduoduo.m2.m2function.m.u(fVar);
                                    break;
                                case 580:
                                    com.xunmeng.pinduoduo.m2.m2function.m.f(fVar);
                                    break;
                                case 581:
                                    com.xunmeng.pinduoduo.m2.m2function.m.c(fVar);
                                    break;
                                case 582:
                                    com.xunmeng.pinduoduo.m2.m2function.m.h(fVar);
                                    break;
                                case 590:
                                    com.xunmeng.pinduoduo.m2.m2function.z.n(fVar);
                                    break;
                                case 591:
                                    com.xunmeng.pinduoduo.m2.m2function.y.M(fVar);
                                    break;
                                case 599:
                                    com.xunmeng.pinduoduo.m2.core.a.a.e(fVar);
                                    break;
                                case 611:
                                    com.xunmeng.pinduoduo.m2.m2function.o.o(fVar, cVar);
                                    break;
                                case 612:
                                    com.xunmeng.pinduoduo.m2.m2function.p.t(fVar, cVar);
                                    break;
                                case 613:
                                    com.xunmeng.pinduoduo.m2.m2function.p.u(fVar);
                                    break;
                                case 614:
                                    com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.M2FunctionManager", "不支持preload op，可使用preloadLDS替换");
                                    b(fVar, i3, cVar);
                                    break;
                                case 615:
                                    com.xunmeng.pinduoduo.m2.m2function.p.y(fVar, cVar);
                                    break;
                                case 616:
                                    com.xunmeng.pinduoduo.m2.m2function.p.z(fVar, cVar);
                                    break;
                                case 617:
                                    com.xunmeng.pinduoduo.m2.m2function.y.p(fVar, cVar);
                                    break;
                                case 618:
                                    com.xunmeng.pinduoduo.m2.m2function.y.r(fVar, cVar);
                                    break;
                                case 619:
                                    com.xunmeng.pinduoduo.m2.m2function.o.p(fVar, cVar);
                                    break;
                                case 628:
                                    com.xunmeng.pinduoduo.m2.core.a.a.f(fVar);
                                    break;
                                case 630:
                                    com.xunmeng.pinduoduo.m2.m2function.p.A(fVar);
                                    break;
                                case 652:
                                    com.xunmeng.pinduoduo.m2.m2function.o.z(fVar, cVar);
                                    break;
                                case 653:
                                    com.xunmeng.pinduoduo.m2.m2function.o.y(fVar, cVar);
                                    break;
                                case 654:
                                    com.xunmeng.pinduoduo.lego.v8.g.u.b(fVar, cVar);
                                    break;
                                case 664:
                                    com.xunmeng.pinduoduo.m2.m2function.z.m(fVar);
                                    break;
                                case 665:
                                    com.xunmeng.pinduoduo.m2.m2function.q.a(fVar, cVar);
                                    break;
                                case 666:
                                    com.xunmeng.pinduoduo.m2.m2function.q.b(fVar, cVar);
                                    break;
                                case 667:
                                    com.xunmeng.pinduoduo.m2.m2function.q.c(fVar, cVar);
                                    break;
                                case 668:
                                    com.xunmeng.pinduoduo.m2.m2function.q.d(fVar, cVar);
                                    break;
                                case 669:
                                    com.xunmeng.pinduoduo.m2.m2function.q.e(fVar, cVar);
                                    break;
                                case 670:
                                    com.xunmeng.pinduoduo.m2.m2function.q.f(fVar, cVar);
                                    break;
                                case 671:
                                    com.xunmeng.pinduoduo.m2.m2function.p.r(fVar);
                                    break;
                                case 672:
                                    com.xunmeng.pinduoduo.m2.m2function.p.s(fVar);
                                    break;
                                case 673:
                                    com.xunmeng.pinduoduo.m2.m2function.p.d(fVar);
                                    break;
                                case 674:
                                    com.xunmeng.pinduoduo.m2.m2function.p.f(fVar);
                                    break;
                                case 675:
                                    com.xunmeng.pinduoduo.m2.m2function.p.c(fVar);
                                    break;
                                case 676:
                                    com.xunmeng.pinduoduo.m2.m2function.p.e(fVar);
                                    break;
                                case 677:
                                    com.xunmeng.pinduoduo.m2.m2function.p.b(fVar);
                                    break;
                                case 678:
                                    com.xunmeng.pinduoduo.m2.m2function.p.g(fVar);
                                    break;
                                case 679:
                                    com.xunmeng.pinduoduo.m2.m2function.p.h(fVar);
                                    break;
                                case 680:
                                    com.xunmeng.pinduoduo.m2.m2function.p.i(fVar, cVar);
                                    break;
                                case 681:
                                    com.xunmeng.pinduoduo.m2.m2function.p.j(fVar, cVar);
                                    break;
                                case 682:
                                    com.xunmeng.pinduoduo.m2.m2function.p.k(fVar, cVar);
                                    break;
                                case 683:
                                    com.xunmeng.pinduoduo.m2.m2function.p.l(fVar, cVar);
                                    break;
                                case 684:
                                    com.xunmeng.pinduoduo.m2.m2function.p.m(fVar, cVar);
                                    break;
                                case 685:
                                    com.xunmeng.pinduoduo.m2.m2function.p.n(fVar);
                                    break;
                                case 686:
                                    com.xunmeng.pinduoduo.m2.m2function.p.o(fVar);
                                    break;
                                case 687:
                                    com.xunmeng.pinduoduo.m2.m2function.p.c(fVar);
                                    break;
                                case 688:
                                    com.xunmeng.pinduoduo.m2.m2function.p.d(fVar);
                                    break;
                                case 689:
                                    com.xunmeng.pinduoduo.m2.m2function.p.p(fVar, cVar);
                                    break;
                                case 690:
                                    com.xunmeng.pinduoduo.m2.m2function.p.q(fVar, cVar);
                                    break;
                                case 691:
                                    com.xunmeng.pinduoduo.m2.m2function.q.g(fVar, cVar);
                                    break;
                                case 692:
                                    com.xunmeng.pinduoduo.m2.m2function.q.h(fVar, cVar);
                                    break;
                                case 693:
                                    com.xunmeng.pinduoduo.m2.m2function.q.i(fVar, cVar);
                                    break;
                                case 694:
                                    com.xunmeng.pinduoduo.m2.m2function.q.j(fVar, cVar);
                                    break;
                                case 695:
                                    com.xunmeng.pinduoduo.m2.m2function.q.k(fVar, cVar);
                                    break;
                                case 696:
                                    com.xunmeng.pinduoduo.m2.m2function.ac.c(fVar, cVar);
                                    break;
                                case 697:
                                    M2DigestFunctions.c(fVar, cVar);
                                    break;
                                case 698:
                                    M2DigestFunctions.d(fVar, cVar);
                                    break;
                                case 699:
                                    M2DigestFunctions.e(fVar, cVar);
                                    break;
                                case 700:
                                    M2DigestFunctions.f(fVar, cVar);
                                    break;
                                case 701:
                                    M2DigestFunctions.g(fVar, cVar);
                                    break;
                                case 702:
                                    M2DigestFunctions.h(fVar, cVar);
                                    break;
                                case 703:
                                    com.xunmeng.pinduoduo.lego.v8.g.c.k(fVar, cVar);
                                    break;
                                case 704:
                                    com.xunmeng.pinduoduo.lego.v8.g.c.m(fVar, cVar);
                                    break;
                                case 705:
                                    com.xunmeng.pinduoduo.lego.v8.view.b.b.f(fVar, cVar);
                                    break;
                                case 706:
                                    com.xunmeng.pinduoduo.lego.v8.g.c.o(fVar, cVar);
                                    break;
                                case 707:
                                    com.xunmeng.pinduoduo.lego.v8.g.c.q(fVar, cVar);
                                    break;
                                case 738:
                                    com.xunmeng.pinduoduo.lego.v8.g.y.b(fVar, cVar);
                                    break;
                                case 739:
                                    com.xunmeng.pinduoduo.lego.v8.g.y.d(fVar, cVar);
                                    break;
                                case 740:
                                    com.xunmeng.pinduoduo.lego.v8.g.y.f(fVar, cVar);
                                    break;
                                case 749:
                                    com.xunmeng.pinduoduo.m2.m2function.o.q(fVar, cVar);
                                    break;
                                case 754:
                                    com.xunmeng.pinduoduo.m2.m2function.o.r(fVar, cVar);
                                    break;
                                case 755:
                                    com.xunmeng.pinduoduo.m2.m2function.g.c(fVar, cVar);
                                    break;
                                case 756:
                                    com.xunmeng.pinduoduo.m2.m2function.p.C(fVar);
                                    break;
                                case 758:
                                    com.xunmeng.pinduoduo.lego.v8.g.c.i(fVar, cVar);
                                    break;
                                case 759:
                                    com.xunmeng.pinduoduo.m2.m2function.o.s(fVar, cVar);
                                    break;
                                case 760:
                                    com.xunmeng.pinduoduo.m2.m2function.o.t(fVar, cVar);
                                    break;
                                case 762:
                                    com.xunmeng.pinduoduo.m2.m2function.y.s(fVar, cVar);
                                    break;
                                case 763:
                                    com.xunmeng.pinduoduo.m2.m2function.t.b(fVar);
                                    break;
                                case 764:
                                    com.xunmeng.pinduoduo.m2.m2function.y.u(fVar, cVar);
                                    break;
                                case 765:
                                    com.xunmeng.pinduoduo.m2.m2function.y.t(fVar, cVar);
                                    break;
                                case 766:
                                    com.xunmeng.pinduoduo.m2.m2function.y.y(fVar, cVar);
                                    break;
                                case 767:
                                    com.xunmeng.pinduoduo.m2.core.a.e.b(fVar);
                                    break;
                                case 768:
                                    com.xunmeng.pinduoduo.m2.core.a.e.e(fVar, cVar);
                                    break;
                                case 769:
                                    com.xunmeng.pinduoduo.m2.m2function.y.z(fVar, cVar);
                                    break;
                                case 770:
                                    com.xunmeng.pinduoduo.m2.core.a.h.y(fVar);
                                    break;
                                case 771:
                                    as.k(fVar);
                                    break;
                                case 866:
                                    com.xunmeng.pinduoduo.m2.m2function.o.E(fVar, cVar);
                                    break;
                                case 867:
                                    com.xunmeng.pinduoduo.m2.m2function.o.G(fVar, cVar);
                                    break;
                                case 868:
                                    com.xunmeng.pinduoduo.m2.m2function.o.H(fVar, cVar);
                                    break;
                                case 869:
                                    com.xunmeng.pinduoduo.m2.m2function.o.I(fVar, cVar);
                                    break;
                                case 870:
                                    com.xunmeng.pinduoduo.m2.m2function.o.J(fVar, cVar);
                                    break;
                                case 871:
                                    com.xunmeng.pinduoduo.m2.m2function.o.K(fVar, cVar);
                                    break;
                                case 872:
                                    com.xunmeng.pinduoduo.m2.m2function.o.L(fVar, cVar);
                                    break;
                                case 873:
                                    com.xunmeng.pinduoduo.m2.m2function.o.M(fVar, cVar);
                                    break;
                                case 874:
                                    com.xunmeng.pinduoduo.m2.m2function.o.N(fVar, cVar);
                                    break;
                                case 875:
                                    com.xunmeng.pinduoduo.m2.core.a.c.a(fVar, cVar);
                                    break;
                                case 876:
                                    com.xunmeng.pinduoduo.m2.m2function.ae.a(fVar);
                                    break;
                                case 877:
                                    com.xunmeng.pinduoduo.m2.m2function.ae.b(fVar);
                                    break;
                                case 879:
                                    com.xunmeng.pinduoduo.m2.m2function.ae.c(fVar);
                                    break;
                                case 881:
                                    com.xunmeng.pinduoduo.m2.m2function.ae.d(fVar);
                                    break;
                                case 883:
                                    com.xunmeng.pinduoduo.m2.m2function.ae.e(fVar);
                                    break;
                                case 884:
                                    com.xunmeng.pinduoduo.m2.m2function.ae.f(fVar);
                                    break;
                                case 885:
                                    com.xunmeng.pinduoduo.m2.m2function.ae.g(fVar);
                                    break;
                                case 886:
                                    com.xunmeng.pinduoduo.m2.m2function.ae.h(fVar);
                                    break;
                                case 887:
                                    com.xunmeng.pinduoduo.m2.m2function.ae.i(fVar);
                                    break;
                                case 888:
                                    com.xunmeng.pinduoduo.m2.m2function.ae.j(fVar);
                                    break;
                                case 889:
                                    com.xunmeng.pinduoduo.m2.m2function.ae.k(fVar);
                                    break;
                                case 890:
                                    com.xunmeng.pinduoduo.m2.m2function.ae.l(fVar);
                                    break;
                                case 891:
                                    com.xunmeng.pinduoduo.m2.m2function.ae.m(fVar);
                                    break;
                                case 892:
                                    com.xunmeng.pinduoduo.m2.m2function.ae.n(fVar);
                                    break;
                                case 893:
                                    com.xunmeng.pinduoduo.m2.m2function.ae.o(fVar);
                                    break;
                                case 894:
                                    com.xunmeng.pinduoduo.m2.m2function.ae.p(fVar);
                                    break;
                                case 896:
                                    com.xunmeng.pinduoduo.m2.m2function.ae.q(fVar);
                                    break;
                                case 897:
                                    com.xunmeng.pinduoduo.m2.m2function.ae.r(fVar);
                                    break;
                                case 898:
                                    com.xunmeng.pinduoduo.m2.m2function.ae.s(fVar);
                                    break;
                                case 899:
                                    com.xunmeng.pinduoduo.m2.m2function.ae.t(fVar);
                                    break;
                                case 900:
                                    com.xunmeng.pinduoduo.m2.m2function.ae.u(fVar);
                                    break;
                                case 901:
                                    com.xunmeng.pinduoduo.m2.m2function.ae.v(fVar);
                                    break;
                                case 902:
                                    com.xunmeng.pinduoduo.m2.m2function.ae.w(fVar);
                                    break;
                                case 903:
                                    com.xunmeng.pinduoduo.m2.m2function.ae.x(fVar);
                                    break;
                                case 904:
                                    com.xunmeng.pinduoduo.m2.m2function.ae.y(fVar);
                                    break;
                                case 905:
                                    com.xunmeng.pinduoduo.m2.m2function.ae.z(fVar);
                                    break;
                                case 907:
                                    com.xunmeng.pinduoduo.m2.core.a.d.m(fVar);
                                    break;
                                case 908:
                                    com.xunmeng.pinduoduo.m2.core.a.d.n(fVar);
                                    break;
                                case 909:
                                    com.xunmeng.pinduoduo.m2.m2function.o.x(fVar, cVar);
                                    break;
                                case 910:
                                    com.xunmeng.pinduoduo.m2.core.a.h.x(fVar);
                                    break;
                                case 911:
                                    com.xunmeng.pinduoduo.m2.m2function.ah.a(fVar);
                                    break;
                                case 912:
                                    com.xunmeng.pinduoduo.m2.m2function.ah.b(fVar);
                                    break;
                                case 913:
                                    com.xunmeng.pinduoduo.m2.core.a.k.k(fVar);
                                    break;
                                case 914:
                                    com.xunmeng.pinduoduo.m2.core.a.k.l(fVar);
                                    break;
                                case 929:
                                    as.j(fVar);
                                    break;
                                case 930:
                                    h(fVar.i.t(), fVar);
                                    break;
                                case 931:
                                    M2Error.b(fVar, cVar);
                                    break;
                                case 932:
                                    h(fVar.i.u(), fVar);
                                    break;
                                case 933:
                                    h(fVar.i.v()[4], fVar);
                                    break;
                                case 934:
                                    M2Error.c(fVar, 4, cVar);
                                    break;
                                case 935:
                                    h(fVar.i.w()[4], fVar);
                                    break;
                                case 936:
                                    h(fVar.i.v()[1], fVar);
                                    break;
                                case 937:
                                    M2Error.c(fVar, 1, cVar);
                                    break;
                                case 938:
                                    h(fVar.i.w()[1], fVar);
                                    break;
                                case 939:
                                    h(fVar.i.v()[0], fVar);
                                    break;
                                case 940:
                                    M2Error.c(fVar, 0, cVar);
                                    break;
                                case 941:
                                    h(fVar.i.w()[0], fVar);
                                    break;
                                case 942:
                                    h(fVar.i.v()[2], fVar);
                                    break;
                                case 943:
                                    M2Error.c(fVar, 2, cVar);
                                    break;
                                case 944:
                                    h(fVar.i.w()[2], fVar);
                                    break;
                                case 945:
                                    h(fVar.i.v()[3], fVar);
                                    break;
                                case 946:
                                    M2Error.c(fVar, 3, cVar);
                                    break;
                                case 947:
                                    h(fVar.i.w()[3], fVar);
                                    break;
                                case 948:
                                    h(fVar.i.v()[5], fVar);
                                    break;
                                case 949:
                                    M2Error.c(fVar, 5, cVar);
                                    break;
                                case 950:
                                    h(fVar.i.w()[5], fVar);
                                    break;
                                case 951:
                                    com.xunmeng.pinduoduo.m2.m2function.f.g(fVar, cVar);
                                    break;
                                case 952:
                                    com.xunmeng.pinduoduo.m2.m2function.f.h(fVar, cVar);
                                    break;
                                case 953:
                                    com.xunmeng.pinduoduo.m2.m2function.s.e(fVar, cVar);
                                    break;
                                case 954:
                                    com.xunmeng.pinduoduo.m2.m2function.q.l(fVar, cVar);
                                    break;
                                case 955:
                                    com.xunmeng.pinduoduo.m2.m2function.s.f(fVar, cVar);
                                    break;
                                case 956:
                                    com.xunmeng.pinduoduo.m2.m2function.y.A(fVar, cVar);
                                    break;
                                case 957:
                                    com.xunmeng.pinduoduo.m2.m2function.y.B(fVar, cVar);
                                    break;
                                case 959:
                                    com.xunmeng.pinduoduo.m2.m2function.z.h(fVar, cVar);
                                    break;
                                case 960:
                                    com.xunmeng.pinduoduo.m2.m2function.d.a(fVar, cVar);
                                    break;
                                case 961:
                                    com.xunmeng.pinduoduo.m2.m2function.d.b(fVar, cVar);
                                    break;
                                case 962:
                                    com.xunmeng.pinduoduo.m2.m2function.d.c(fVar, cVar);
                                    break;
                                case 963:
                                    com.xunmeng.pinduoduo.m2.m2function.d.d(fVar, cVar);
                                    break;
                                case 964:
                                    com.xunmeng.pinduoduo.m2.m2function.d.e(fVar, cVar);
                                    break;
                                case 965:
                                    com.xunmeng.pinduoduo.m2.m2function.z.i(fVar, cVar);
                                    break;
                                case 966:
                                    com.xunmeng.pinduoduo.m2.m2function.z.j(fVar, cVar);
                                    break;
                                case 967:
                                    com.xunmeng.pinduoduo.lego.v8.g.w.k(fVar, cVar);
                                    break;
                                case 968:
                                    com.xunmeng.pinduoduo.m2.m2function.x.a(fVar, cVar);
                                    break;
                                case 969:
                                    com.xunmeng.pinduoduo.m2.m2function.x.c(fVar, cVar);
                                    break;
                                case 970:
                                    com.xunmeng.pinduoduo.m2.m2function.x.b(fVar, cVar);
                                    break;
                                case 971:
                                    com.xunmeng.pinduoduo.m2.m2function.x.d(fVar, cVar);
                                    break;
                                case 975:
                                    com.xunmeng.pinduoduo.m2.m2function.h.a(fVar, cVar);
                                    break;
                                case 976:
                                    com.xunmeng.pinduoduo.m2.m2function.h.b(fVar, cVar);
                                    break;
                                case 977:
                                    com.xunmeng.pinduoduo.m2.m2function.y.C(fVar, cVar);
                                    break;
                                case 978:
                                    com.xunmeng.pinduoduo.m2.m2function.z.f(fVar, cVar);
                                    break;
                                case 979:
                                    com.xunmeng.pinduoduo.m2.m2function.af.b(fVar);
                                    break;
                                case 980:
                                    com.xunmeng.pinduoduo.m2.m2function.af.a(fVar);
                                    break;
                                case 981:
                                    com.xunmeng.pinduoduo.m2.m2function.af.c(fVar);
                                    break;
                                case 982:
                                    com.xunmeng.pinduoduo.m2.m2function.af.d(fVar);
                                    break;
                                case 983:
                                    com.xunmeng.pinduoduo.m2.m2function.af.e(fVar);
                                    break;
                                case 984:
                                    com.xunmeng.pinduoduo.m2.m2function.af.f(fVar);
                                    break;
                                case 985:
                                    com.xunmeng.pinduoduo.m2.m2function.af.g(fVar);
                                    break;
                                case 986:
                                    com.xunmeng.pinduoduo.m2.m2function.af.h(fVar);
                                    break;
                                case 987:
                                    com.xunmeng.pinduoduo.m2.m2function.af.i(fVar);
                                    break;
                                case 988:
                                    com.xunmeng.pinduoduo.m2.m2function.af.j(fVar);
                                    break;
                                case 989:
                                    com.xunmeng.pinduoduo.lego.v8.g.w.d(fVar, cVar);
                                    break;
                                case 990:
                                    com.xunmeng.pinduoduo.m2.m2function.o.D(fVar, cVar);
                                    break;
                                case 991:
                                    com.xunmeng.pinduoduo.m2.m2function.ai.f(fVar, cVar);
                                    break;
                                case 992:
                                    com.xunmeng.pinduoduo.m2.m2function.o.O(fVar, cVar);
                                    break;
                                case 993:
                                    com.xunmeng.pinduoduo.lego.v8.g.w.q(fVar, cVar);
                                    break;
                                case 994:
                                    com.xunmeng.pinduoduo.m2.m2function.y.E(fVar, cVar);
                                    break;
                                case 995:
                                    com.xunmeng.pinduoduo.m2.m2function.y.F(fVar, cVar);
                                    break;
                                case 996:
                                    com.xunmeng.pinduoduo.m2.m2function.o.P(fVar, cVar);
                                    break;
                                case 997:
                                    com.xunmeng.pinduoduo.m2.m2function.y.I(fVar, cVar);
                                    break;
                                case 998:
                                    com.xunmeng.pinduoduo.m2.m2function.y.J(fVar, cVar);
                                    break;
                                case 999:
                                    com.xunmeng.pinduoduo.m2.m2function.z.l(fVar, cVar);
                                    break;
                                case 1000:
                                    com.xunmeng.pinduoduo.m2.m2function.y.G(fVar, cVar);
                                    break;
                                case 1001:
                                    com.xunmeng.pinduoduo.m2.m2function.y.H(fVar, cVar);
                                    break;
                                case 1002:
                                    bg.a(fVar, cVar);
                                    break;
                                case 1003:
                                    bg.b(fVar, cVar);
                                    break;
                                case 1004:
                                    bg.e(fVar, cVar);
                                    break;
                                case 1005:
                                    bg.f(fVar, cVar);
                                    break;
                                case 1006:
                                    M2Error.h(fVar);
                                    break;
                                case 1007:
                                    com.xunmeng.pinduoduo.m2.m2function.c.g(fVar, cVar);
                                    break;
                                case 1008:
                                    com.xunmeng.pinduoduo.m2.m2function.z.o(fVar, cVar);
                                    break;
                                case 1009:
                                    com.xunmeng.pinduoduo.m2.m2function.t.a(fVar);
                                    break;
                                case 1010:
                                    com.xunmeng.pinduoduo.m2.m2function.y.K(fVar);
                                    break;
                                case BotMessageConstants.LOGIN_CODE_COUPON /* 1011 */:
                                    com.xunmeng.pinduoduo.m2.core.a.k.o(fVar, cVar);
                                    break;
                                case BotMessageConstants.LOGIN_CODE_GOODS_CODE /* 1013 */:
                                    com.xunmeng.pinduoduo.m2.m2function.y.L(fVar, cVar);
                                    break;
                                case 1014:
                                    bh.a(fVar, cVar);
                                    break;
                                case 1015:
                                    com.xunmeng.pinduoduo.m2.m2function.y.f();
                                    break;
                                case 1016:
                                    com.xunmeng.pinduoduo.m2.m2function.v.c(fVar, cVar);
                                    break;
                                case 1017:
                                    com.xunmeng.pinduoduo.m2.m2function.v.d(fVar, cVar);
                                    break;
                                case 1018:
                                    com.xunmeng.pinduoduo.m2.m2function.v.f(fVar, cVar);
                                    break;
                                case 1019:
                                    com.xunmeng.pinduoduo.m2.m2function.v.g(fVar, cVar);
                                    break;
                                case 1020:
                                    com.xunmeng.pinduoduo.m2.m2function.v.h(fVar, cVar);
                                    break;
                                case 1021:
                                    com.xunmeng.pinduoduo.m2.m2function.v.i(fVar, cVar);
                                    break;
                                case 1022:
                                    com.xunmeng.pinduoduo.m2.m2function.v.j(fVar, cVar);
                                    break;
                                case 1023:
                                    com.xunmeng.pinduoduo.m2.m2function.v.k(fVar, cVar);
                                    break;
                                case 1024:
                                    com.xunmeng.pinduoduo.m2.m2function.v.l(fVar, cVar);
                                    break;
                                case 1025:
                                    com.xunmeng.pinduoduo.m2.core.a.d.o(fVar);
                                    break;
                                case 1026:
                                    com.xunmeng.pinduoduo.m2.core.a.d.p(fVar);
                                    break;
                                case 1027:
                                    com.xunmeng.pinduoduo.m2.core.a.d.q(fVar);
                                    break;
                                case 1028:
                                    com.xunmeng.pinduoduo.m2.core.a.d.r(fVar);
                                    break;
                                case 1029:
                                    com.xunmeng.pinduoduo.m2.core.a.d.s(fVar);
                                    break;
                                case 1030:
                                    com.xunmeng.pinduoduo.m2.core.a.d.t(fVar);
                                    break;
                                case 1034:
                                    com.xunmeng.pinduoduo.m2.core.a.h.z(fVar);
                                    break;
                                case 1035:
                                    com.xunmeng.pinduoduo.m2.core.a.h.A(fVar);
                                    break;
                                case 1036:
                                    com.xunmeng.pinduoduo.m2.core.a.h.B(fVar);
                                    break;
                                case 1037:
                                    com.xunmeng.pinduoduo.m2.core.a.h.C(fVar);
                                    break;
                                case 1038:
                                    com.xunmeng.pinduoduo.m2.core.a.h.d(fVar);
                                    break;
                                case 1039:
                                    com.xunmeng.pinduoduo.m2.core.a.h.b(fVar);
                                    break;
                                case 1040:
                                    com.xunmeng.pinduoduo.m2.core.a.h.f(fVar);
                                    break;
                                case 1043:
                                    com.xunmeng.pinduoduo.m2.m2function.ah.c(fVar);
                                    break;
                                case 1044:
                                    com.xunmeng.pinduoduo.m2.m2function.ah.f(fVar);
                                    break;
                                case 1045:
                                case 1046:
                                case 1047:
                                case 1048:
                                case 1049:
                                case 1050:
                                case 1066:
                                    break;
                                case 1051:
                                    com.xunmeng.pinduoduo.m2.core.a.h.n(fVar);
                                    break;
                                case 1052:
                                    com.xunmeng.pinduoduo.m2.core.a.h.o(fVar);
                                    break;
                                case 1053:
                                    com.xunmeng.pinduoduo.m2.m2function.ah.g(fVar);
                                    break;
                                case 1054:
                                    com.xunmeng.pinduoduo.m2.m2function.g.d(fVar, cVar);
                                    break;
                                case 1056:
                                    com.xunmeng.pinduoduo.m2.m2function.c.c(fVar, cVar);
                                    break;
                                case 1057:
                                    com.xunmeng.pinduoduo.m2.m2function.c.d(fVar, cVar);
                                    break;
                                case 1058:
                                    b(fVar, i3, cVar);
                                    break;
                                case 1059:
                                    b(fVar, i3, cVar);
                                    break;
                                case 1060:
                                    fVar.j.b(fVar);
                                    break;
                                case 1061:
                                    fVar.j.c(fVar);
                                    break;
                                case 1064:
                                    com.xunmeng.pinduoduo.m2.m2function.z.k(fVar, cVar);
                                    break;
                                case 1065:
                                    com.xunmeng.pinduoduo.lego.v8.g.w.i(fVar, cVar);
                                    break;
                                case 1067:
                                    com.xunmeng.pinduoduo.m2.m2function.h.c(fVar, cVar);
                                    break;
                                case 1068:
                                    com.xunmeng.pinduoduo.m2.m2function.h.d(fVar, cVar);
                                    break;
                                case 1069:
                                    com.xunmeng.pinduoduo.m2.m2function.h.e(fVar, cVar);
                                    break;
                                case 1070:
                                    com.xunmeng.pinduoduo.m2.m2function.g.e(fVar, cVar);
                                    break;
                                case 1071:
                                    com.xunmeng.pinduoduo.lego.v8.g.w.j(fVar, cVar);
                                    break;
                                case 1076:
                                    com.xunmeng.pinduoduo.m2.m2function.o.i(fVar, cVar);
                                    break;
                                case 1077:
                                    com.xunmeng.pinduoduo.m2.m2function.y.N(fVar, cVar);
                                    break;
                                case 1078:
                                    com.xunmeng.pinduoduo.m2.m2function.y.O(fVar, cVar);
                                    break;
                                case 1079:
                                    com.xunmeng.pinduoduo.m2.m2function.w.w(fVar);
                                    break;
                                case 1080:
                                    b(fVar, i3, cVar);
                                    break;
                                case 1081:
                                    com.xunmeng.pinduoduo.m2.m2function.w.v(fVar, cVar);
                                    break;
                                case 1082:
                                    com.xunmeng.pinduoduo.m2.m2function.y.P(fVar);
                                    break;
                                case 1083:
                                    com.xunmeng.pinduoduo.m2.m2function.y.R(fVar);
                                    break;
                                case 1084:
                                    b(fVar, i3, cVar);
                                    break;
                                case 1085:
                                    b(fVar, i3, cVar);
                                    break;
                                case 1086:
                                    b(fVar, i3, cVar);
                                    break;
                                case 1087:
                                    b(fVar, i3, cVar);
                                    break;
                                case 1088:
                                    com.xunmeng.pinduoduo.m2.m2function.y.q(fVar, cVar);
                                    break;
                                case 1089:
                                    com.xunmeng.pinduoduo.m2.m2function.y.T(fVar, cVar);
                                    break;
                                case 1090:
                                    com.xunmeng.pinduoduo.m2.m2function.y.U(fVar, cVar);
                                    break;
                                case 1091:
                                    com.xunmeng.pinduoduo.m2.m2function.y.V(fVar, cVar);
                                    break;
                                case 1092:
                                    com.xunmeng.pinduoduo.m2.m2function.y.W(fVar, cVar);
                                    break;
                                case 1093:
                                    b(fVar, i3, cVar);
                                    break;
                                case 1094:
                                    com.xunmeng.pinduoduo.m2.m2function.w.e(fVar);
                                    break;
                                case 1095:
                                    b(fVar, i3, cVar);
                                    break;
                                case 1096:
                                    com.xunmeng.pinduoduo.m2.m2function.w.r(fVar, cVar);
                                    break;
                                case 1097:
                                    com.xunmeng.pinduoduo.m2.m2function.w.u(fVar, cVar);
                                    break;
                                case 1098:
                                    com.xunmeng.pinduoduo.m2.m2function.w.m(fVar, cVar);
                                    break;
                                case 1099:
                                    b(fVar, i3, cVar);
                                    break;
                                case 1100:
                                    b(fVar, i3, cVar);
                                    break;
                                case 1101:
                                    b(fVar, i3, cVar);
                                    break;
                                case 1102:
                                    com.xunmeng.pinduoduo.lego.v8.g.u.c(fVar, cVar);
                                    break;
                                case 1105:
                                    com.xunmeng.pinduoduo.m2.m2function.p.x(fVar, cVar);
                                    break;
                                case 1106:
                                    com.xunmeng.pinduoduo.m2.m2function.o.u(fVar, cVar);
                                    break;
                                case 1107:
                                    com.xunmeng.pinduoduo.m2.m2function.o.F(fVar, cVar);
                                    break;
                                case 1112:
                                    com.xunmeng.pinduoduo.m2.m2function.y.v(fVar, cVar);
                                    break;
                                case 1113:
                                    com.xunmeng.pinduoduo.m2.m2function.y.w(fVar, cVar);
                                    break;
                                case 1114:
                                    com.xunmeng.pinduoduo.m2.m2function.y.x(fVar, cVar);
                                    break;
                                default:
                                    switch (i3) {
                                        case 35:
                                            com.xunmeng.pinduoduo.m2.m2function.u.w(fVar, cVar);
                                            break;
                                        case Coupon.MALL_LIKE_COUPON /* 36 */:
                                            com.xunmeng.pinduoduo.m2.m2function.y.D(fVar);
                                            break;
                                        case LangUtils.HASH_OFFSET /* 37 */:
                                            com.xunmeng.pinduoduo.m2.m2function.j.a(fVar);
                                            break;
                                        case 38:
                                            com.xunmeng.pinduoduo.m2.m2function.j.b(fVar);
                                            break;
                                        case 39:
                                            com.xunmeng.pinduoduo.m2.m2function.j.c(fVar);
                                            break;
                                        case 40:
                                            com.xunmeng.pinduoduo.m2.m2function.j.d(fVar);
                                            break;
                                        default:
                                            switch (i3) {
                                                case 95:
                                                    com.xunmeng.pinduoduo.m2.core.a.i.y(fVar);
                                                    break;
                                                case 96:
                                                    as.i(fVar);
                                                    break;
                                                case 97:
                                                    com.xunmeng.pinduoduo.m2.core.a.a.h(fVar);
                                                    break;
                                                case 98:
                                                    com.xunmeng.pinduoduo.m2.core.a.i.m(fVar);
                                                    break;
                                                case CompleteModel.TYPE_BUSINESS_DISMISS_MAX /* 99 */:
                                                    as.h(fVar);
                                                    break;
                                                case 100:
                                                    com.xunmeng.pinduoduo.m2.core.a.a.g(fVar);
                                                    break;
                                                case 101:
                                                    com.xunmeng.pinduoduo.m2.core.a.i.x(fVar);
                                                    break;
                                                case 102:
                                                    com.xunmeng.pinduoduo.m2.core.a.i.w(fVar);
                                                    break;
                                                default:
                                                    switch (i3) {
                                                        case ConversationInfo.CONVERSATION_SUB_TYPE_BRAND /* 106 */:
                                                            com.xunmeng.pinduoduo.m2.core.a.i.q(fVar);
                                                            break;
                                                        case 107:
                                                            com.xunmeng.pinduoduo.m2.core.a.i.r(fVar);
                                                            break;
                                                        case 108:
                                                            com.xunmeng.pinduoduo.m2.core.a.i.H(fVar);
                                                            break;
                                                        case 109:
                                                            com.xunmeng.pinduoduo.m2.core.a.i.s(fVar);
                                                            break;
                                                        case 110:
                                                            com.xunmeng.pinduoduo.m2.core.a.i.j(fVar);
                                                            break;
                                                        case 111:
                                                            com.xunmeng.pinduoduo.m2.core.a.i.n(fVar);
                                                            break;
                                                        default:
                                                            switch (i3) {
                                                                case 113:
                                                                    com.xunmeng.pinduoduo.m2.core.a.i.B(fVar);
                                                                    break;
                                                                case Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS /* 114 */:
                                                                    com.xunmeng.pinduoduo.m2.core.a.i.F(fVar);
                                                                    break;
                                                                case 115:
                                                                    com.xunmeng.pinduoduo.m2.core.a.i.l(fVar);
                                                                    break;
                                                                default:
                                                                    switch (i3) {
                                                                        case ActivityBannerInfo.CHANNEL_DOUBLE_FLIP /* 121 */:
                                                                            com.xunmeng.pinduoduo.m2.core.a.i.K(fVar);
                                                                            break;
                                                                        case 122:
                                                                            com.xunmeng.pinduoduo.m2.core.a.i.t(fVar);
                                                                            break;
                                                                        case 123:
                                                                            com.xunmeng.pinduoduo.m2.core.a.i.z(fVar);
                                                                            break;
                                                                        case 124:
                                                                            com.xunmeng.pinduoduo.m2.m2function.j.v(fVar);
                                                                            break;
                                                                        default:
                                                                            switch (i3) {
                                                                                case 141:
                                                                                    com.xunmeng.pinduoduo.m2.m2function.y.c(fVar, cVar);
                                                                                    break;
                                                                                case 142:
                                                                                    com.xunmeng.pinduoduo.m2.m2function.y.d(fVar, cVar);
                                                                                    break;
                                                                                case 143:
                                                                                    com.xunmeng.pinduoduo.m2.m2function.z.b(fVar, cVar);
                                                                                    break;
                                                                                case 144:
                                                                                    com.xunmeng.pinduoduo.m2.m2function.z.c(fVar, cVar);
                                                                                    break;
                                                                                case 145:
                                                                                    com.xunmeng.pinduoduo.m2.m2function.z.d(fVar, cVar);
                                                                                    break;
                                                                                case 146:
                                                                                    com.xunmeng.pinduoduo.m2.m2function.z.e(fVar, cVar);
                                                                                    break;
                                                                                default:
                                                                                    switch (i3) {
                                                                                        case 161:
                                                                                            com.xunmeng.pinduoduo.m2.core.a.j.a(fVar);
                                                                                            break;
                                                                                        case 162:
                                                                                            com.xunmeng.pinduoduo.m2.core.a.j.b(fVar);
                                                                                            break;
                                                                                        case 163:
                                                                                            com.xunmeng.pinduoduo.m2.core.a.j.c(fVar);
                                                                                            break;
                                                                                        default:
                                                                                            if (i3 >= 2048) {
                                                                                                if (fVar.n != null) {
                                                                                                    kVar = fVar.n.get(Integer.valueOf(i3));
                                                                                                } else {
                                                                                                    kVar = null;
                                                                                                }
                                                                                                if (kVar == null) {
                                                                                                    M2Error.f(fVar, 4, com.pushsdk.a.d + i3 + " is not a function");
                                                                                                    break;
                                                                                                } else {
                                                                                                    kVar.c(fVar, cVar);
                                                                                                    break;
                                                                                                }
                                                                                            } else {
                                                                                                b(fVar, i3, cVar);
                                                                                                break;
                                                                                            }
                                                                                    }
                                                                            }
                                                                    }
                                                            }
                                                    }
                                            }
                                    }
                            }
                        } else {
                            ah ahVar = fVar.d.f;
                            fVar.d.f = ah.bl();
                            h(ahVar, fVar);
                        }
                    } else {
                        com.xunmeng.pinduoduo.lego.v8.g.u.a(fVar, cVar);
                    }
                } else {
                    com.xunmeng.pinduoduo.m2.core.a.k.q(fVar);
                }
            } else {
                com.xunmeng.pinduoduo.m2.m2function.j.s(i3, fVar, cVar);
            }
            if (fVar.r.c) {
                switch (i3) {
                    case 1002:
                    case 1003:
                    case 1004:
                    case 1005:
                        return;
                    default:
                        bg.g("0", i3, 3, fVar.r);
                        return;
                }
            }
        } catch (Throwable th) {
            if (fVar.r.c) {
                switch (i3) {
                    case 1002:
                    case 1003:
                    case 1004:
                    case 1005:
                        break;
                    default:
                        bg.g("0", i3, 3, fVar.r);
                        break;
                }
            }
            throw th;
        }
    }

    public static void b(com.xunmeng.el.v8.core.f fVar, int i, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
        ao aoVar = q;
        if (aoVar == null || !aoVar.b(fVar, i, cVar)) {
            String str = "no match case found for op " + i;
            cVar.bw().e("LegoV8.M2FunctionManager", str);
            fVar.R(str, new RuntimeException(str));
        }
    }

    public static void c(long j, com.xunmeng.el.v8.core.f fVar) {
        boolean z;
        ah ahVar = fVar.d.c[fVar.d.f17259a.n + fVar.d.f17259a.f];
        if (ahVar.aG) {
            ah ahVar2 = new ah(j);
            if (ahVar == ah.at) {
                z = true;
            } else {
                z = false;
            }
            ahVar2.aG = z;
            fVar.d.c[fVar.d.f17259a.n + fVar.d.f17259a.f] = ahVar2;
            return;
        }
        ahVar.aC = j;
        ahVar.aF = 4;
    }

    public static void d(double d, com.xunmeng.el.v8.core.f fVar) {
        boolean z;
        ah ahVar = fVar.d.c[fVar.d.f17259a.n + fVar.d.f17259a.f];
        if (ahVar.aG) {
            ah ahVar2 = new ah(d);
            if (ahVar == ah.at) {
                z = true;
            } else {
                z = false;
            }
            ahVar2.aG = z;
            fVar.d.c[fVar.d.f17259a.n + fVar.d.f17259a.f] = ahVar2;
            return;
        }
        ahVar.aB = d;
        ahVar.aF = 3;
    }

    public static void e(String str, com.xunmeng.el.v8.core.f fVar) {
        if (str == null) {
            k(fVar);
            return;
        }
        ah ahVar = new ah(str);
        ahVar.f17245a = fVar.af().l(fVar);
        fVar.d.c[fVar.d.f17259a.n + fVar.d.f17259a.f] = ahVar;
    }

    public static void f(boolean z, com.xunmeng.el.v8.core.f fVar) {
        ah ahVar;
        ah[] ahVarArr = fVar.d.c;
        int i = fVar.d.f17259a.n + fVar.d.f17259a.f;
        if (z) {
            ahVar = ah.au;
        } else {
            ahVar = ah.av;
        }
        ahVarArr[i] = ahVar;
    }

    public static void g(Map<Object, ah> map, com.xunmeng.el.v8.core.f fVar) {
        if (map == null) {
            k(fVar);
            return;
        }
        ah[] ahVarArr = fVar.d.c;
        int i = fVar.d.f17259a.n + fVar.d.f17259a.f;
        ah ahVar = new ah();
        ahVarArr[i] = ahVar;
        ahVar.b = new BaseTValue.a();
        ahVar.f().l(map);
        ahVar.aF = 6;
        ahVar.f17245a = fVar.i.r();
    }

    public static void h(ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        if (ahVar == null) {
            k(fVar);
            return;
        }
        ahVar.aG = true;
        fVar.d.c[fVar.d.f17259a.n + fVar.d.f17259a.f] = ahVar;
    }

    public static void i(com.xunmeng.pinduoduo.m2.m2function.i iVar, com.xunmeng.el.v8.core.f fVar) {
        if (iVar == null) {
            k(fVar);
            return;
        }
        ah[] ahVarArr = fVar.d.c;
        int i = fVar.d.f17259a.n + fVar.d.f17259a.f;
        ah ahVar = new ah();
        ahVarArr[i] = ahVar;
        ahVar.az = iVar;
        ahVar.f17245a = fVar.i.y();
        ahVar.aF = 11;
    }

    public static void j(Object obj, com.xunmeng.el.v8.core.f fVar) {
        if (obj == null) {
            k(fVar);
            return;
        }
        ah[] ahVarArr = fVar.d.c;
        int i = fVar.d.f17259a.n + fVar.d.f17259a.f;
        ah ahVar = new ah();
        ahVarArr[i] = ahVar;
        ahVar.az = obj;
        ahVar.aF = 9;
    }

    public static void k(com.xunmeng.el.v8.core.f fVar) {
        fVar.d.c[fVar.d.f17259a.n + fVar.d.f17259a.f] = ah.at;
    }

    public static void l(com.xunmeng.el.v8.core.f fVar) {
        fVar.d.c[fVar.d.f17259a.n + fVar.d.f17259a.f] = ah.as;
    }

    public static int m(com.xunmeng.el.v8.core.f fVar) {
        if (fVar.d.f17259a.l) {
            return fVar.d.f17259a.o;
        }
        return fVar.m[fVar.d.f17259a.m - 2];
    }

    public static ah n(int i, com.xunmeng.el.v8.core.f fVar) {
        if (fVar.d.f17259a.l) {
            return fVar.d.c[fVar.d.f17259a.n + fVar.d.f17259a.f + 1 + i];
        }
        return fVar.d.c[fVar.d.f17259a.f + fVar.m[fVar.d.f17259a.m + i]];
    }

    public static void o(int i, int i2, boolean z, String str, int i3, int i4, com.xunmeng.el.v8.core.f fVar, int i5, Object obj, ah ahVar, boolean z2) throws Exception {
        ak akVar = fVar.d.f17259a;
        akVar.l = z;
        akVar.m = i4;
        akVar.n = i5;
        akVar.o = i3;
        akVar.p = z2;
        switch (i) {
            case 0:
                ba.a(i2, str, fVar);
                return;
            case 1:
                au.a(i2, str, fVar);
                return;
            case 2:
                ax.a(i2, str, fVar);
                return;
            case 3:
                bd.a(i2, str, fVar);
                return;
            case 4:
                az.a(i2, str, fVar);
                return;
            case 5:
                av.a(i2, str, fVar);
                return;
            case 6:
                com.xunmeng.pinduoduo.lego.log.d.b("lego", "nativeScope :" + i + " not do:" + str);
                return;
            case 7:
                aw.a(i2, str, fVar);
                return;
            case 8:
                be.a(i2, str, fVar);
                return;
            case 9:
                return;
            case 10:
                bc.o(i2, str, fVar);
                return;
            case 11:
                bb.l(ahVar, fVar, i2, obj);
                return;
            default:
                com.xunmeng.pinduoduo.lego.log.d.b("lego", "nativeScope :" + i + " not do:" + str);
                return;
        }
    }

    public static void p(ao aoVar) {
        q = aoVar;
    }
}
