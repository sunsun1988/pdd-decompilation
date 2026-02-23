package com.xunmeng.pinduoduo.timeline.remindlist.view;

import android.app.Activity;
import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.auth.PDDUserGender;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.social.common.util.al;
import com.xunmeng.pinduoduo.social.common.util.bj;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.RecGoods;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.RecGoodsModuleInfo;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.Remind;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class RemindRecGoodsView extends ConstraintLayout {
    private static final int v = ScreenUtil.dip2px(4.0f);
    private TextView w;
    private View x;
    private LinearLayout y;
    private TextView z;

    public RemindRecGoodsView(Context context) {
        this(context, null);
    }

    public RemindRecGoodsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JSONObject t(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return new JSONObject();
        }
    }

    public void n(final Remind remind, final View.OnClickListener onClickListener) {
        int dip2px = ScreenUtil.dip2px(48.0f);
        PLog.logI("RemindRecGoodsView", "goodsWidth = " + dip2px, "0");
        final RecGoodsModuleInfo needRecommendGoodsInfo = remind.getNeedRecommendGoodsInfo();
        if (needRecommendGoodsInfo == null) {
            setVisibility(8);
            return;
        }
        final List<RecGoods> recGoodsList = needRecommendGoodsInfo.getRecGoodsList();
        if (recGoodsList != null && !recGoodsList.isEmpty()) {
            this.y.removeAllViews();
            int min = Math.min(3, com.xunmeng.pinduoduo.aop_defensor.l.u(recGoodsList));
            for (int i = 0; i < min; i++) {
                RemindGoodsSelectView remindGoodsSelectView = new RemindGoodsSelectView(getContext());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dip2px, dip2px);
                if (i > 0) {
                    layoutParams.leftMargin = v;
                }
                remindGoodsSelectView.setLayoutParams(layoutParams);
                remindGoodsSelectView.n(remind, (RecGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(recGoodsList, i), needRecommendGoodsInfo.getRecommendType(), onClickListener);
                this.y.addView(remindGoodsSelectView);
            }
            if (needRecommendGoodsInfo.getRecommendType() != 1 && needRecommendGoodsInfo.getRecommendType() != 2) {
                if (needRecommendGoodsInfo.getRecommendType() == 3) {
                    this.w.setVisibility(8);
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.x, 8);
                    al.a(getContext()).g(R.color.pdd_res_0x7f060086).h(R.color.pdd_res_0x7f060086).j(ScreenUtil.dip2px(4.0f)).c(R.color.pdd_res_0x7f060388).e(R.color.pdd_res_0x7f060273).m(ScreenUtil.dip2px(0.5f)).n(R.color.pdd_res_0x7f060388).o(R.color.pdd_res_0x7f060273).q(this.z);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.z, ImString.get(R.string.app_timeline_remind_goods_select_module_from_receiver_btn_text));
                    this.z.setTag(remind);
                    this.z.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this, onClickListener, remind, needRecommendGoodsInfo) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.view.i
                        private final RemindRecGoodsView b;
                        private final View.OnClickListener c;
                        private final Remind d;
                        private final RecGoodsModuleInfo e;

                        @Override // com.xunmeng.pinduoduo.social.common.view.q
                        public void a(View view) {
                            this.b.o(this.c, this.d, this.e, view);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                            this.c = onClickListener;
                            this.d = remind;
                            this.e = needRecommendGoodsInfo;
                        }

                        @Override // com.xunmeng.pinduoduo.social.common.view.q
                        public long getFastClickInterval() {
                            return com.xunmeng.pinduoduo.social.common.view.r.b(this);
                        }

                        @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
                        public void onClick(View view) {
                            com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
                        }
                    });
                    return;
                }
                return;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.x, 0);
            this.w.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.w, ImString.format(R.string.app_timeline_remind_goods_select_module_title_text, com.xunmeng.pinduoduo.timeline.remindlist.d.d.f(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getFromUser()).h(b.f24664a).j(Integer.valueOf(PDDUserGender.UNKNOWN.code))))));
            if (needRecommendGoodsInfo.getRecommendType() == 1) {
                al.a(getContext()).r().q(this.z);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.z, ImString.get(R.string.app_timeline_remind_goods_select_module_from_sender_btn_text));
                this.z.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this, recGoodsList, remind, needRecommendGoodsInfo, onClickListener) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.view.c
                    private final RemindRecGoodsView b;
                    private final List c;
                    private final Remind d;
                    private final RecGoodsModuleInfo e;
                    private final View.OnClickListener f;

                    @Override // com.xunmeng.pinduoduo.social.common.view.q
                    public void a(View view) {
                        this.b.q(this.c, this.d, this.e, this.f, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                        this.c = recGoodsList;
                        this.d = remind;
                        this.e = needRecommendGoodsInfo;
                        this.f = onClickListener;
                    }

                    @Override // com.xunmeng.pinduoduo.social.common.view.q
                    public long getFastClickInterval() {
                        return com.xunmeng.pinduoduo.social.common.view.r.b(this);
                    }

                    @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
                    public void onClick(View view) {
                        com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
                    }
                });
                return;
            }
            al.a(getContext()).g(R.color.pdd_res_0x7f060086).c(R.color.pdd_res_0x7f060363).q(this.z);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.z, ImString.get(R.string.app_timeline_remind_goods_select_module_from_sender_done_btn_text));
            this.z.setTag(remind);
            this.z.setOnClickListener(onClickListener);
            return;
        }
        setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(List list, final Remind remind, final RecGoodsModuleInfo recGoodsModuleInfo, final View.OnClickListener onClickListener, View view) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075nF", "0");
        List j = a.b.h(list).n(k.f24667a).j();
        com.xunmeng.pinduoduo.timeline.remindlist.d.c.a(getContext(), remind.getRemindSn(), remind.getInteractionStorageType()).pageElSn(7613734).append("cat_id", recGoodsModuleInfo.getCatId3()).append("goods_count", com.xunmeng.pinduoduo.aop_defensor.l.u(j)).click().track();
        if (j.isEmpty()) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(getContext()).h(l.f24668a).f(m.b);
            return;
        }
        final String str = ImString.get(R.string.app_timeline_remind_rec_goods_init_popup_url);
        final JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            jSONObject.put("need_recommend_scid", com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getFromUser()).h(n.f24669a).j(com.pushsdk.a.d));
            a.b.h(j).m(o.f24670a).m(p.f24671a).l(d.b(jSONArray));
            jSONObject.put("goods_info_list", jSONArray);
            jSONObject.put("gender", com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getFromUser()).h(e.f24665a).j(0));
            jSONObject.put("cat_id", recGoodsModuleInfo.getCatId3());
            jSONObject.put("cat_name", recGoodsModuleInfo.getCatId3Name());
            jSONObject.put("cat_name_pinyin", recGoodsModuleInfo.getCatNamePinyin());
            jSONObject.put("type", recGoodsModuleInfo.getType());
            jSONObject.put("need_recommend_sn", recGoodsModuleInfo.getNeedRecommendSn());
            jSONObject.put("recommend_type", 3);
            jSONObject.put("rec_source", 1105);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getContext()).h(f.f24666a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, str, jSONObject, recGoodsModuleInfo, remind, onClickListener) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.view.g
            private final RemindRecGoodsView b;
            private final String c;
            private final JSONObject d;
            private final RecGoodsModuleInfo e;
            private final Remind f;
            private final View.OnClickListener g;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.r(this.c, this.d, this.e, this.f, this.g, (Activity) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = str;
                this.d = jSONObject;
                this.e = recGoodsModuleInfo;
                this.f = remind;
                this.g = onClickListener;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(RecGoodsModuleInfo recGoodsModuleInfo, Remind remind, View.OnClickListener onClickListener, JSONObject jSONObject) {
        if (jSONObject.optBoolean("success")) {
            recGoodsModuleInfo.setRecommendType(2);
            n(remind, onClickListener);
        }
    }

    public RemindRecGoodsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A();
    }

    private void A() {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.pdd_res_0x7f0c06df, (ViewGroup) this, true);
        this.w = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0919a1);
        this.x = inflate.findViewById(R.id.pdd_res_0x7f091e1c);
        this.y = (LinearLayout) inflate.findViewById(R.id.pdd_res_0x7f090e78);
        this.z = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0919f1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(View.OnClickListener onClickListener, Remind remind, RecGoodsModuleInfo recGoodsModuleInfo, final View view) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(onClickListener).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(view) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.view.j
            private final View b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                ((View.OnClickListener) obj).onClick(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = view;
            }
        });
        com.xunmeng.pinduoduo.timeline.remindlist.d.c.a(getContext(), remind.getRemindSn(), remind.getInteractionStorageType()).pageElSn(7613735).append("cat_id", recGoodsModuleInfo.getCatId3()).click().track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(String str, JSONObject jSONObject, final RecGoodsModuleInfo recGoodsModuleInfo, final Remind remind, final View.OnClickListener onClickListener, Activity activity) {
        bj.f(activity, str, "RemindRecGoodsView", jSONObject.toString(), false, false, ImString.get(R.string.app_timeline_remind_rec_goods_init_popup_name), null, new com.xunmeng.pinduoduo.popup.highlayer.a.a(this, recGoodsModuleInfo, remind, onClickListener) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.view.h
            private final RemindRecGoodsView b;
            private final RecGoodsModuleInfo c;
            private final Remind d;
            private final View.OnClickListener e;

            @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
            public void a(JSONObject jSONObject2) {
                this.b.s(this.c, this.d, this.e, jSONObject2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = recGoodsModuleInfo;
                this.d = remind;
                this.e = onClickListener;
            }
        });
    }
}
