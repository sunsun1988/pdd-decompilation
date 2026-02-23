package com.xunmeng.pinduoduo.mall.holder.c;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.mall.c.ac;
import com.xunmeng.pinduoduo.mall.c.af;
import com.xunmeng.pinduoduo.mall.c.g;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import com.xunmeng.pinduoduo.mall.entity.ai;
import com.xunmeng.pinduoduo.mall.entity.z;
import com.xunmeng.pinduoduo.mall.holder.dh;
import com.xunmeng.pinduoduo.mall.n.e;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends dh implements View.OnClickListener {
    private final TextView h;
    private final TextView i;
    private final LinearLayout j;
    private final View k;
    private String l;
    private MallCombinationInfo m;
    private boolean n;

    public static a a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new a(layoutInflater.inflate(R.layout.pdd_res_0x7f0c030b, viewGroup, false));
    }

    public void b(MallCombinationInfo mallCombinationInfo, String str) {
        int i;
        List<ai.a> list;
        String str2;
        this.l = str;
        this.m = mallCombinationInfo;
        if (mallCombinationInfo != null && mallCombinationInfo.serviceLabelCellInfo != null) {
            NewEventTrackerUtils.with(this.itemView.getContext()).pageElSn(7452865).impr().track();
            String str3 = mallCombinationInfo.serviceLabelCellInfo.cellTitle;
            if (this.h != null && !TextUtils.isEmpty(str3)) {
                l.O(this.h, str3);
                TextView textView = this.h;
                if (this.n) {
                    str2 = "#99ffffff";
                } else {
                    str2 = "#9c9c9c";
                }
                textView.setTextColor(ac.b(str2));
            }
            if (this.i != null) {
                if (this.n) {
                    list = mallCombinationInfo.serviceLabelCellInfo.promotionCellList;
                } else {
                    list = mallCombinationInfo.serviceLabelCellInfo.normalCellList;
                }
                if (list != null) {
                    l.O(this.i, e.b(this.i, list, c.f17692a, d.f17693a));
                }
            }
            if (this.n) {
                i = 0;
            } else {
                i = -1;
            }
            LinearLayout linearLayout = this.j;
            if (linearLayout != null) {
                linearLayout.setBackgroundColor(i);
            }
        }
        this.itemView.setOnClickListener(this);
    }

    public void c() {
        View view = this.k;
        if (view != null) {
            l.T(view, 8);
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.holder.bb
    public void d(boolean z) {
        int i;
        this.n = z;
        View view = this.k;
        if (view != null) {
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            l.T(view, i);
        }
        b(this.m, this.l);
    }

    private a(View view) {
        super(view);
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f09060b);
        this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f09161d);
        this.j = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090607);
        this.k = view.findViewById(R.id.pdd_res_0x7f09150a);
        view.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.mall.holder.c.b

            /* renamed from: a  reason: collision with root package name */
            private final a f17691a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f17691a.g(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17691a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean g(View view, MotionEvent motionEvent) {
        int i;
        int i2;
        if (motionEvent.getAction() != 0) {
            if (this.n) {
                i2 = 0;
            } else {
                i2 = -1;
            }
            LinearLayout linearLayout = this.j;
            if (linearLayout != null) {
                linearLayout.setBackgroundColor(i2);
            }
        } else {
            LinearLayout linearLayout2 = this.j;
            if (linearLayout2 != null) {
                if (this.n) {
                    i = af.i;
                } else {
                    i = af.h;
                }
                linearLayout2.setBackgroundColor(i);
            }
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!aa.a() && !TextUtils.isEmpty(this.l)) {
            com.xunmeng.pinduoduo.mall.l.b.Q(this.l, new g(this.itemView.getContext()), new CMTCallback<z>() { // from class: com.xunmeng.pinduoduo.mall.holder.c.a.1
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: b */
                public void onResponseSuccess(int i, z zVar) {
                    Context context = a.this.itemView.getContext();
                    if ((context instanceof Activity) && zVar != null) {
                        NewEventTrackerUtils.with(a.this.itemView.getContext()).pageElSn(7452865).click().track();
                        com.xunmeng.pinduoduo.mall.g.a.b(context, "mall_service_label", zVar.f17621a, zVar.b);
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    super.onResponseError(i, httpError);
                    ToastUtil.showCustomToast(ImString.get(R.string.app_mall_browse_red_packet_net_error_toast));
                }
            });
        }
    }
}
