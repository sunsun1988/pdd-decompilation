package com.xunmeng.pinduoduo.comment.b;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonObject;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.comment_base.extension.CommentGoodsEntity;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.target.EmptyTarget;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.timeline.extension.selection.Selection;
import com.xunmeng.pinduoduo.ui.widget.BorderTextView;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements View.OnClickListener {
    private final TextView A;
    private final View B;
    private final View C;
    private final BorderTextView D;
    private final BorderTextView E;
    private final TextView F;
    private final View G;
    private final View H;
    private final IconSVGView I;
    private final View J;
    private boolean K;
    private String L;
    private final com.xunmeng.pinduoduo.comment.interfaces.a M;
    private List<JsonObject> N;
    private boolean O;
    private boolean P;
    private boolean Q;
    private boolean R;
    private boolean S;
    private boolean T;
    private boolean V;
    private boolean W;

    /* renamed from: a  reason: collision with root package name */
    public LinearLayout f13413a;
    public LinearLayout b;
    public LinearLayout c;
    public LinearLayout d;
    public LinearLayout e;
    public LinearLayout f;
    public final RoundedImageView g;
    public final RoundedImageView h;
    public Context i;
    private final View u;
    private final ConstraintLayout v;
    private final IconSVGView w;
    private final IconSVGView x;
    private final IconSVGView y;
    private final TextView z;
    private boolean U = true;
    private boolean X = true;
    private boolean Y = true;

    public void t(List<FriendInfo> list, List<JsonObject> list2) {
        JsonObject jsonObject;
        String str;
        boolean z;
        if (list2 != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list2) != 0) {
            this.N = list2;
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list2);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.z, ImString.getString((int) R.string.app_comment_share_moments_with_friends_hint));
            this.c.setVisibility(8);
            this.d.setVisibility(0);
            this.y.setVisibility(8);
            int i = 0;
            while (true) {
                if (i < u) {
                    FriendInfo friendInfo = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                    if (friendInfo != null) {
                        String avatar = friendInfo.getAvatar();
                        if (!TextUtils.isEmpty(avatar)) {
                            GlideUtils.with(this.i).load(avatar).asBitmap().build().into(new EmptyTarget() { // from class: com.xunmeng.pinduoduo.comment.b.a.3
                                @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
                                public void onResourceReady(Object obj) {
                                    a.this.g.setImageBitmap((Bitmap) obj);
                                }
                            });
                            break;
                        }
                    }
                    i++;
                } else {
                    i = 0;
                    break;
                }
            }
            if (this.z.getPaint() != null && this.w != null) {
                int displayWidth = (int) ((((ScreenUtil.getDisplayWidth(this.i) - this.w.getWidth()) - 57) - ScreenUtil.dip2px(81.0f)) - this.z.getPaint().measureText(this.z.getText().toString()));
                if (displayWidth > ScreenUtil.dip2px(24.0f)) {
                    z = true;
                } else {
                    z = false;
                }
                this.X = z;
                Logger.logI("Comment.CommentAnonymousHolder", "left width = " + displayWidth, "0");
            }
            int i2 = u - 1;
            if (i < i2) {
                int i3 = i + 1;
                while (true) {
                    if (i3 >= u) {
                        break;
                    }
                    List<JsonObject> list3 = this.N;
                    if (list3 != null) {
                        jsonObject = (JsonObject) com.xunmeng.pinduoduo.aop_defensor.l.y(list3, i3);
                    } else {
                        jsonObject = null;
                    }
                    if (jsonObject != null) {
                        str = com.xunmeng.pinduoduo.comment.f.c.a(jsonObject, "avatar");
                    } else {
                        str = com.pushsdk.a.d;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        if (this.X) {
                            com.xunmeng.pinduoduo.aop_defensor.l.T(this.H, 0);
                            if (i2 >= 2) {
                                this.D.setText(ImString.format(R.string.app_comment_pxq_remain_friends_text, Integer.valueOf(i2)));
                            } else {
                                this.D.setText(com.pushsdk.a.d);
                            }
                            GlideUtils.with(this.i).load(str).asBitmap().build().into(new EmptyTarget() { // from class: com.xunmeng.pinduoduo.comment.b.a.4
                                @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
                                public void onResourceReady(Object obj) {
                                    a.this.h.setImageBitmap((Bitmap) obj);
                                }
                            });
                        } else {
                            com.xunmeng.pinduoduo.aop_defensor.l.T(this.H, 8);
                            if (u >= 1) {
                                this.E.setText(ImString.format(R.string.app_comment_pxq_remain_friends_text, Integer.valueOf(u)));
                            } else {
                                this.E.setText(com.pushsdk.a.d);
                            }
                        }
                    }
                    i3++;
                }
            } else {
                this.E.setText(com.pushsdk.a.d);
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.H, 8);
            }
            IconSVGView iconSVGView = this.w;
            if (iconSVGView != null) {
                iconSVGView.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#E02E24"));
            }
            if (this.S) {
                this.R = true;
            } else {
                this.U = true;
                com.xunmeng.pinduoduo.comment.interfaces.a aVar = this.M;
                if (aVar != null) {
                    aVar.P(true);
                }
            }
            ak(true);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.z, ImString.getString((int) R.string.app_comment_share_moments_hint));
        this.c.setVisibility(0);
        this.d.setVisibility(8);
        this.N = null;
        this.y.setVisibility(0);
    }

    private void aa() {
        String str;
        LinearLayout linearLayout = this.e;
        if (linearLayout == null) {
            return;
        }
        linearLayout.setVisibility(0);
        IconSVGView iconSVGView = this.x;
        if (this.T) {
            str = "#E02E24";
        } else {
            str = "#E0E0E0";
        }
        iconSVGView.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a(str));
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.C, 0);
    }

    private void ab() {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.C, 0);
        this.F.setVisibility(0);
    }

    private void ac() {
        String str;
        if (this.e == null) {
            return;
        }
        this.b.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.B, 0);
        this.e.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.J, 0);
        IconSVGView iconSVGView = this.x;
        if (this.T) {
            str = "#E02E24";
        } else {
            str = "#E0E0E0";
        }
        iconSVGView.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a(str));
    }

    private void ad() {
        String str;
        if (this.f != null && this.e != null) {
            this.b.setVisibility(0);
            this.f.setVisibility(8);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.A, ImString.getString((int) R.string.app_comment_not_publish));
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.J, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.B, 0);
            this.e.setVisibility(0);
            IconSVGView iconSVGView = this.x;
            if (this.T) {
                str = "#E02E24";
            } else {
                str = "#E0E0E0";
            }
            iconSVGView.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a(str));
        }
    }

    private void ae() {
        this.b.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.C, 0);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.J, 0);
        this.F.setVisibility(0);
    }

    private void af() {
        if (this.f == null) {
            return;
        }
        this.b.setVisibility(0);
        this.f.setVisibility(8);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.A, ImString.getString((int) R.string.app_comment_not_publish));
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.C, 0);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.J, 0);
        this.F.setVisibility(0);
    }

    private void ag() {
        this.v.setVisibility(0);
        ai(true);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.C, 0);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.J, 0);
        this.F.setVisibility(0);
    }

    private void ah() {
        String str;
        if (this.e == null) {
            return;
        }
        this.v.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.J, 0);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.B, 0);
        this.e.setVisibility(0);
        IconSVGView iconSVGView = this.x;
        if (this.T) {
            str = "#E02E24";
        } else {
            str = "#E0E0E0";
        }
        iconSVGView.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a(str));
        ai(true);
    }

    private int aj() {
        List<JsonObject> list = this.N;
        if (list != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        }
        return 0;
    }

    private void ak(boolean z) {
        float f;
        RoundedImageView roundedImageView = this.g;
        float f2 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        roundedImageView.setAlpha(f);
        RoundedImageView roundedImageView2 = this.h;
        if (!z) {
            f2 = 0.3f;
        }
        roundedImageView2.setAlpha(f2);
        int aj = aj();
        String str = "#00000000";
        if (this.X) {
            BorderTextView borderTextView = this.D;
            if (!z) {
                str = "#4d000000";
            } else if (aj != 2) {
                str = "#b7000000";
            }
            borderTextView.setBackgroundColor(com.xunmeng.pinduoduo.util.r.b(str, 0));
            return;
        }
        BorderTextView borderTextView2 = this.E;
        if (!z) {
            str = "#4d000000";
        } else if (aj != 1) {
            str = "#b7000000";
        }
        borderTextView2.setBackgroundColor(com.xunmeng.pinduoduo.util.r.b(str, 0));
    }

    public Selection.Builder j(List<JsonObject> list) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000737g", "0");
        return Selection.Builder.get().setMainTitle(ImString.get(R.string.app_comment_pxq_friends_invite)).setSelectedFriends(list).setConfirmMode(Selection.ConfirmMode.SET_RESULT).setSelectMode(Selection.SelectMode.MULTI_ONLY).scene("REMIND_PANEL");
    }

    public void k(int i, Intent intent) {
        if (i != 10000) {
            Logger.logI("Comment.CommentAnonymousHolder", "onActivityResult requestCode:" + i, "0");
            return;
        }
        Logger.logI("Comment.CommentAnonymousHolder", "onActivityResult.request pxq friends:" + intent.toString(), "0");
        try {
            final Serializable serializableExtra = intent.getSerializableExtra("selected_friends");
            com.xunmeng.pinduoduo.bolts.b.f(ThreadBiz.Comment, "setPxqFriends_1", new Callable<List<JsonObject>>() { // from class: com.xunmeng.pinduoduo.comment.b.a.2
                @Override // java.util.concurrent.Callable
                /* renamed from: c */
                public List<JsonObject> call() throws Exception {
                    return JSONFormatUtils.fromJson2List(JSONFormatUtils.toJson(serializableExtra), JsonObject.class);
                }
            }).g("setPxqFriends_2", new com.xunmeng.pinduoduo.bolts.j<List<JsonObject>, Object>() { // from class: com.xunmeng.pinduoduo.comment.b.a.1
                @Override // com.xunmeng.pinduoduo.bolts.j
                public Object a(com.xunmeng.pinduoduo.bolts.b<List<JsonObject>> bVar) throws Exception {
                    if (!com.xunmeng.pinduoduo.util.x.a(a.this.i)) {
                        return null;
                    }
                    a.this.t((List) serializableExtra, bVar.l());
                    return null;
                }
            });
        } catch (Exception e) {
            Logger.e("Comment.CommentAnonymousHolder", e);
        }
    }

    public int l() {
        if (!this.R && !this.U) {
            return 1;
        }
        return 0;
    }

    public void n(com.xunmeng.pinduoduo.comment_base.extension.a aVar) {
        LinearLayout linearLayout;
        List<JsonObject> list = this.N;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.N);
            while (V.hasNext()) {
                JsonObject jsonObject = (JsonObject) V.next();
                if (jsonObject != null) {
                    String a2 = com.xunmeng.pinduoduo.comment.f.c.a(jsonObject, "scid");
                    if (!TextUtils.isEmpty(a2)) {
                        arrayList.add(a2);
                    }
                }
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) > 0) {
                aVar.p = arrayList;
            }
        }
        if (this.V && (linearLayout = this.e) != null && linearLayout.getVisibility() != 0) {
            this.T = this.W;
        }
        aVar.q = this.T;
        int i = 0;
        if (this.O) {
            if (!this.P) {
                if (this.U) {
                    i = 1;
                } else {
                    i = 2;
                }
            } else if (this.R) {
                i = 3;
            } else {
                i = 4;
            }
        }
        aVar.r = i;
    }

    public void o(boolean z, boolean z2) {
        String str;
        IconSVGView iconSVGView = this.x;
        if (z) {
            str = "#E02E24";
        } else {
            str = "#E0E0E0";
        }
        iconSVGView.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a(str));
        this.T = z;
        this.K = z2;
    }

    public void r(boolean z) {
        String str;
        this.U = z;
        IconSVGView iconSVGView = this.w;
        if (iconSVGView != null) {
            if (z) {
                str = "#E02E24";
            } else {
                str = "#E0E0E0";
            }
            iconSVGView.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a(str));
        }
    }

    public a(View view, com.xunmeng.pinduoduo.comment.interfaces.a aVar, String str) {
        this.M = aVar;
        this.i = view.getContext();
        this.f13413a = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e18);
        this.v = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f09046e);
        this.B = view.findViewById(R.id.pdd_res_0x7f0917c5);
        this.e = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e05);
        this.c = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e1b);
        this.d = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e19);
        this.b = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e1d);
        this.f = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e1e);
        this.u = view.findViewById(R.id.pdd_res_0x7f0906b7);
        this.x = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090a18);
        this.w = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090a35);
        this.y = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090a33);
        this.A = (TextView) view.findViewById(R.id.pdd_res_0x7f0917cb);
        this.C = view.findViewById(R.id.pdd_res_0x7f0917d0);
        this.G = view.findViewById(R.id.pdd_res_0x7f0913c3);
        this.g = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090a30);
        this.h = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090a31);
        this.H = view.findViewById(R.id.pdd_res_0x7f0913c4);
        this.I = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090a2f);
        this.D = (BorderTextView) view.findViewById(R.id.pdd_res_0x7f0917c9);
        this.F = (TextView) view.findViewById(R.id.pdd_res_0x7f0916db);
        this.E = (BorderTextView) view.findViewById(R.id.pdd_res_0x7f0917c8);
        this.z = (TextView) view.findViewById(R.id.pdd_res_0x7f0917ca);
        this.J = view.findViewById(R.id.pdd_res_0x7f0916d7);
        LinearLayout linearLayout = this.f;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(this);
        }
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e1c);
        if (linearLayout2 != null) {
            linearLayout2.setOnClickListener(this);
        }
        IconSVGView iconSVGView = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090a33);
        if (iconSVGView != null) {
            iconSVGView.setOnClickListener(this);
        }
        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e1a);
        if (linearLayout3 != null) {
            linearLayout3.setOnClickListener(this);
        }
        LinearLayout linearLayout4 = this.e;
        if (linearLayout4 != null) {
            linearLayout4.setOnClickListener(this);
        }
        this.L = str;
    }

    private void Z(CommentGoodsEntity commentGoodsEntity, boolean z) {
        boolean z2;
        this.O = commentGoodsEntity.isOpenTimeline();
        if (!this.K) {
            this.T = z;
        }
        if (commentGoodsEntity.getAnonymous() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.W = z2;
        if (this.O) {
            if (commentGoodsEntity.getTimelinePublishMode() == 2) {
                this.P = true;
            } else if (commentGoodsEntity.getTimelinePublishMode() == 3) {
                this.Q = true;
            }
        }
    }

    private void ai(boolean z) {
        if (z) {
            com.xunmeng.pinduoduo.comment.c.a.c().pageElSn(2488273).impr().track();
        } else {
            com.xunmeng.pinduoduo.comment.c.a.c().pageElSn(2488273).click().track();
        }
    }

    public void m(CommentGoodsEntity commentGoodsEntity, boolean z, boolean z2) {
        Z(commentGoodsEntity, z2);
        boolean isEmbarrassingGoods = commentGoodsEntity.isEmbarrassingGoods();
        boolean z3 = true;
        if (commentGoodsEntity.getAnonymous() != 1) {
            z3 = false;
        }
        this.V = z;
        if (!this.O) {
            if (!isEmbarrassingGoods) {
                if (!z) {
                    aa();
                } else if (z3) {
                    ab();
                } else {
                    aa();
                }
            } else {
                ab();
            }
        } else if (isEmbarrassingGoods == this.Q) {
            if (!isEmbarrassingGoods) {
                if (!z) {
                    if (this.P) {
                        ac();
                    } else {
                        ad();
                    }
                } else if (!z3) {
                    if (this.P) {
                        ac();
                    } else {
                        ad();
                    }
                } else if (this.P) {
                    ae();
                } else {
                    af();
                }
            } else {
                ag();
            }
        } else if (!isEmbarrassingGoods) {
            if (!z) {
                ah();
            } else if (!z3) {
                ah();
            } else {
                ag();
            }
        } else if (this.P) {
            ae();
        } else {
            af();
        }
        LinearLayout linearLayout = this.e;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            NewEventTrackerUtils.with(this.i).pageElSn(757327).impr().track();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        IconSVGView iconSVGView;
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000737G", "0");
            return;
        }
        com.xunmeng.pinduoduo.comment.interfaces.a aVar = this.M;
        if (aVar != null) {
            aVar.E();
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f090e1a) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000737H", "0");
            com.xunmeng.pinduoduo.comment.interfaces.a aVar2 = this.M;
            if (aVar2 != null) {
                aVar2.N(this.N);
            }
            ai(false);
            return;
        }
        String str2 = "#E02E24";
        if (id == R.id.pdd_res_0x7f090e1e) {
            Logger.logI("Comment.CommentAnonymousHolder", "onClick.comment pxq sync manual suffix, manuallyPublishable:" + this.P, "0");
            if (this.P && this.w != null) {
                com.xunmeng.pinduoduo.comment.c.a.c().pageElSn(213593).click().track();
                if (this.R) {
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u000737U", "0");
                this.b.setVisibility(8);
                this.v.setVisibility(0);
                this.w.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#E02E24"));
                this.Y = false;
                this.R = true;
                this.S = true;
            }
        } else if (id == R.id.pdd_res_0x7f090e05) {
            Logger.logI("Comment.CommentAnonymousHolder", "onClick.comment anonymous, firstClick:" + this.Y + ", mPxqSyncChecked:" + this.U + ", mGoodsAnonymousChecked:" + this.T, "0");
            IconSVGView iconSVGView2 = this.x;
            if (this.T) {
                str2 = "#E0E0E0";
            }
            iconSVGView2.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a(str2));
            boolean z = !this.T;
            this.T = z;
            if (this.Y && this.U && z && (iconSVGView = this.w) != null) {
                iconSVGView.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#E0E0E0"));
                this.U = false;
                this.Y = false;
                ak(false);
                com.xunmeng.pinduoduo.comment.interfaces.a aVar3 = this.M;
                if (aVar3 != null) {
                    aVar3.P(this.U);
                }
            }
            if (this.T) {
                com.xunmeng.pinduoduo.comment.c.a.c().pageElSn(757327).click().track();
            }
        } else if (id == R.id.pdd_res_0x7f090e1c && this.w != null) {
            Logger.logI("Comment.CommentAnonymousHolder", "onClick.comment pxq sync2, mPxqSyncChecked:" + this.U + ", mPxqSyncManualUiChanged:" + this.S, "0");
            IconSVGView iconSVGView3 = this.w;
            if (!this.U) {
                str = "#E02E24";
            } else {
                str = "#E0E0E0";
            }
            iconSVGView3.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a(str));
            com.xunmeng.pinduoduo.comment.interfaces.a aVar4 = this.M;
            if (aVar4 != null) {
                aVar4.P(!this.U);
            }
            if (this.S) {
                IconSVGView iconSVGView4 = this.w;
                if (this.R) {
                    str2 = "#E0E0E0";
                }
                iconSVGView4.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a(str2));
                boolean z2 = !this.R;
                this.R = z2;
                ak(z2);
                if (this.R) {
                    com.xunmeng.pinduoduo.comment.c.a.c().pageElSn(504471).append("pinxiaoquan_share", 0).click().track();
                    return;
                }
                return;
            }
            this.Y = false;
            IconSVGView iconSVGView5 = this.w;
            if (this.U) {
                str2 = "#E0E0E0";
            }
            iconSVGView5.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a(str2));
            boolean z3 = !this.U;
            this.U = z3;
            ak(z3);
            com.xunmeng.pinduoduo.comment.c.a.c().pageElSn(504471).append("pinxiaoquan_share", !this.U ? 1 : 0).click().track();
        } else if (id == R.id.pdd_res_0x7f090a33) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000738k", "0");
            com.xunmeng.pinduoduo.comment.interfaces.a aVar5 = this.M;
            if (aVar5 != null) {
                aVar5.U();
            }
        }
    }

    public boolean p() {
        return this.T;
    }

    public boolean q() {
        return this.U;
    }

    public boolean s() {
        return this.Q;
    }
}
