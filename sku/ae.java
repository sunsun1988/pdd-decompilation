package com.xunmeng.pinduoduo.sku;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.goods.entity.SkuSection;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ae extends com.xunmeng.pinduoduo.b.d<String> implements MessageReceiver {
    private final int A;
    public String f;
    public int g;
    public int h;
    public String i;
    public int j;
    public SkuSection.SkuSizeRec k;
    public boolean l;
    public long m;
    private com.xunmeng.pinduoduo.sku.l.a u;
    private Activity v;
    private List<l> w;
    private Map<String, List<SkuItem>> x;
    private String y;
    private boolean z;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ SkuItem s(List list) {
        return (SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
    }

    private boolean B() {
        if (this.l && this.m == 1) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        String str;
        JSONObject jSONObject;
        SkuSection.SkuSizeRec skuSizeRec;
        SkuSection.RecInfo recInfo;
        String string;
        if (!TextUtils.equals(message0.name, this.y)) {
            return;
        }
        String optString = message0.payload.optString("size_specs_tip", com.pushsdk.a.d);
        int optInt = message0.payload.optInt("size_specs_tip_type", 0);
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        this.i = optString;
        com.xunmeng.pinduoduo.sku.n.k.F(this.u.aa(), optString);
        this.h = optInt;
        com.xunmeng.pinduoduo.sku.n.k.H(this.u.aa(), optInt);
        JSONObject optJSONObject = message0.payload.optJSONObject("sku_size_rec");
        String str2 = null;
        if (optJSONObject != null) {
            try {
                jSONObject = optJSONObject.getJSONObject("rec_info");
                skuSizeRec = new SkuSection.SkuSizeRec();
                recInfo = new SkuSection.RecInfo();
                skuSizeRec.setUserIdentity(optJSONObject.optInt("user_identity"));
                skuSizeRec.setRecInfo(recInfo);
                recInfo.setUserH(jSONObject.getString("user_h"));
                recInfo.setUserW(jSONObject.getString("user_w"));
                recInfo.setRecSize(jSONObject.getString("rec_size"));
                string = jSONObject.getString("spec_key");
            } catch (Exception e) {
                e = e;
                str = null;
            }
            try {
                recInfo.setSpecKey(string);
                str2 = jSONObject.getString("spec_value");
                recInfo.setSpecKey(str2);
                this.k = skuSizeRec;
                com.xunmeng.pinduoduo.sku.n.k.D(this.u.aa(), recInfo);
                str2 = string;
                str = str2;
            } catch (Exception e2) {
                e = e2;
                String str3 = str2;
                str2 = string;
                str = str3;
                Logger.e("SkuNormalListAdapter", e);
                notifyDataSetChanged();
                if (str2 == null) {
                    return;
                }
                return;
            }
        } else {
            str = null;
        }
        notifyDataSetChanged();
        if (str2 == null && str != null && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            this.u.D_(str2, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(List list, View view) {
        com.xunmeng.pinduoduo.sku.n.c.b(this.v, list, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(View view) {
        com.xunmeng.pinduoduo.sku.n.k.J(this.v, this.k, this.u.aq(), this.u.ar(), this.u.as(), this.y, this.j, this.i, this.h);
    }

    public ae(int i, Activity activity, com.xunmeng.pinduoduo.sku.l.a aVar) {
        super(i);
        this.g = 0;
        this.m = 1L;
        this.A = 1;
        this.v = activity;
        this.u = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean t(List list) {
        return !list.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.xunmeng.pinduoduo.b.d
    /* renamed from: n */
    public void c(SimpleHolder<String> simpleHolder, String str, int i) {
        List list;
        String str2;
        boolean z;
        List<l> list2;
        TagCloudLayout tagCloudLayout = (TagCloudLayout) simpleHolder.findById(R.id.pdd_res_0x7f091636);
        BaseAdapter adapter = tagCloudLayout.getAdapter();
        if (adapter == null && (list2 = this.w) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list2) > i && (adapter = (BaseAdapter) com.xunmeng.pinduoduo.aop_defensor.l.y(this.w, i)) != null) {
            tagCloudLayout.setAdapter(adapter);
        }
        Map<String, List<SkuItem>> map = this.x;
        if (map != null) {
            list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str);
        } else {
            list = null;
        }
        if (adapter instanceof l) {
            l lVar = (l) adapter;
            if (getItemCount() == 1 && B()) {
                z = true;
            } else {
                z = false;
            }
            lVar.d = z;
            lVar.e(list);
        }
        ViewStub viewStub = (ViewStub) simpleHolder.findById(R.id.pdd_res_0x7f091eba);
        SkuItem skuItem = (SkuItem) com.xunmeng.pinduoduo.arch.foundation.b.f.c(list).g(af.f20853a).h(ag.f20854a).j(null);
        if (viewStub.getParent() != null) {
            viewStub.setLayoutResource(R.layout.pdd_res_0x7f0c07f3);
            viewStub.inflate();
        }
        if (skuItem != null) {
            if (i == 1) {
                if (this.v != null && this.g == 1 && (str2 = this.i) != null && !TextUtils.isEmpty(str2)) {
                    simpleHolder.setVisibility(R.id.pdd_res_0x7f0904c8, 0);
                    simpleHolder.setVisibility(R.id.pdd_res_0x7f091b8b, 8);
                    simpleHolder.setVisibility(R.id.pdd_res_0x7f090c12, 8);
                    simpleHolder.setText(R.id.pdd_res_0x7f091b8c, this.i);
                    this.y = "GoodsSkuChangeUserSizeNotification_" + TimeStamp.getRealLocalTime();
                    simpleHolder.setOnClickListener(R.id.pdd_res_0x7f090f6c, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.sku.ah

                        /* renamed from: a  reason: collision with root package name */
                        private final ae f20855a;

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            this.f20855a.r(view);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f20855a = this;
                        }
                    });
                    MessageCenter.getInstance().register(this, this.y);
                    EventTrackSafetyUtils.with(this.v).appendSafely("size_recommend", this.h + "：" + this.i).appendSafely("goods_id", this.u.aq()).pageElSn(6280945).impr().track();
                } else if (!TextUtils.isEmpty(this.f)) {
                    simpleHolder.setVisibility(R.id.pdd_res_0x7f0904c8, 4);
                    simpleHolder.setVisibility(R.id.pdd_res_0x7f091b8b, 0);
                    simpleHolder.setVisibility(R.id.pdd_res_0x7f090c12, 0);
                    final ArrayList arrayList = new ArrayList(1);
                    arrayList.add(this.f);
                    simpleHolder.setOnClickListener(R.id.pdd_res_0x7f090f6c, new View.OnClickListener(this, arrayList) { // from class: com.xunmeng.pinduoduo.sku.ai

                        /* renamed from: a  reason: collision with root package name */
                        private final ae f20856a;
                        private final List b;

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            this.f20856a.q(this.b, view);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f20856a = this;
                            this.b = arrayList;
                        }
                    });
                    if (!this.z) {
                        EventTrackSafetyUtils.with(this.v).pageElSn(648235).impr().track();
                        this.z = true;
                    }
                    if (com.xunmeng.pinduoduo.sku.n.c.m()) {
                        com.xunmeng.pinduoduo.sku.n.c.l((TextView) simpleHolder.itemView.findViewById(R.id.pdd_res_0x7f091b8b), 15.0f);
                    }
                } else {
                    simpleHolder.setVisibility(R.id.pdd_res_0x7f091b8b, 8);
                    simpleHolder.setVisibility(R.id.pdd_res_0x7f090c12, 8);
                    simpleHolder.setVisibility(R.id.pdd_res_0x7f0904c8, 8);
                    simpleHolder.setOnClickListener(R.id.pdd_res_0x7f090f6c, null);
                }
            } else {
                simpleHolder.setVisibility(R.id.pdd_res_0x7f091b8b, 8);
                simpleHolder.setVisibility(R.id.pdd_res_0x7f090c12, 8);
                simpleHolder.setVisibility(R.id.pdd_res_0x7f0904c8, 8);
                simpleHolder.setOnClickListener(R.id.pdd_res_0x7f090f6c, null);
            }
            simpleHolder.setText(R.id.pdd_res_0x7f091562, skuItem.key);
            if (com.xunmeng.pinduoduo.sku.n.c.m()) {
                com.xunmeng.pinduoduo.sku.n.c.l((TextView) simpleHolder.itemView.findViewById(R.id.pdd_res_0x7f091562), 18.0f);
            }
        }
    }

    public void o(List<l> list) {
        this.w = list;
    }

    public void p(Map<String, List<SkuItem>> map) {
        this.x = map;
    }
}
