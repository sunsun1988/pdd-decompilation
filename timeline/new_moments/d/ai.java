package com.xunmeng.pinduoduo.timeline.new_moments.d;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.commonutil.VersionUtils;
import com.xunmeng.pinduoduo.social.common.entity.AddRecUserFriends;
import com.xunmeng.pinduoduo.social.common.entity.AdsConfig;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.entity.MallUpdateInfo;
import com.xunmeng.pinduoduo.social.common.entity.MediaBrief;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.Review;
import com.xunmeng.pinduoduo.social.common.entity.ReviewPicInfo;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.timeline.extension.cmt.ReportGroupInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ai extends b {
    private static final boolean B = com.xunmeng.pinduoduo.timeline.b.ap.aA();
    public static com.android.efix.a q;

    private List<com.xunmeng.pinduoduo.social.new_moments.a.ab> C() {
        boolean z = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, q, false, 23905);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList(0);
        arrayList.addAll(D());
        String str = (String) a.C0881a.a(this.u).g(ak.f24251a).b();
        if (!TextUtils.isEmpty(str) && -1 == com.xunmeng.pinduoduo.social.common.util.aq.a(VersionUtils.getVersionName(), str)) {
            z = true;
        }
        if (z) {
            com.xunmeng.pinduoduo.social.new_moments.a.am amVar = new com.xunmeng.pinduoduo.social.new_moments.a.am();
            amVar.c(this.u);
            arrayList.add(amVar);
        } else {
            arrayList.addAll(v());
            arrayList.addAll(w());
        }
        arrayList.addAll(p());
        return arrayList;
    }

    private List<com.xunmeng.pinduoduo.social.new_moments.a.ab> D() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, q, false, 23912);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList(0);
        if (B && this.u != null) {
            int recHistoryType = this.u.getRecHistoryType();
            if (recHistoryType == 1) {
                com.xunmeng.pinduoduo.social.new_moments.a.au auVar = new com.xunmeng.pinduoduo.social.new_moments.a.au(true);
                auVar.c(this.u);
                arrayList.add(auVar);
                arrayList.add(new com.xunmeng.pinduoduo.social.new_moments.a.ap());
            } else if (recHistoryType == 2) {
                com.xunmeng.pinduoduo.social.new_moments.a.ax axVar = new com.xunmeng.pinduoduo.social.new_moments.a.ax();
                axVar.c(this.u);
                arrayList.add(axVar);
                com.xunmeng.pinduoduo.social.new_moments.a.au auVar2 = new com.xunmeng.pinduoduo.social.new_moments.a.au(true);
                auVar2.c(this.u);
                arrayList.add(auVar2);
                arrayList.add(new com.xunmeng.pinduoduo.social.new_moments.a.ap());
            } else if (recHistoryType == 3) {
                com.xunmeng.pinduoduo.social.new_moments.a.ax axVar2 = new com.xunmeng.pinduoduo.social.new_moments.a.ax();
                axVar2.c(this.u);
                arrayList.add(axVar2);
            } else if (recHistoryType == 4) {
                com.xunmeng.pinduoduo.social.new_moments.a.aw awVar = new com.xunmeng.pinduoduo.social.new_moments.a.aw();
                awVar.c(this.u);
                arrayList.add(awVar);
            }
            if (this.u.isShowHotTitle()) {
                arrayList.add(new com.xunmeng.pinduoduo.social.new_moments.a.av());
            }
        }
        com.xunmeng.pinduoduo.social.new_moments.a.h hVar = new com.xunmeng.pinduoduo.social.new_moments.a.h();
        hVar.c(this.u);
        arrayList.add(hVar);
        return arrayList;
    }

    private List<com.xunmeng.pinduoduo.social.new_moments.a.ab> E() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, q, false, 23913);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList(0);
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) a.C0881a.a(this.u).g(bg.f24272a).c(0));
        if (!com.xunmeng.pinduoduo.timeline.d.a.a(b)) {
            com.xunmeng.pinduoduo.social.new_moments.a.am amVar = new com.xunmeng.pinduoduo.social.new_moments.a.am();
            amVar.c(this.u);
            arrayList.add(amVar);
            return arrayList;
        }
        if (b != 101 && b != 102) {
            if (b != 107) {
                if (b != 108) {
                    if (b != 111) {
                        if (b != 129) {
                            if (b != 201) {
                                if (b != 301 && b != 305) {
                                    if (b != 401) {
                                        if (b != 403) {
                                            if (b == 414) {
                                                if (1 == com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.u).h(az.f24266a).h(ba.f24267a).j(0))) {
                                                    com.xunmeng.pinduoduo.social.new_moments.a.d dVar = new com.xunmeng.pinduoduo.social.new_moments.a.d();
                                                    dVar.c(this.u);
                                                    arrayList.add(dVar);
                                                } else {
                                                    com.xunmeng.pinduoduo.social.new_moments.a.c cVar = new com.xunmeng.pinduoduo.social.new_moments.a.c();
                                                    cVar.c(this.u);
                                                    arrayList.add(cVar);
                                                }
                                            } else if (b != 601) {
                                                if (b != 604) {
                                                    switch (b) {
                                                        case 137:
                                                            com.xunmeng.pinduoduo.social.new_moments.a.ba baVar = new com.xunmeng.pinduoduo.social.new_moments.a.ba();
                                                            baVar.c(this.u);
                                                            arrayList.add(baVar);
                                                            break;
                                                        case 138:
                                                        case 139:
                                                            if (((UniversalDetailConDef) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.u).h(ao.f24255a).j(null)) != null) {
                                                                com.xunmeng.pinduoduo.social.new_moments.a.bk bkVar = new com.xunmeng.pinduoduo.social.new_moments.a.bk();
                                                                bkVar.c(this.u);
                                                                arrayList.add(bkVar);
                                                            }
                                                            com.xunmeng.pinduoduo.social.new_moments.a.m mVar = new com.xunmeng.pinduoduo.social.new_moments.a.m();
                                                            mVar.c(this.u);
                                                            arrayList.add(mVar);
                                                            break;
                                                        case 140:
                                                            if (((UniversalDetailConDef) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.u).h(ap.f24256a).j(null)) != null) {
                                                                com.xunmeng.pinduoduo.social.new_moments.a.bk bkVar2 = new com.xunmeng.pinduoduo.social.new_moments.a.bk();
                                                                bkVar2.c(this.u);
                                                                arrayList.add(bkVar2);
                                                            }
                                                            com.xunmeng.pinduoduo.social.new_moments.a.aa aaVar = new com.xunmeng.pinduoduo.social.new_moments.a.aa();
                                                            aaVar.c(this.u);
                                                            arrayList.add(aaVar);
                                                            break;
                                                        default:
                                                            switch (b) {
                                                                case 503:
                                                                    if (((UniversalDetailConDef) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.u).h(bb.f24268a).j(null)) != null) {
                                                                        com.xunmeng.pinduoduo.social.new_moments.a.bk bkVar3 = new com.xunmeng.pinduoduo.social.new_moments.a.bk();
                                                                        bkVar3.c(this.u);
                                                                        arrayList.add(bkVar3);
                                                                    }
                                                                    MallUpdateInfo mallUpdateInfo = (MallUpdateInfo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.u).h(bc.f24269a).j(null);
                                                                    if (mallUpdateInfo != null) {
                                                                        final List<MediaBrief> multiMediaList = mallUpdateInfo.getMultiMediaList();
                                                                        if (multiMediaList != null && !multiMediaList.isEmpty()) {
                                                                            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.u).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, multiMediaList) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.d.bd
                                                                                private final ai b;
                                                                                private final List c;

                                                                                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                                                                                public void a(Object obj) {
                                                                                    this.b.A(this.c, (Moment) obj);
                                                                                }

                                                                                /* JADX INFO: Access modifiers changed from: package-private */
                                                                                {
                                                                                    this.b = this;
                                                                                    this.c = multiMediaList;
                                                                                }
                                                                            });
                                                                        }
                                                                        if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) a.C0881a.a(this.u).g(be.f24270a).g(bf.f24271a).c(0)) > 0) {
                                                                            com.xunmeng.pinduoduo.social.new_moments.a.j jVar = new com.xunmeng.pinduoduo.social.new_moments.a.j();
                                                                            jVar.c(this.u);
                                                                            arrayList.add(jVar);
                                                                        }
                                                                        com.xunmeng.pinduoduo.social.new_moments.a.s sVar = new com.xunmeng.pinduoduo.social.new_moments.a.s();
                                                                        sVar.c(this.u);
                                                                        arrayList.add(sVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 504:
                                                                    if (((UniversalDetailConDef) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.u).h(bh.f24273a).j(null)) != null) {
                                                                        com.xunmeng.pinduoduo.social.new_moments.a.bk bkVar4 = new com.xunmeng.pinduoduo.social.new_moments.a.bk();
                                                                        bkVar4.c(this.u);
                                                                        arrayList.add(bkVar4);
                                                                    }
                                                                    com.xunmeng.pinduoduo.social.new_moments.a.r rVar = new com.xunmeng.pinduoduo.social.new_moments.a.r();
                                                                    rVar.c(this.u);
                                                                    arrayList.add(rVar);
                                                                    break;
                                                                case 505:
                                                                    if (((UniversalDetailConDef) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.u).h(bi.f24274a).j(null)) != null) {
                                                                        com.xunmeng.pinduoduo.social.new_moments.a.bk bkVar5 = new com.xunmeng.pinduoduo.social.new_moments.a.bk();
                                                                        bkVar5.c(this.u);
                                                                        arrayList.add(bkVar5);
                                                                    }
                                                                    com.xunmeng.pinduoduo.social.new_moments.a.p pVar = new com.xunmeng.pinduoduo.social.new_moments.a.p();
                                                                    pVar.c(this.u);
                                                                    arrayList.add(pVar);
                                                                    break;
                                                                case 506:
                                                                    com.xunmeng.pinduoduo.social.new_moments.a.ap apVar = new com.xunmeng.pinduoduo.social.new_moments.a.ap();
                                                                    apVar.e("#FFFFFF");
                                                                    apVar.d(10);
                                                                    arrayList.add(apVar);
                                                                    com.xunmeng.pinduoduo.social.new_moments.a.o oVar = new com.xunmeng.pinduoduo.social.new_moments.a.o();
                                                                    oVar.c(this.u);
                                                                    arrayList.add(oVar);
                                                                    com.xunmeng.pinduoduo.social.new_moments.a.ap apVar2 = new com.xunmeng.pinduoduo.social.new_moments.a.ap();
                                                                    apVar2.e("#FFFFFF");
                                                                    apVar2.d(16);
                                                                    arrayList.add(apVar2);
                                                                    break;
                                                                case 507:
                                                                    if (((UniversalDetailConDef) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.u).h(bj.f24275a).j(null)) != null) {
                                                                        com.xunmeng.pinduoduo.social.new_moments.a.bk bkVar6 = new com.xunmeng.pinduoduo.social.new_moments.a.bk();
                                                                        bkVar6.c(this.u);
                                                                        arrayList.add(bkVar6);
                                                                    }
                                                                    if (!com.xunmeng.pinduoduo.social.common.util.a.c((List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.u).h(bk.f24276a).j(null))) {
                                                                        com.xunmeng.pinduoduo.social.new_moments.a.t tVar = new com.xunmeng.pinduoduo.social.new_moments.a.t();
                                                                        tVar.c(this.u);
                                                                        arrayList.add(tVar);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 508:
                                                                    if (((UniversalDetailConDef) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.u).h(bl.f24277a).j(null)) != null) {
                                                                        com.xunmeng.pinduoduo.social.new_moments.a.bk bkVar7 = new com.xunmeng.pinduoduo.social.new_moments.a.bk();
                                                                        bkVar7.c(this.u);
                                                                        arrayList.add(bkVar7);
                                                                    }
                                                                    com.xunmeng.pinduoduo.social.new_moments.a.q qVar = new com.xunmeng.pinduoduo.social.new_moments.a.q();
                                                                    qVar.c(this.u);
                                                                    arrayList.add(qVar);
                                                                    MallUpdateInfo mallUpdateInfo2 = (MallUpdateInfo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.u).h(bm.f24278a).j(null);
                                                                    if (mallUpdateInfo2 != null && !mallUpdateInfo2.getGoodsList().isEmpty()) {
                                                                        com.xunmeng.pinduoduo.social.new_moments.a.s sVar2 = new com.xunmeng.pinduoduo.social.new_moments.a.s();
                                                                        sVar2.c(this.u);
                                                                        arrayList.add(sVar2);
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 509:
                                                                    if (((UniversalDetailConDef) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.u).h(bn.f24279a).j(null)) != null) {
                                                                        com.xunmeng.pinduoduo.social.new_moments.a.bk bkVar8 = new com.xunmeng.pinduoduo.social.new_moments.a.bk();
                                                                        bkVar8.c(this.u);
                                                                        arrayList.add(bkVar8);
                                                                    }
                                                                    com.xunmeng.pinduoduo.social.new_moments.a.n nVar = new com.xunmeng.pinduoduo.social.new_moments.a.n();
                                                                    nVar.c(this.u);
                                                                    arrayList.add(nVar);
                                                                    break;
                                                                default:
                                                                    PLog.logI("MomentDetailSectionModel", "momentType = " + b + " not hit", "0");
                                                                    if (com.xunmeng.pinduoduo.timeline.b.ap.af()) {
                                                                        com.xunmeng.pinduoduo.timeline.extension.cmt.a.a(ReportGroupInfo.TIMELINE.getBizType(), "moment_type_error").j("moment_type", String.valueOf(b)).o();
                                                                        break;
                                                                    }
                                                                    break;
                                                            }
                                                    }
                                                } else {
                                                    com.xunmeng.pinduoduo.social.new_moments.a.bm bmVar = new com.xunmeng.pinduoduo.social.new_moments.a.bm();
                                                    bmVar.c(this.u);
                                                    arrayList.add(bmVar);
                                                }
                                            } else if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.u).h(bo.f24280a).h(bp.f24281a).j(-1)) == 26) {
                                                this.u.setGoods(this.u.getFollowBuyGoods());
                                                com.xunmeng.pinduoduo.social.new_moments.a.i iVar = new com.xunmeng.pinduoduo.social.new_moments.a.i();
                                                iVar.c(this.u);
                                                arrayList.add(iVar);
                                            } else {
                                                com.xunmeng.pinduoduo.social.new_moments.a.w wVar = new com.xunmeng.pinduoduo.social.new_moments.a.w();
                                                wVar.c(this.u);
                                                arrayList.add(wVar);
                                            }
                                        } else {
                                            com.xunmeng.pinduoduo.social.new_moments.a.bk bkVar9 = new com.xunmeng.pinduoduo.social.new_moments.a.bk();
                                            bkVar9.c(this.u);
                                            arrayList.add(bkVar9);
                                            com.xunmeng.pinduoduo.social.new_moments.a.g gVar = new com.xunmeng.pinduoduo.social.new_moments.a.g();
                                            gVar.c(this.u);
                                            arrayList.add(gVar);
                                        }
                                    } else {
                                        String str = (String) a.b.a(this.u).g(aw.f24263a).g(ax.f24264a).b();
                                        y(str);
                                        UniversalDetailConDef universalDetailConDef = (UniversalDetailConDef) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.u).h(ay.f24265a).j(null);
                                        if (this.s && universalDetailConDef != null) {
                                            com.xunmeng.pinduoduo.social.new_moments.a.bk bkVar10 = new com.xunmeng.pinduoduo.social.new_moments.a.bk();
                                            bkVar10.c(this.u);
                                            arrayList.add(bkVar10);
                                        } else if (!TextUtils.isEmpty(str)) {
                                            com.xunmeng.pinduoduo.social.new_moments.a.bl blVar = new com.xunmeng.pinduoduo.social.new_moments.a.bl();
                                            blVar.c(this.u);
                                            blVar.f = str;
                                            arrayList.add(blVar);
                                        }
                                        com.xunmeng.pinduoduo.social.new_moments.a.y yVar = new com.xunmeng.pinduoduo.social.new_moments.a.y();
                                        yVar.c(this.u);
                                        arrayList.add(yVar);
                                    }
                                } else {
                                    com.xunmeng.pinduoduo.social.new_moments.a.az azVar = new com.xunmeng.pinduoduo.social.new_moments.a.az();
                                    azVar.c(this.u);
                                    arrayList.add(azVar);
                                }
                            } else {
                                String str2 = (String) a.b.a(this.u).g(aq.f24257a).g(ar.f24258a).b();
                                y(str2);
                                UniversalDetailConDef universalDetailConDef2 = (UniversalDetailConDef) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.u).h(as.f24259a).j(null);
                                if (this.s && universalDetailConDef2 != null) {
                                    com.xunmeng.pinduoduo.social.new_moments.a.bk bkVar11 = new com.xunmeng.pinduoduo.social.new_moments.a.bk();
                                    bkVar11.c(this.u);
                                    arrayList.add(bkVar11);
                                } else if (!TextUtils.isEmpty(str2)) {
                                    com.xunmeng.pinduoduo.social.new_moments.a.bl blVar2 = new com.xunmeng.pinduoduo.social.new_moments.a.bl();
                                    blVar2.c(this.u);
                                    blVar2.f = str2;
                                    arrayList.add(blVar2);
                                }
                                if (!this.t) {
                                    com.xunmeng.pinduoduo.social.new_moments.a.ac acVar = new com.xunmeng.pinduoduo.social.new_moments.a.ac();
                                    acVar.c(this.u);
                                    arrayList.add(acVar);
                                }
                                if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) a.C0881a.a(this.u).g(at.f24260a).g(au.f24261a).c(0)) > 0) {
                                    com.xunmeng.pinduoduo.social.new_moments.a.j jVar2 = new com.xunmeng.pinduoduo.social.new_moments.a.j();
                                    jVar2.c(this.u);
                                    arrayList.add(jVar2);
                                }
                                com.xunmeng.pinduoduo.social.new_moments.a.i iVar2 = new com.xunmeng.pinduoduo.social.new_moments.a.i();
                                iVar2.c(this.u);
                                arrayList.add(iVar2);
                                arrayList.addAll(x());
                            }
                        } else {
                            com.xunmeng.pinduoduo.social.new_moments.a.v vVar = new com.xunmeng.pinduoduo.social.new_moments.a.v();
                            vVar.c(this.u);
                            arrayList.add(vVar);
                        }
                    } else {
                        String str3 = (String) a.b.a(this.u).g(al.f24252a).g(am.f24253a).b();
                        y(str3);
                        UniversalDetailConDef universalDetailConDef3 = (UniversalDetailConDef) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.u).h(an.f24254a).j(null);
                        if (this.s && universalDetailConDef3 != null) {
                            com.xunmeng.pinduoduo.social.new_moments.a.bk bkVar12 = new com.xunmeng.pinduoduo.social.new_moments.a.bk();
                            bkVar12.c(this.u);
                            arrayList.add(bkVar12);
                        } else if (!TextUtils.isEmpty(str3)) {
                            com.xunmeng.pinduoduo.social.new_moments.a.bl blVar3 = new com.xunmeng.pinduoduo.social.new_moments.a.bl();
                            blVar3.c(this.u);
                            blVar3.f = str3;
                            arrayList.add(blVar3);
                        }
                        com.xunmeng.pinduoduo.social.new_moments.a.x xVar = new com.xunmeng.pinduoduo.social.new_moments.a.x();
                        xVar.c(this.u);
                        arrayList.add(xVar);
                    }
                } else {
                    String str4 = (String) a.b.a(this.u).g(cc.f24294a).g(cd.f24295a).b();
                    y(str4);
                    UniversalDetailConDef universalDetailConDef4 = (UniversalDetailConDef) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.u).h(ce.f24296a).j(null);
                    if (this.s && universalDetailConDef4 != null) {
                        com.xunmeng.pinduoduo.social.new_moments.a.bk bkVar13 = new com.xunmeng.pinduoduo.social.new_moments.a.bk();
                        bkVar13.c(this.u);
                        arrayList.add(bkVar13);
                    } else if (!TextUtils.isEmpty(str4)) {
                        com.xunmeng.pinduoduo.social.new_moments.a.bl blVar4 = new com.xunmeng.pinduoduo.social.new_moments.a.bl();
                        blVar4.c(this.u);
                        blVar4.f = str4;
                        arrayList.add(blVar4);
                    }
                    com.xunmeng.pinduoduo.social.new_moments.a.z zVar = new com.xunmeng.pinduoduo.social.new_moments.a.z();
                    zVar.c(this.u);
                    arrayList.add(zVar);
                }
            } else {
                String str5 = (String) a.b.a(this.u).g(br.f24283a).g(ca.f24292a).b();
                y(str5);
                UniversalDetailConDef universalDetailConDef5 = (UniversalDetailConDef) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.u).h(cb.f24293a).j(null);
                if (this.s && universalDetailConDef5 != null) {
                    com.xunmeng.pinduoduo.social.new_moments.a.bk bkVar14 = new com.xunmeng.pinduoduo.social.new_moments.a.bk();
                    bkVar14.c(this.u);
                    arrayList.add(bkVar14);
                } else if (!TextUtils.isEmpty(str5)) {
                    com.xunmeng.pinduoduo.social.new_moments.a.bl blVar5 = new com.xunmeng.pinduoduo.social.new_moments.a.bl();
                    blVar5.c(this.u);
                    blVar5.f = str5;
                    arrayList.add(blVar5);
                }
                com.xunmeng.pinduoduo.social.new_moments.a.i iVar3 = new com.xunmeng.pinduoduo.social.new_moments.a.i();
                iVar3.c(this.u);
                arrayList.add(iVar3);
                arrayList.addAll(x());
            }
        } else {
            if (this.u != null && this.u.getOrderStyle() == 1 && this.u.getLiveOrder() != null) {
                com.xunmeng.pinduoduo.social.new_moments.a.l lVar = new com.xunmeng.pinduoduo.social.new_moments.a.l();
                lVar.c(this.u);
                arrayList.add(lVar);
            } else if (this.u != null && this.u.getOrderStyle() == 2 && this.u.getVideoOrder() != null) {
                com.xunmeng.pinduoduo.social.new_moments.a.ao aoVar = new com.xunmeng.pinduoduo.social.new_moments.a.ao();
                aoVar.c(this.u);
                arrayList.add(aoVar);
            } else {
                com.xunmeng.pinduoduo.social.new_moments.a.an anVar = new com.xunmeng.pinduoduo.social.new_moments.a.an();
                anVar.c(this.u);
                arrayList.add(anVar);
            }
            arrayList.addAll(x());
        }
        arrayList.addAll(w());
        return arrayList;
    }

    private Review F(List<MediaBrief> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, q, false, 23914);
        if (c.f1422a) {
            return (Review) c.b;
        }
        Review.ReviewVideo reviewVideo = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        Review review = new Review();
        review.setReview_id(com.xunmeng.pinduoduo.social.common.util.ac.a());
        ArrayList arrayList = new ArrayList(com.xunmeng.pinduoduo.aop_defensor.l.u(list));
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            MediaBrief mediaBrief = (MediaBrief) V.next();
            if (mediaBrief != null && !TextUtils.isEmpty(mediaBrief.getImageUrl())) {
                String type = mediaBrief.getType();
                if (TextUtils.equals(type, "image")) {
                    ReviewPicInfo reviewPicInfo = new ReviewPicInfo();
                    reviewPicInfo.setJumpType(-1);
                    reviewPicInfo.setUrl(mediaBrief.getImageUrl());
                    reviewPicInfo.setWidth(mediaBrief.getImageWidth());
                    reviewPicInfo.setHeight(mediaBrief.getImageHeight());
                    arrayList.add(reviewPicInfo);
                } else if (com.xunmeng.pinduoduo.social.common.util.ci.aA() && TextUtils.equals(type, "video")) {
                    reviewVideo = new Review.ReviewVideo();
                    reviewVideo.setUrl(mediaBrief.getUrl());
                    reviewVideo.setWidth(mediaBrief.getWidth());
                    reviewVideo.setHeight(mediaBrief.getHeight());
                    reviewVideo.setCoverImageUrl(mediaBrief.getImageUrl());
                    reviewVideo.setCoverImageWidth(String.valueOf(mediaBrief.getImageWidth()));
                    reviewVideo.setCoverImageHeight(String.valueOf(mediaBrief.getImageHeight()));
                    reviewVideo.setNeedTranscode(Boolean.valueOf(mediaBrief.isNeedTranscode()));
                    reviewVideo.setNeedAutoPlay(mediaBrief.isNeedAutoplay());
                }
            }
        }
        review.setReviewVideo(reviewVideo);
        review.setReviewPicInfos(arrayList);
        return review;
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public boolean equals(Object obj) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{obj}, this, q, false, 23917);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return com.xunmeng.pinduoduo.basekit.util.q.a(this.u, ((ai) obj).u);
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public List<com.xunmeng.pinduoduo.social.new_moments.a.ab> h() {
        boolean z;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, q, false, 23904);
        if (c.f1422a) {
            return (List) c.b;
        }
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) a.C0881a.a(this.u).g(aj.f24250a).c(0));
        if (501 != b && 502 != b) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return C();
        }
        ArrayList arrayList = new ArrayList(0);
        arrayList.addAll(D());
        arrayList.addAll(E());
        arrayList.addAll(p());
        return arrayList;
    }

    public int hashCode() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, q, false, 23918);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.u == null) {
            return 0;
        }
        int timestamp = (int) (this.u.getTimestamp() ^ (this.u.getTimestamp() >>> 32));
        User user = this.u.getUser();
        return (timestamp * 31) + (user != null ? user.hashCode() : 0);
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public int i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, q, false, 23906);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) a.C0881a.a(this.u).g(av.f24262a).c(0));
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public void m() {
        if (com.android.efix.d.c(new Object[0], this, q, false, 23919).f1422a) {
            return;
        }
        a.b.h(f()).l(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.d.bz
            private final ai b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.z((com.xunmeng.pinduoduo.social.new_moments.a.ab) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    public List<com.xunmeng.pinduoduo.social.new_moments.a.ab> p() {
        boolean z;
        boolean z2;
        AddRecUserFriends addRecUserFriends;
        List<FriendInfo> recUserFriendList;
        boolean z3;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, q, false, 23916);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList(0);
        if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) a.C0881a.a(this.u).g(bq.f24282a).c(0)) == 506) {
            boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) a.C0881a.a(this.u).g(bs.f24284a).c(false));
            com.xunmeng.pinduoduo.social.new_moments.a.ap apVar = new com.xunmeng.pinduoduo.social.new_moments.a.ap();
            apVar.f22319a = g;
            arrayList.add(apVar);
            return arrayList;
        }
        com.xunmeng.pinduoduo.social.new_moments.a.ay ayVar = new com.xunmeng.pinduoduo.social.new_moments.a.ay();
        ayVar.c(this.u);
        arrayList.add(ayVar);
        AdsConfig adsConfig = (AdsConfig) a.C0881a.a(this.u).g(bt.f24285a).b();
        if (adsConfig != null && !adsConfig.isShowLikes()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            com.xunmeng.pinduoduo.social.new_moments.a.k kVar = new com.xunmeng.pinduoduo.social.new_moments.a.k();
            kVar.c(this.u);
            arrayList.add(kVar);
        }
        if (adsConfig != null && !adsConfig.isShowComments()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            List<Comment> list = (List) a.C0881a.a(this.u).g(bu.f24286a).c(new ArrayList(0));
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
            int min = Math.min(u, com.xunmeng.pinduoduo.social.common.e.a.b.f());
            String str = (String) a.C0881a.a(this.u).g(bv.f24287a).b();
            if (min >= u && TextUtils.isEmpty(str)) {
                z3 = false;
            } else {
                z3 = true;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075kp\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", a.C0881a.a(this.u).g(bw.f24288a).b(), Integer.valueOf(u), Integer.valueOf(min));
            for (int i = 0; i < min; i++) {
                com.xunmeng.pinduoduo.social.new_moments.a.bj bjVar = new com.xunmeng.pinduoduo.social.new_moments.a.bj();
                bjVar.c(this.u);
                Comment comment = (Comment) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                comment.setFirstItem(false);
                comment.setLastItem(false);
                comment.setHasMoreComment(false);
                if (i == 0) {
                    comment.setFirstItem(true);
                    if (u == 1) {
                        comment.setLastItem(true);
                    }
                } else if (i == min - 1) {
                    comment.setLastItem(!z3);
                    comment.setHasMoreComment(z3);
                }
                bjVar.f = comment;
                bjVar.j(list);
                arrayList.add(bjVar);
            }
            if (z3) {
                com.xunmeng.pinduoduo.social.new_moments.a.u uVar = new com.xunmeng.pinduoduo.social.new_moments.a.u();
                uVar.c(this.u);
                arrayList.add(uVar);
            }
        }
        boolean g2 = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) a.C0881a.a(this.u).g(bx.f24289a).c(false));
        com.xunmeng.pinduoduo.social.new_moments.a.ap apVar2 = new com.xunmeng.pinduoduo.social.new_moments.a.ap();
        apVar2.f22319a = g2;
        arrayList.add(apVar2);
        if (com.xunmeng.pinduoduo.timeline.manager.k.c().d() && (addRecUserFriends = (AddRecUserFriends) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.u).h(by.f24290a).j(null)) != null && (recUserFriendList = addRecUserFriends.getRecUserFriendList()) != null && !com.xunmeng.pinduoduo.social.common.util.a.c(recUserFriendList)) {
            com.xunmeng.pinduoduo.timeline.new_moments.b.a aVar = new com.xunmeng.pinduoduo.timeline.new_moments.b.a(recUserFriendList, "tl_re_add_friend_module_rec_friend");
            aVar.c(this.u);
            arrayList.add(aVar);
            arrayList.add(new com.xunmeng.pinduoduo.social.new_moments.a.ap());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void z(com.xunmeng.pinduoduo.social.new_moments.a.ab abVar) {
        abVar.x(this.u, this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void A(List list, Moment moment) {
        moment.setReview(F(list));
    }

    public void r(Moment moment) {
        this.u = moment;
    }
}
