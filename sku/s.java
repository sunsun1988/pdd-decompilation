package com.xunmeng.pinduoduo.sku;

import android.app.Activity;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class s extends RecyclerView.Adapter implements MessageReceiver {

    /* renamed from: a  reason: collision with root package name */
    public boolean f20985a;
    public String c;
    public int e;
    public String f;
    public int g;
    public SkuSection.SkuSizeRec h;
    private Activity o;
    private LayoutInflater p;
    private com.xunmeng.pinduoduo.sku.l.a q;
    private List<String> r;
    private q t;
    private String u;
    private boolean v;
    private final List<List<SkuItem>> s = new LinkedList();
    public long b = 1;
    public int d = 0;
    private int w = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ SkuItem m(List list) {
        return (SkuItem) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
    }

    private boolean y() {
        if (this.f20985a && this.b == 1) {
            return true;
        }
        return false;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.s);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (i == 0) {
            return 1;
        }
        return 0;
    }

    public void i(List<String> list, Map<String, List<SkuItem>> map) {
        this.r = list;
        this.s.clear();
        if (list != null && map != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                String str = (String) V.next();
                if (str != null) {
                    this.s.add((List) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str));
                }
            }
        }
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(SkuItem skuItem) {
        q qVar;
        if (skuItem != null && (qVar = this.t) != null) {
            qVar.c(skuItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(List list, View view) {
        com.xunmeng.pinduoduo.sku.n.c.b(this.o, list, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(View view) {
        com.xunmeng.pinduoduo.sku.n.k.J(this.o, this.h, this.q.aq(), this.q.ar(), this.q.as(), this.u, this.g, this.f, this.e);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        if ((viewHolder instanceof SimpleHolder) && viewHolder.getItemViewType() == 0) {
            x((SimpleHolder) viewHolder, i);
        } else if (viewHolder instanceof q) {
            List<SkuItem> list = null;
            if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.s)) {
                list = (List) com.xunmeng.pinduoduo.aop_defensor.l.y(this.s, i);
            }
            if (list != null) {
                q qVar = (q) viewHolder;
                boolean z2 = false;
                if (getItemCount() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.s) == 1 && y()) {
                    z2 = true;
                }
                qVar.a(list, z, z2);
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (this.p == null) {
            this.p = LayoutInflater.from(this.o);
        }
        if (i == 1) {
            q b = q.b(viewGroup, this.p, this.q);
            this.t = b;
            return b;
        }
        return new SimpleHolder(this.p.inflate(R.layout.pdd_res_0x7f0c0548, viewGroup, false));
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        String str;
        JSONObject jSONObject;
        SkuSection.SkuSizeRec skuSizeRec;
        SkuSection.RecInfo recInfo;
        String string;
        if (!TextUtils.equals(message0.name, this.u)) {
            return;
        }
        String optString = message0.payload.optString("size_specs_tip", com.pushsdk.a.d);
        int optInt = message0.payload.optInt("size_specs_tip_type", 0);
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        this.f = optString;
        com.xunmeng.pinduoduo.sku.n.k.F(this.q.aa(), optString);
        this.e = optInt;
        com.xunmeng.pinduoduo.sku.n.k.H(this.q.aa(), optInt);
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
                this.h = skuSizeRec;
                com.xunmeng.pinduoduo.sku.n.k.D(this.q.aa(), recInfo);
                str2 = string;
                str = str2;
            } catch (Exception e2) {
                e = e2;
                String str3 = str2;
                str2 = string;
                str = str3;
                Logger.e("SkuGraphicListAdapter", e);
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
            this.q.D_(str2, str);
        }
    }

    public s(Activity activity, com.xunmeng.pinduoduo.sku.l.a aVar) {
        this.o = activity;
        this.q = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean n(List list) {
        return !list.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void x(SimpleHolder simpleHolder, int i) {
        List list;
        String str;
        TagCloudLayout tagCloudLayout = (TagCloudLayout) simpleHolder.findById(R.id.pdd_res_0x7f091636);
        BaseAdapter adapter = tagCloudLayout.getAdapter();
        if (adapter == null) {
            adapter = new l(this.o, this.q);
            tagCloudLayout.setAdapter(adapter);
        }
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.s)) {
            list = (List) com.xunmeng.pinduoduo.aop_defensor.l.y(this.s, i);
        } else {
            list = null;
        }
        if (adapter instanceof l) {
            ((l) adapter).e(list);
        }
        ViewStub viewStub = (ViewStub) simpleHolder.findById(R.id.pdd_res_0x7f091eba);
        SkuItem skuItem = (SkuItem) com.xunmeng.pinduoduo.arch.foundation.b.f.c(list).g(t.f20987a).h(u.f20988a).j(null);
        if (viewStub.getParent() != null) {
            viewStub.setLayoutResource(R.layout.pdd_res_0x7f0c07f3);
            viewStub.inflate();
        }
        if (skuItem != null) {
            if (i == this.w) {
                if (this.o != null && this.d == 1 && (str = this.f) != null && !TextUtils.isEmpty(str)) {
                    simpleHolder.setVisibility(R.id.pdd_res_0x7f0904c8, 0);
                    simpleHolder.setVisibility(R.id.pdd_res_0x7f091b8b, 8);
                    simpleHolder.setVisibility(R.id.pdd_res_0x7f090c12, 8);
                    simpleHolder.setText(R.id.pdd_res_0x7f091b8c, this.f);
                    this.u = "GoodsSkuChangeUserSizeNotification_" + TimeStamp.getRealLocalTime();
                    simpleHolder.setOnClickListener(R.id.pdd_res_0x7f090f6c, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.sku.v

                        /* renamed from: a  reason: collision with root package name */
                        private final s f20989a;

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            this.f20989a.l(view);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f20989a = this;
                        }
                    });
                    MessageCenter.getInstance().register(this, this.u);
                    EventTrackSafetyUtils.with(this.o).appendSafely("size_recommend", this.e + "：" + this.f).appendSafely("goods_id", this.q.aq()).pageElSn(6280945).impr().track();
                } else if (!TextUtils.isEmpty(this.c)) {
                    simpleHolder.setVisibility(R.id.pdd_res_0x7f0904c8, 4);
                    simpleHolder.setVisibility(R.id.pdd_res_0x7f091b8b, 0);
                    simpleHolder.setVisibility(R.id.pdd_res_0x7f090c12, 0);
                    if (com.xunmeng.pinduoduo.sku.n.c.m()) {
                        com.xunmeng.pinduoduo.sku.n.c.l((TextView) simpleHolder.itemView.findViewById(R.id.pdd_res_0x7f091b8b), 15.0f);
                    }
                    final ArrayList arrayList = new ArrayList(1);
                    arrayList.add(this.c);
                    simpleHolder.setOnClickListener(R.id.pdd_res_0x7f090f6c, new View.OnClickListener(this, arrayList) { // from class: com.xunmeng.pinduoduo.sku.w

                        /* renamed from: a  reason: collision with root package name */
                        private final s f21003a;
                        private final List b;

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            this.f21003a.k(this.b, view);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f21003a = this;
                            this.b = arrayList;
                        }
                    });
                    if (!this.v) {
                        EventTrackSafetyUtils.with(this.o).pageElSn(648235).impr().track();
                        this.v = true;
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
}
