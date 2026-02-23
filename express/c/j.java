package com.xunmeng.pinduoduo.express.c;

import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.android_ui.dialog.DialogHelper;
import com.xunmeng.android_ui.dialog.IDialog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.express.entry.NewShipping;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.safe.view.SafeDrawTextView;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j extends RecyclerView.ViewHolder implements PDDRecyclerView.IRecycleHolder {
    private TextView e;
    private ImageView f;
    private View g;
    private SafeDrawTextView h;
    private SafeDrawTextView i;
    private String j;
    private String k;
    private boolean l;
    private com.xunmeng.pinduoduo.express.a.b m;
    private TextView n;
    private ConstraintLayout o;
    private IconSVGView p;
    private LinearLayout q;
    private TextView r;
    private ImageView s;

    private void u(final com.xunmeng.pinduoduo.express.interfaces.c cVar, final com.xunmeng.pinduoduo.express.a.b bVar, final NewShipping newShipping, final String str) {
        int i;
        float f;
        NewShipping.a aVar = newShipping.deliveryAppointmentEntry;
        LinearLayout linearLayout = this.q;
        if (linearLayout != null && this.r != null && this.s != null && aVar != null) {
            int i2 = 0;
            linearLayout.setVisibility(0);
            final boolean z = true;
            if (aVar.f14794a != 1) {
                z = false;
            }
            EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(cVar.getContext());
            if (z) {
                i = 8679268;
            } else {
                i = 8679269;
            }
            with.pageElSn(i).impr().track();
            ImageView imageView = this.s;
            if (!z) {
                i2 = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, i2);
            if (aVar.e != null && z) {
                ViewGroup.LayoutParams layoutParams = this.s.getLayoutParams();
                layoutParams.height = ScreenUtil.dip2px(aVar.e.c);
                layoutParams.width = ScreenUtil.dip2px(aVar.e.b);
                this.s.setLayoutParams(layoutParams);
                GlideUtils.with(this.itemView.getContext()).load(aVar.e.f14796a).into(this.s);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.r, aVar.b);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.r.getLayoutParams();
            if (z) {
                f = 2.0f;
            } else {
                f = 0.0f;
            }
            layoutParams2.leftMargin = ScreenUtil.dip2px(f);
            this.r.setLayoutParams(layoutParams2);
            final String str2 = aVar.c;
            final NewShipping.f fVar = aVar.d;
            this.q.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.express.c.j.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    int i3;
                    NewShipping.f fVar2;
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073kx", "0");
                    EventTrackSafetyUtils.Builder with2 = EventTrackSafetyUtils.with(cVar.getContext());
                    if (z) {
                        i3 = 8679268;
                    } else {
                        i3 = 8679269;
                    }
                    with2.pageElSn(i3).click().track();
                    if (z && (fVar2 = fVar) != null) {
                        boolean z2 = fVar2.b;
                        EventTrackSafetyUtils.with(cVar.getContext()).pageElSn(8679270).impr().track();
                        if (z2) {
                            EventTrackSafetyUtils.with(cVar.getContext()).pageElSn(8679271).impr().track();
                            DialogHelper.showContentWithBottomTwoBtnCloseBtn(cVar.getActivity(), fVar.f14799a, true, ImString.getString((int) R.string.app_express_change_it), new IDialog.OnClickListener() { // from class: com.xunmeng.pinduoduo.express.c.j.3.1
                                @Override // com.xunmeng.android_ui.dialog.IDialog.OnClickListener
                                public void onClick(IDialog iDialog, View view2) {
                                    EventTrackSafetyUtils.with(cVar.getContext()).pageElSn(8679271).click().track();
                                    j.this.b(str2, bVar, newShipping, cVar, str);
                                }
                            }, ImString.getString((int) R.string.app_express_get_it), new IDialog.OnClickListener() { // from class: com.xunmeng.pinduoduo.express.c.j.3.2
                                @Override // com.xunmeng.android_ui.dialog.IDialog.OnClickListener
                                public void onClick(IDialog iDialog, View view2) {
                                    EventTrackSafetyUtils.with(cVar.getContext()).pageElSn(8679270).click().track();
                                }
                            }, null, null);
                            return;
                        }
                        AlertDialogHelper.build(j.this.itemView.getContext()).content(fVar.f14799a).showCloseBtn(true).onConfirm(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.express.c.j.3.3
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view2) {
                                EventTrackSafetyUtils.with(cVar.getContext()).pageElSn(8679270).click().track();
                            }
                        }).confirm(ImString.getString((int) R.string.app_express_get_it)).show();
                        return;
                    }
                    j.this.b(str2, bVar, newShipping, cVar, str);
                }
            });
        }
    }

    public void a(final com.xunmeng.pinduoduo.express.interfaces.c cVar, final NewShipping newShipping, String str, boolean z, com.xunmeng.pinduoduo.express.a.b bVar, String str2) {
        TextView textView;
        boolean z2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        int i;
        float f;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        if (newShipping != null && (com.xunmeng.pinduoduo.express.util.c.d(newShipping.shippingStatus) || !newShipping.displayShipNo())) {
            com.xunmeng.pinduoduo.express.util.f.b(this.itemView, false);
            return;
        }
        String str3 = null;
        if (newShipping != null) {
            ImageView imageView = this.f;
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.express.c.j.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        String goodsImgJumpUrl = newShipping.getGoodsImgJumpUrl();
                        if (!TextUtils.isEmpty(goodsImgJumpUrl)) {
                            RouterService.getInstance().go(j.this.itemView.getContext(), goodsImgJumpUrl, null);
                        }
                    }
                });
            }
            String packageInfo = newShipping.getPackageInfo();
            IconSVGView iconSVGView = this.p;
            if (iconSVGView != null) {
                iconSVGView.setVisibility(8);
            }
            if (newShipping.deliveryAppointmentEntry != null && com.xunmeng.pinduoduo.express.util.a.z()) {
                u(cVar, bVar, newShipping, str2);
                z2 = true;
            } else {
                LinearLayout linearLayout = this.q;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                z2 = false;
            }
            if (TextUtils.isEmpty(packageInfo) && !z2) {
                TextView textView2 = this.n;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                }
                TextView textView3 = this.e;
                if (textView3 != null) {
                    layoutParams3 = textView3.getLayoutParams();
                } else {
                    layoutParams3 = null;
                }
                if (layoutParams3 instanceof ConstraintLayout.LayoutParams) {
                    ConstraintLayout.LayoutParams layoutParams5 = (ConstraintLayout.LayoutParams) layoutParams3;
                    layoutParams5.bottomToBottom = 0;
                    layoutParams5.topToTop = 0;
                    layoutParams5.topMargin = 0;
                }
                ConstraintLayout constraintLayout = this.o;
                if (constraintLayout != null) {
                    layoutParams4 = constraintLayout.getLayoutParams();
                } else {
                    layoutParams4 = null;
                }
                if (layoutParams4 instanceof LinearLayout.LayoutParams) {
                    ((LinearLayout.LayoutParams) layoutParams4).height = com.xunmeng.pinduoduo.express.d.a.D;
                }
            } else if (!TextUtils.isEmpty(packageInfo)) {
                TextView textView4 = this.n;
                if (textView4 != null) {
                    textView4.setTextSize(1, 13.0f);
                }
                this.n.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, packageInfo);
                TextView textView5 = this.e;
                if (textView5 != null) {
                    layoutParams = textView5.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                    ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams;
                    layoutParams6.topToTop = R.id.pdd_res_0x7f090523;
                    layoutParams6.bottomToBottom = -1;
                    layoutParams6.topMargin = com.xunmeng.pinduoduo.express.d.a.f;
                }
                ConstraintLayout constraintLayout2 = this.o;
                if (constraintLayout2 == null) {
                    layoutParams2 = null;
                } else {
                    layoutParams2 = constraintLayout2.getLayoutParams();
                }
                if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                    LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) layoutParams2;
                    if (z2) {
                        f = 84.0f;
                    } else {
                        f = 62.0f;
                    }
                    layoutParams7.height = ScreenUtil.dip2px(f);
                }
                this.n.setTextSize(1, 15.0f);
                final String packageInfoJumpUrl = newShipping.getPackageInfoJumpUrl();
                if (TextUtils.isEmpty(packageInfoJumpUrl)) {
                    this.n.setTextColor(-10987173);
                } else {
                    this.n.setTextColor(-14306029);
                    String l = com.xunmeng.pinduoduo.aop_defensor.l.l(com.xunmeng.pinduoduo.express.util.j.b("[^0-9]").matcher(packageInfo != null ? packageInfo : com.pushsdk.a.d).replaceAll(com.pushsdk.a.d));
                    if (!TextUtils.isEmpty(l)) {
                        if (packageInfo != null) {
                            i = packageInfo.indexOf(l);
                        } else {
                            i = 0;
                        }
                        int m = com.xunmeng.pinduoduo.aop_defensor.l.m(l) + i;
                        StringBuilder sb = new StringBuilder();
                        if (packageInfo != null) {
                            sb.append(com.xunmeng.pinduoduo.aop_defensor.i.b(packageInfo, 0, i));
                        }
                        sb.append(' ');
                        sb.append(l);
                        sb.append(' ');
                        if (packageInfo != null) {
                            sb.append(com.xunmeng.pinduoduo.aop_defensor.i.b(packageInfo, m, com.xunmeng.pinduoduo.aop_defensor.l.m(packageInfo)));
                        }
                        SpannableString spannableString = new SpannableString(sb);
                        spannableString.setSpan(new StyleSpan(1), i + 1, m + 1, 18);
                        com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, spannableString);
                    }
                    this.p.setVisibility(0);
                    this.n.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.express.c.j.2
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            if (!com.xunmeng.pinduoduo.util.aa.a()) {
                                String str4 = packageInfoJumpUrl;
                                if (str4 != null) {
                                    cVar.u(str4);
                                }
                                EventTrackSafetyUtils.with(cVar.getContext()).pageElSn(6013186).click().track();
                            }
                        }
                    });
                }
            }
        }
        com.xunmeng.pinduoduo.express.util.f.b(this.itemView, true);
        this.m = bVar;
        if (newShipping != null && !TextUtils.isEmpty(newShipping.trackingNumber) && (textView = this.e) != null) {
            textView.setVisibility(0);
            this.e.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.express.c.k

                /* renamed from: a  reason: collision with root package name */
                private final j f14759a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f14759a.d(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14759a = this;
                }
            });
        } else {
            TextView textView6 = this.e;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
        }
        if (TextUtils.isEmpty(str)) {
            if (newShipping != null) {
                String shippingCompanyImgUrl = newShipping.getShippingCompanyImgUrl();
                if (!TextUtils.isEmpty(shippingCompanyImgUrl)) {
                    View view = this.g;
                    if (view != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
                    }
                    GlideUtils.with(this.f.getContext()).load(shippingCompanyImgUrl).reportEmptyUrlStack(false).placeHolder(R.drawable.pdd_res_0x7f0700d2).error(R.drawable.pdd_res_0x7f0700d2).build().into(this.f);
                }
            }
        } else {
            View view2 = this.g;
            if (view2 != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view2, 0);
            }
            ImageView imageView2 = this.f;
            if (imageView2 != null) {
                GlideUtils.with(imageView2.getContext()).load(str).reportEmptyUrlStack(false).placeHolder(R.drawable.pdd_res_0x7f0700d2).error(R.drawable.pdd_res_0x7f0700d2).build().into(this.f);
            }
        }
        if (z) {
            t(newShipping);
        } else if (newShipping != null) {
            float f2 = 0.0f;
            if (!TextUtils.isEmpty(newShipping.shippingName)) {
                SafeDrawTextView safeDrawTextView = this.h;
                if (safeDrawTextView != null) {
                    f2 = safeDrawTextView.getPaint().measureText(newShipping.shippingName);
                    Logger.logI("ExpressInfoHolderNew", "shipping.shippingName:" + newShipping.shippingName + " serviceWidth: " + f2, "0");
                    this.h.setWidth((int) f2);
                    this.h.setTextSafe(newShipping.shippingName, com.xunmeng.pinduoduo.express.d.a.p, false);
                    this.h.setVisibility(0);
                }
            } else {
                SafeDrawTextView safeDrawTextView2 = this.h;
                if (safeDrawTextView2 != null) {
                    safeDrawTextView2.setVisibility(8);
                }
            }
            if (!TextUtils.isEmpty(newShipping.trackingNumber)) {
                String str4 = newShipping.trackingNumber;
                this.k = str4;
                if (str4 != null) {
                    str3 = v(str4, f2);
                }
                SafeDrawTextView safeDrawTextView3 = this.i;
                if (safeDrawTextView3 != null) {
                    safeDrawTextView3.setWidth((int) safeDrawTextView3.getPaint().measureText(str3));
                    this.i.setTextSafe(str3, com.xunmeng.pinduoduo.express.d.a.p, false);
                    this.i.setVisibility(0);
                }
                TextView textView7 = this.e;
                if (textView7 != null) {
                    textView7.setVisibility(0);
                    return;
                }
                return;
            }
            SafeDrawTextView safeDrawTextView4 = this.i;
            if (safeDrawTextView4 != null) {
                safeDrawTextView4.setVisibility(8);
            }
            TextView textView8 = this.e;
            if (textView8 != null) {
                textView8.setVisibility(8);
            }
        }
    }

    private String v(String str, float f) {
        boolean z;
        String str2 = this.j + str;
        int displayWidth = ScreenUtil.getDisplayWidth(this.itemView.getContext()) - ScreenUtil.dip2px(108);
        int i = displayWidth - ((int) f);
        SafeDrawTextView safeDrawTextView = this.i;
        if (safeDrawTextView != null) {
            if (safeDrawTextView.getPaint().measureText(str2) >= i) {
                z = true;
            } else {
                z = false;
            }
            this.l = z;
        }
        Logger.logI("ExpressInfoHolderNew", "width: " + displayWidth + " maxWidth: " + i + " ship string: " + com.xunmeng.pinduoduo.express.util.k.a(str2, this.i, i, 4), "0");
        return com.xunmeng.pinduoduo.express.util.k.a(str2, this.i, i, 4);
    }

    public void b(String str, final com.xunmeng.pinduoduo.express.a.b bVar, NewShipping newShipping, com.xunmeng.pinduoduo.express.interfaces.c cVar, String str2) {
        if (str != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("trackingNumber", newShipping.trackingNumber);
                jSONObject.put("shippingId", newShipping.shippingId);
                jSONObject.put("orderSn", str2);
                com.xunmeng.pinduoduo.express.util.d.d(this.itemView.getContext(), str, jSONObject.toString(), "set_pick_up_method", "set_pick_up_method", false, new com.xunmeng.pinduoduo.popup.highlayer.a.a() { // from class: com.xunmeng.pinduoduo.express.c.j.4
                    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
                    public void a(JSONObject jSONObject2) {
                        JSONObject optJSONObject;
                        NewShipping.a aVar;
                        Logger.logI("ExpressInfoHolderNew", "showChangeHighLayer result:" + jSONObject2, "0");
                        if (jSONObject2 != null && (optJSONObject = jSONObject2.optJSONObject("delivery_appointment_entry")) != null && (aVar = (NewShipping.a) JSONFormatUtils.fromJson(optJSONObject, NewShipping.a.class)) != null && !TextUtils.isEmpty(aVar.b)) {
                            bVar.P(aVar);
                        }
                    }
                });
            } catch (Exception e) {
                Logger.logI("ExpressInfoHolderNew", "showChangeHighLayer Exception: " + e, "0");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(View view) {
        com.xunmeng.pinduoduo.express.a.b bVar = this.m;
        if (bVar != null) {
            bVar.F(this.l);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView.IRecycleHolder
    public void onRecycle() {
        ImageView imageView = this.f;
        if (imageView != null) {
            GlideUtils.clear(imageView);
            this.f.setImageDrawable(null);
        }
    }

    public j(View view) {
        super(view);
        this.l = false;
        this.f = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c06);
        this.g = view.findViewById(R.id.pdd_res_0x7f091415);
        this.h = (SafeDrawTextView) view.findViewById(R.id.pdd_res_0x7f091b58);
        this.i = (SafeDrawTextView) view.findViewById(R.id.pdd_res_0x7f091b57);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f0917f2);
        this.j = ImString.get(R.string.app_express_shipping_num_desc_ab_new);
        this.n = (TextView) view.findViewById(R.id.pdd_res_0x7f091a1d);
        this.o = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090523);
        this.p = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f0900be);
        this.q = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f12);
        this.r = (TextView) view.findViewById(R.id.pdd_res_0x7f091a53);
        this.s = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b90);
    }

    private void t(NewShipping newShipping) {
        String str;
        String str2;
        String str3;
        float f = 0.0f;
        if (newShipping != null) {
            if (newShipping.shippingName == null) {
                str = ImString.get(R.string.express_trace_label_noshippingname);
            } else {
                str = newShipping.shippingName;
            }
            SafeDrawTextView safeDrawTextView = this.h;
            if (safeDrawTextView != null) {
                f = safeDrawTextView.getPaint().measureText(str);
                Logger.logI("ExpressInfoHolderNew", "bindIsSpl shippingName: " + str + " serviceWidth: " + f, "0");
            }
            if (TextUtils.isEmpty(newShipping.trackingNumber)) {
                str3 = ImString.get(R.string.express_trace_label_noshippingcode);
            } else {
                str3 = newShipping.trackingNumber;
            }
            this.k = str3;
            if (str3 == null) {
                str3 = com.pushsdk.a.d;
            }
            str2 = v(str3, f);
        } else {
            str = ImString.get(R.string.express_trace_label_noshippingname);
            str2 = ImString.get(R.string.express_trace_label_noshippingcode);
        }
        SafeDrawTextView safeDrawTextView2 = this.h;
        if (safeDrawTextView2 != null) {
            safeDrawTextView2.setWidth((int) f);
            this.h.setTextSafe(str, com.xunmeng.pinduoduo.express.d.a.p, false);
            this.h.setVisibility(0);
            SafeDrawTextView safeDrawTextView3 = this.i;
            if (safeDrawTextView3 != null) {
                safeDrawTextView3.setWidth((int) safeDrawTextView3.getPaint().measureText(str2));
                this.i.setTextSafe(str2, com.xunmeng.pinduoduo.express.d.a.p, false);
                this.i.setVisibility(0);
            }
        }
    }

    public void c(boolean z, boolean z2, boolean z3) {
        if (z3 && com.xunmeng.pinduoduo.express.util.a.k()) {
            this.itemView.setBackgroundResource(R.drawable.pdd_res_0x7f0701ef);
        } else if (z2) {
            this.itemView.setBackgroundResource(R.drawable.pdd_res_0x7f0701f0);
        } else if (z) {
            this.itemView.setBackgroundResource(R.drawable.pdd_res_0x7f0701ee);
        } else {
            this.itemView.setBackgroundResource(R.drawable.pdd_res_0x7f0701ef);
        }
    }
}
