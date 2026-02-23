package com.xunmeng.pinduoduo.express.a;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.support.v4.app.FragmentActivity;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.dialog.DialogHelper;
import com.xunmeng.android_ui.dialog.IDialog;
import com.xunmeng.android_ui.smart_list.SmartListDelegateAdapter;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.nestviewpager.NewNestedChildRecyclerViewHolder;
import com.xunmeng.android_ui.smart_list.interfacecs.IDataLoaderStateListener;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.VideoShootType;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.widget.LoadingHeader;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.express.c.aa;
import com.xunmeng.pinduoduo.express.c.h;
import com.xunmeng.pinduoduo.express.c.j;
import com.xunmeng.pinduoduo.express.c.l;
import com.xunmeng.pinduoduo.express.c.o;
import com.xunmeng.pinduoduo.express.c.p;
import com.xunmeng.pinduoduo.express.c.r;
import com.xunmeng.pinduoduo.express.c.s;
import com.xunmeng.pinduoduo.express.c.t;
import com.xunmeng.pinduoduo.express.c.u;
import com.xunmeng.pinduoduo.express.c.v;
import com.xunmeng.pinduoduo.express.c.y;
import com.xunmeng.pinduoduo.express.c.z;
import com.xunmeng.pinduoduo.express.e.i;
import com.xunmeng.pinduoduo.express.e.k;
import com.xunmeng.pinduoduo.express.e.m;
import com.xunmeng.pinduoduo.express.e.n;
import com.xunmeng.pinduoduo.express.entry.CabinetInfo;
import com.xunmeng.pinduoduo.express.entry.ExpressServiceResponse;
import com.xunmeng.pinduoduo.express.entry.MarketEntity;
import com.xunmeng.pinduoduo.express.entry.NewShipping;
import com.xunmeng.pinduoduo.express.entry.NewTrace;
import com.xunmeng.pinduoduo.express.entry.SubscribeResponse;
import com.xunmeng.pinduoduo.express.interfaces.e;
import com.xunmeng.pinduoduo.express.interfaces.f;
import com.xunmeng.pinduoduo.express.interfaces.g;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends BaseLoadingListAdapter implements com.xunmeng.pinduoduo.express.interfaces.b, e, f, g, ITrack {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f14708a;
    private boolean S;
    private RecyclerView T;
    private LayoutInflater U;
    private CabinetInfo ab;
    private CabinetInfo.ScanCodeInfo ac;
    private String ad;
    private boolean ae;
    private boolean ah;
    private RecyclerView.ViewHolder ak;
    private Runnable am;
    private View.OnClickListener an;
    private Object ao;
    public final boolean b;
    public com.xunmeng.pinduoduo.express.d.c c;
    public NewShipping d;
    public String e;
    public WeakReference<com.xunmeng.pinduoduo.express.interfaces.c> g;
    public String i;
    public boolean j;
    public String k;
    public int l;
    public String m;
    public SmartListDelegateAdapter n;
    public boolean p;
    public RecyclerView.ViewHolder q;
    public boolean r;
    private List<NewTrace> V = new ArrayList();
    private List<NewTrace> W = new ArrayList();
    private int X = 2;
    private boolean Y = true;
    private boolean Z = false;
    private List<MarketEntity> aa = new ArrayList();
    public boolean f = true;
    public boolean h = false;
    private boolean af = false;
    private boolean ag = false;
    private boolean ai = true;
    public ItemFlex o = new ItemFlex();
    private ItemFlex aj = new ItemFlex();
    private PddHandler al = HandlerBuilder.getMainHandler(ThreadBiz.Order);

    private RecyclerView.ViewHolder aA(ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, f14708a, false, 21865);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        return new t(this.U.inflate(R.layout.pdd_res_0x7f0c01e0, viewGroup, false));
    }

    private RecyclerView.ViewHolder aB(ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, f14708a, false, 21866);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        return new u(this.U.inflate(R.layout.pdd_res_0x7f0c01e1, viewGroup, false));
    }

    private RecyclerView.ViewHolder aC(ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, f14708a, false, 21867);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        return new o(this.U.inflate(R.layout.pdd_res_0x7f0c01dd, viewGroup, false));
    }

    private RecyclerView.ViewHolder aD(ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, f14708a, false, 21868);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        return new h(this.U.inflate(R.layout.pdd_res_0x7f0c01d9, viewGroup, false));
    }

    private RecyclerView.ViewHolder aE(ViewGroup viewGroup) {
        com.xunmeng.pinduoduo.express.interfaces.c cVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, f14708a, false, 21869);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        View inflate = this.U.inflate(R.layout.pdd_res_0x7f0c01e5, viewGroup, false);
        WeakReference<com.xunmeng.pinduoduo.express.interfaces.c> weakReference = this.g;
        if (weakReference != null) {
            cVar = weakReference.get();
        } else {
            cVar = null;
        }
        return new aa(inflate, cVar, this.p);
    }

    private RecyclerView.ViewHolder aF(ViewGroup viewGroup) {
        com.xunmeng.pinduoduo.express.interfaces.c cVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, f14708a, false, 21870);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        View inflate = this.U.inflate(R.layout.pdd_res_0x7f0c01e3, viewGroup, false);
        WeakReference<com.xunmeng.pinduoduo.express.interfaces.c> weakReference = this.g;
        if (weakReference != null) {
            cVar = weakReference.get();
        } else {
            cVar = null;
        }
        return new y(inflate, cVar);
    }

    private RecyclerView.ViewHolder aG(ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, f14708a, false, 21871);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        return new v(this.U.inflate(R.layout.pdd_res_0x7f0c01e2, viewGroup, false), this);
    }

    private RecyclerView.ViewHolder aH(ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, f14708a, false, 21872);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        return new com.xunmeng.pinduoduo.express.c.g(this.U.inflate(R.layout.pdd_res_0x7f0c01d7, viewGroup, false));
    }

    private RecyclerView.ViewHolder aI(ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, f14708a, false, 21873);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        return new com.xunmeng.pinduoduo.express.c.f(this.U.inflate(R.layout.pdd_res_0x7f0c01d6, viewGroup, false));
    }

    private RecyclerView.ViewHolder aJ(ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, f14708a, false, 21874);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        return new j(this.U.inflate(R.layout.pdd_res_0x7f0c01da, viewGroup, false));
    }

    private RecyclerView.ViewHolder aK(ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, f14708a, false, 21875);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        return new l(this.U.inflate(R.layout.pdd_res_0x7f0c01db, viewGroup, false));
    }

    private RecyclerView.ViewHolder aL(ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, f14708a, false, 21876);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        return new com.xunmeng.pinduoduo.express.c.a(this.U.inflate(R.layout.pdd_res_0x7f0c01d0, viewGroup, false));
    }

    private boolean aM() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f14708a, false, 21879);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return TextUtils.equals("149", this.ad);
    }

    private boolean aN(NewShipping newShipping) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{newShipping}, this, f14708a, false, 21880);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return newShipping == null || newShipping.traces == null || com.xunmeng.pinduoduo.aop_defensor.l.u(newShipping.traces) <= 0 || aM();
    }

    private void aO() {
        if (com.android.efix.d.c(new Object[0], this, f14708a, false, 21887).f1422a) {
            return;
        }
        this.ab = new CabinetInfo();
        NewShipping newShipping = this.d;
        if (newShipping != null && newShipping.cabinetInfo != null) {
            CabinetInfo.Result result = new CabinetInfo.Result();
            result.address = this.d.cabinetInfo.address;
            result.code = this.d.cabinetInfo.code;
            if (!TextUtils.isEmpty(result.address) && !TextUtils.isEmpty(result.code)) {
                result.status = 3;
            }
            this.ab.result = result;
        }
    }

    private String ap(boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f14708a, false, 21831);
        if (c.f1422a) {
            return (String) c.b;
        }
        NewShipping newShipping = this.d;
        if (newShipping != null && (TextUtils.equals("180", newShipping.shippingId) || TextUtils.equals("149", this.d.shippingId) || !z)) {
            if (this.d.shippingTitle == null) {
                return ImString.get(R.string.app_express_trace_label_notrace);
            }
            return this.d.shippingTitle;
        }
        return ImString.get(R.string.app_express_trace_label_notrace);
    }

    private int aq(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f14708a, false, 21848);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return i - this.o.getPositionStart(6);
    }

    private int ar(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f14708a, false, 21849);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return i - this.o.getPositionStart(8);
    }

    private RecyclerView.ViewHolder as(ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, f14708a, false, 21857);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        return new z(this.U.inflate(R.layout.pdd_res_0x7f0c01e4, viewGroup, false));
    }

    private RecyclerView.ViewHolder at(ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, f14708a, false, 21858);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        return new a(this.U.inflate(R.layout.pdd_res_0x7f0c01d8, viewGroup, false));
    }

    private void au(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, f14708a, false, 21859).f1422a && (view.getLayoutParams() instanceof StaggeredGridLayoutManager.b)) {
            ((StaggeredGridLayoutManager.b) view.getLayoutParams()).c(true);
        }
    }

    private RecyclerView.ViewHolder av(ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, f14708a, false, 21860);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        return new p(this.U.inflate(R.layout.pdd_res_0x7f0c01de, viewGroup, false));
    }

    private RecyclerView.ViewHolder aw(ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, f14708a, false, 21861);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        return new r(this.U.inflate(R.layout.pdd_res_0x7f0c01dc, viewGroup, false));
    }

    private RecyclerView.ViewHolder ax(ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, f14708a, false, 21862);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        return new com.xunmeng.pinduoduo.express.c.b(this.U.inflate(R.layout.pdd_res_0x7f0c01d4, viewGroup, false));
    }

    private RecyclerView.ViewHolder ay(ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, f14708a, false, 21863);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        return new s(this.U.inflate(R.layout.pdd_res_0x7f0c01df, viewGroup, false));
    }

    private RecyclerView.ViewHolder az(ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, f14708a, false, 21864);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        return new com.xunmeng.pinduoduo.express.c.d(this.U.inflate(R.layout.pdd_res_0x7f0c01d5, viewGroup, false));
    }

    public void A() {
        int positionStart;
        if (!com.android.efix.d.c(new Object[0], this, f14708a, false, 21888).f1422a && (positionStart = this.o.getPositionStart(12)) != -1) {
            notifyItemChanged(positionStart);
        }
    }

    @Override // com.xunmeng.pinduoduo.express.interfaces.g
    public void B(String str, final NewTrace.TrackEvent trackEvent, final com.xunmeng.pinduoduo.express.interfaces.h hVar) {
        if (com.android.efix.d.c(new Object[]{str, trackEvent, hVar}, this, f14708a, false, 21889).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(3);
        if (this.b) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "tracking_number", this.m);
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "shipping_id", this.ad);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "order_sn", this.k);
        }
        com.xunmeng.pinduoduo.express.b.b.f(hashMap, this.b, null, new CMTCallback<SubscribeResponse>() { // from class: com.xunmeng.pinduoduo.express.a.b.5

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f14716a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i, SubscribeResponse subscribeResponse) {
                com.xunmeng.pinduoduo.express.interfaces.c cVar;
                String str2;
                if (!com.android.efix.d.c(new Object[]{new Integer(i), subscribeResponse}, this, f14716a, false, 21784).f1422a && b.this.g != null && (cVar = b.this.g.get()) != null && cVar.isAdded()) {
                    if (subscribeResponse != null && subscribeResponse.isSuccess() && subscribeResponse.getResult()) {
                        com.xunmeng.pinduoduo.express.interfaces.h hVar2 = hVar;
                        if (hVar2 != null) {
                            NewTrace.TrackEvent trackEvent2 = trackEvent;
                            if (trackEvent2 != null) {
                                str2 = trackEvent2.getSubDesc();
                            } else {
                                str2 = null;
                            }
                            hVar2.f(str2);
                        }
                        b.this.C();
                        b.this.E(trackEvent);
                        return;
                    }
                    b.this.D();
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f14716a, false, 21789).f1422a) {
                    return;
                }
                super.onFailure(exc);
                b.this.D();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f14716a, false, 21798).f1422a) {
                    return;
                }
                super.onResponseError(i, httpError);
                b.this.D();
            }
        });
    }

    public void C() {
        WeakReference<com.xunmeng.pinduoduo.express.interfaces.c> weakReference;
        final com.xunmeng.pinduoduo.express.interfaces.c cVar;
        if (com.android.efix.d.c(new Object[0], this, f14708a, false, 21890).f1422a || (weakReference = this.g) == null || (cVar = weakReference.get()) == null) {
            return;
        }
        if (PermissionManager.hasNotificationPermission(cVar.getContext())) {
            ToastUtil.showCustomToast(ImString.get(R.string.app_express_dialog_subscribe_success));
        } else {
            DialogHelper.showTitleContentWithBottomTwoBtn(cVar.getActivity(), true, ImString.get(R.string.app_express_subscribed_suc_title_text), ImString.get(R.string.app_express_subscribe_suc_goto_setting_dialog_text), ImString.get(R.string.app_express_delay_tip_dialog_confirm), c.f14724a, ImString.get(R.string.app_express_subscribe_goto_setting_text), new IDialog.OnClickListener(cVar) { // from class: com.xunmeng.pinduoduo.express.a.d

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.express.interfaces.c f14725a;

                @Override // com.xunmeng.android_ui.dialog.IDialog.OnClickListener
                public void onClick(IDialog iDialog, View view) {
                    b.Q(this.f14725a, iDialog, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14725a = cVar;
                }
            }, null, null);
        }
    }

    public void D() {
        if (com.android.efix.d.c(new Object[0], this, f14708a, false, 21891).f1422a) {
            return;
        }
        ToastUtil.showCustomToast(ImString.get(R.string.app_express_network_error));
    }

    public void E(NewTrace.TrackEvent trackEvent) {
        NewShipping newShipping;
        NewTrace.TrackEvent trackBtnEvent;
        if (!com.android.efix.d.c(new Object[]{trackEvent}, this, f14708a, false, 21892).f1422a && trackEvent != null && com.xunmeng.pinduoduo.aop_defensor.l.u(this.V) > 0 && (newShipping = this.d) != null) {
            newShipping.subscribeStatus = true;
            NewTrace newTrace = (NewTrace) com.xunmeng.pinduoduo.aop_defensor.l.y(this.V, 0);
            if (newTrace != null && (trackBtnEvent = newTrace.getTrackBtnEvent()) != null && trackBtnEvent.getMsgType() == 400) {
                trackBtnEvent.setNewTrackEvent(trackEvent);
            }
        }
    }

    public void F(boolean z) {
        WeakReference<com.xunmeng.pinduoduo.express.interfaces.c> weakReference;
        com.xunmeng.pinduoduo.express.interfaces.c cVar;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f14708a, false, 21893).f1422a || com.xunmeng.pinduoduo.util.aa.a() || (weakReference = this.g) == null || (cVar = weakReference.get()) == null) {
            return;
        }
        NewEventTrackerUtils.with(cVar.getContext()).pageElSn(858749).append("goods_id", this.i).append("order_sn", this.k).click().track();
        NewShipping newShipping = this.d;
        if (newShipping != null && newShipping.trackingNumber != null) {
            com.xunmeng.pinduoduo.clipboard.f.g(this.d.trackingNumber, "com.xunmeng.pinduoduo.express.adapter.OrderExpressAdapter");
        }
        if (z) {
            com.xunmeng.pinduoduo.express.util.f.f(cVar.getActivity(), this.d.trackingNumber);
        } else {
            ToastUtil.showCustomToast(ImString.get(R.string.app_express_copy_suc_toast_text));
        }
    }

    public void G(String str) {
        WeakReference<com.xunmeng.pinduoduo.express.interfaces.c> weakReference;
        final com.xunmeng.pinduoduo.express.interfaces.c cVar;
        if (com.android.efix.d.c(new Object[]{str}, this, f14708a, false, 21894).f1422a || com.xunmeng.pinduoduo.util.aa.a() || (weakReference = this.g) == null || (cVar = weakReference.get()) == null) {
            return;
        }
        Map<String, String> track = EventTrackSafetyUtils.with(cVar.getContext()).pageElSn(94603).click().track();
        NewShipping newShipping = this.d;
        if (newShipping != null) {
            if (this.b) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("shipId", this.d.shippingId);
                    jSONObject.put("entrySource", str);
                    HttpCall.get().method("POST").url(com.xunmeng.pinduoduo.aj.b.i("/api/express_hangu/express/helper/logistics/service/prompt", null)).params(jSONObject.toString()).callback(new CMTCallback<ExpressServiceResponse>() { // from class: com.xunmeng.pinduoduo.express.a.b.6

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f14717a;

                        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                        /* renamed from: d */
                        public void onResponseSuccess(int i, ExpressServiceResponse expressServiceResponse) {
                            final FragmentActivity activity;
                            ExpressServiceResponse.Result result;
                            if (!com.android.efix.d.c(new Object[]{new Integer(i), expressServiceResponse}, this, f14717a, false, 21788).f1422a && cVar.isAdded() && (activity = cVar.getActivity()) != null && expressServiceResponse != null && (result = expressServiceResponse.getResult()) != null && result.isValid()) {
                                final String phone = result.getPhone();
                                String prompt = result.getPrompt();
                                if (TextUtils.isEmpty(phone)) {
                                    DialogHelper.showContentWithBottomBtn(activity, true, prompt, "我知道了", null, new IDialog.OnCreateViewListener() { // from class: com.xunmeng.pinduoduo.express.a.b.6.1

                                        /* renamed from: a  reason: collision with root package name */
                                        public static com.android.efix.a f14718a;

                                        @Override // com.xunmeng.android_ui.dialog.IDialog.OnCreateViewListener
                                        public void onCloseBtnClick(IDialog iDialog, View view) {
                                            if (com.android.efix.d.c(new Object[]{iDialog, view}, this, f14718a, false, 21803).f1422a) {
                                                return;
                                            }
                                            com.xunmeng.android_ui.dialog.f.a(this, iDialog, view);
                                        }

                                        @Override // com.xunmeng.android_ui.dialog.IDialog.OnCreateViewListener
                                        public void onCreateView(IDialog iDialog, View view) {
                                            if (com.android.efix.d.c(new Object[]{iDialog, view}, this, f14718a, false, 21785).f1422a) {
                                                return;
                                            }
                                            TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f09010e);
                                            ColorStateList colorStateList = ContextCompat.getColorStateList(activity, R.color.pdd_res_0x7f0600ad);
                                            if (textView != null) {
                                                textView.setTextColor(colorStateList);
                                            }
                                        }
                                    }, null);
                                } else {
                                    DialogHelper.showContentWithBottomTwoBtn(activity, true, prompt, ImString.getString((int) R.string.app_express_dialog_cancel), null, ImString.getString((int) R.string.app_express_call), new IDialog.OnClickListener() { // from class: com.xunmeng.pinduoduo.express.a.b.6.2

                                        /* renamed from: a  reason: collision with root package name */
                                        public static com.android.efix.a f14719a;

                                        @Override // com.xunmeng.android_ui.dialog.IDialog.OnClickListener
                                        public void onClick(IDialog iDialog, View view) {
                                            if (com.android.efix.d.c(new Object[]{iDialog, view}, this, f14719a, false, 21787).f1422a) {
                                                return;
                                            }
                                            com.xunmeng.pinduoduo.express.util.f.e(cVar.getContext(), phone);
                                        }
                                    }, new IDialog.OnCreateViewListener() { // from class: com.xunmeng.pinduoduo.express.a.b.6.3

                                        /* renamed from: a  reason: collision with root package name */
                                        public static com.android.efix.a f14720a;

                                        @Override // com.xunmeng.android_ui.dialog.IDialog.OnCreateViewListener
                                        public void onCloseBtnClick(IDialog iDialog, View view) {
                                            if (com.android.efix.d.c(new Object[]{iDialog, view}, this, f14720a, false, 21791).f1422a) {
                                                return;
                                            }
                                            com.xunmeng.android_ui.dialog.f.a(this, iDialog, view);
                                        }

                                        @Override // com.xunmeng.android_ui.dialog.IDialog.OnCreateViewListener
                                        public void onCreateView(IDialog iDialog, View view) {
                                            if (com.android.efix.d.c(new Object[]{iDialog, view}, this, f14720a, false, 21790).f1422a) {
                                                return;
                                            }
                                            TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f09010f);
                                            ColorStateList colorStateList = ContextCompat.getColorStateList(activity, R.color.pdd_res_0x7f0600ad);
                                            if (textView != null) {
                                                textView.setTextColor(colorStateList);
                                            }
                                        }
                                    }, null);
                                }
                            }
                        }
                    }).build().execute();
                    return;
                } catch (Exception e) {
                    Logger.e("OrderExpressAdapter", e);
                    return;
                }
            }
            NewShipping.CustomerServiceEntry customerServiceEntry = newShipping.customerServiceButtons;
            if (customerServiceEntry != null) {
                String customerServiceUrl = customerServiceEntry.getCustomerServiceUrl();
                if (!TextUtils.isEmpty(customerServiceUrl)) {
                    RouterService.getInstance().go(cVar.getContext(), customerServiceUrl, track);
                    return;
                }
            }
            RouterService.getInstance().go(cVar.getContext(), com.xunmeng.pinduoduo.express.b.a.f(this.k, this.e), track);
            return;
        }
        RouterService.getInstance().go(cVar.getContext(), com.xunmeng.pinduoduo.express.b.a.f(this.k, this.e), track);
    }

    @Override // com.xunmeng.pinduoduo.express.interfaces.e
    public void H(int i) {
        com.xunmeng.pinduoduo.express.interfaces.c cVar;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f14708a, false, 21895).f1422a) {
            return;
        }
        this.V.clear();
        if (i == 1) {
            this.V.addAll(this.W);
            this.Y = false;
        } else if (i == 2) {
            this.V.addAll(this.W.subList(0, this.X));
            WeakReference<com.xunmeng.pinduoduo.express.interfaces.c> weakReference = this.g;
            if (weakReference != null && (cVar = weakReference.get()) != null) {
                cVar.o();
            }
            this.Y = true;
        }
        notifyDataSetChanged();
    }

    public void I(int i) {
        WeakReference<com.xunmeng.pinduoduo.express.interfaces.c> weakReference;
        com.xunmeng.pinduoduo.express.interfaces.c cVar;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f14708a, false, 21896).f1422a || (weakReference = this.g) == null || (cVar = weakReference.get()) == null) {
            return;
        }
        NewEventTrackerUtils.with(cVar.getContext()).pageElSn(1427294).click().track();
        if (i == 1) {
            this.Z = true;
        }
        if (i == 2) {
            this.Z = false;
        }
    }

    @Override // com.xunmeng.pinduoduo.express.interfaces.b
    public void J() {
        WeakReference<com.xunmeng.pinduoduo.express.interfaces.c> weakReference;
        com.xunmeng.pinduoduo.express.interfaces.c cVar;
        NewShipping newShipping;
        if (!com.android.efix.d.c(new Object[0], this, f14708a, false, 21897).f1422a && (weakReference = this.g) != null && (cVar = weakReference.get()) != null && (newShipping = this.d) != null && !TextUtils.isEmpty(newShipping.postmanContact)) {
            com.xunmeng.pinduoduo.express.util.e.e(cVar.getContext(), true);
            com.xunmeng.pinduoduo.express.util.f.e(cVar.getContext(), this.d.postmanContact);
        }
    }

    @Override // com.xunmeng.pinduoduo.express.interfaces.b
    public void K() {
        WeakReference<com.xunmeng.pinduoduo.express.interfaces.c> weakReference;
        com.xunmeng.pinduoduo.express.interfaces.c cVar;
        NewShipping.PostmanReward postmanReward;
        if (!com.android.efix.d.c(new Object[0], this, f14708a, false, 21898).f1422a && (weakReference = this.g) != null && (cVar = weakReference.get()) != null && this.d != null) {
            com.xunmeng.pinduoduo.express.util.e.f(cVar.getContext(), true);
            if (com.xunmeng.pinduoduo.express.util.c.i(this.d) && (postmanReward = this.d.postmanReward) != null) {
                cVar.k(postmanReward);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.express.interfaces.f
    public boolean L(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f14708a, false, 21899);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (i == 3) {
            return (com.xunmeng.pinduoduo.express.util.c.a(this.ab) && com.xunmeng.pinduoduo.express.util.c.c(this.d, this.ab) && !com.xunmeng.pinduoduo.express.util.c.b(this.d)) ? false : true;
        } else if (i != 4) {
            return false;
        } else {
            return !com.xunmeng.pinduoduo.express.util.c.c(this.d, this.ab) || com.xunmeng.pinduoduo.express.util.c.j(this.ac);
        }
    }

    @Override // com.xunmeng.pinduoduo.express.interfaces.f
    public boolean M(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f14708a, false, 21900);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (i != 3) {
            if (i != 4) {
                return false;
            }
            return com.xunmeng.pinduoduo.express.util.c.j(this.ac);
        }
        return !com.xunmeng.pinduoduo.express.util.c.c(this.d, this.ab);
    }

    public void O() {
        if (com.android.efix.d.c(new Object[0], this, f14708a, false, 21901).f1422a) {
            return;
        }
        SmartListDelegateAdapter smartListDelegateAdapter = this.n;
        if (smartListDelegateAdapter != null) {
            smartListDelegateAdapter.finish();
        }
        this.al.removeCallbacks(this.am);
    }

    public void P(NewShipping.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, f14708a, false, 21902).f1422a) {
            return;
        }
        this.d.deliveryAppointmentEntry = aVar;
        notifyItemChanged(this.o.getPositionStart(2));
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        com.xunmeng.pinduoduo.express.interfaces.c cVar;
        NewTrace newTrace;
        NewShipping newShipping;
        CabinetInfo.Result result;
        CabinetInfo.Result result2;
        NewShipping newShipping2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f14708a, false, 21833);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList();
        WeakReference<com.xunmeng.pinduoduo.express.interfaces.c> weakReference = this.g;
        if (weakReference == null || (cVar = weakReference.get()) == null) {
            return null;
        }
        String listId = cVar.getListId();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
            if (getItemViewType(b) == 1 && (newShipping2 = this.d) != null && newShipping2.titleType == 100 && !TextUtils.isEmpty(this.d.title) && !TextUtils.isEmpty(this.d.titleUrl)) {
                arrayList.add(new m(null, listId));
            } else if (getItemViewType(b) == 3 && !this.Z) {
                arrayList.add(new com.xunmeng.pinduoduo.express.e.a(null, listId));
            } else if (getItemViewType(b) == 6) {
                int positionStart = b - this.o.getPositionStart(6);
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.V) > 0 && positionStart >= 0 && positionStart < com.xunmeng.pinduoduo.aop_defensor.l.u(this.V) && (newTrace = (NewTrace) com.xunmeng.pinduoduo.aop_defensor.l.y(this.V, positionStart)) != null) {
                    if (newTrace.trackEvents != null && com.xunmeng.pinduoduo.aop_defensor.l.u(newTrace.trackEvents) > 0) {
                        NewTrace.TrackEvent trackEvent = (NewTrace.TrackEvent) com.xunmeng.pinduoduo.aop_defensor.l.y(newTrace.trackEvents, 0);
                        if (com.xunmeng.pinduoduo.express.util.c.e(trackEvent)) {
                            if (trackEvent.getMsgType() == 400) {
                                arrayList.add(new n(listId));
                            } else {
                                arrayList.add(new com.xunmeng.pinduoduo.express.e.o((NewTrace.TrackEvent) com.xunmeng.pinduoduo.aop_defensor.l.y(newTrace.trackEvents, 0), listId));
                            }
                        }
                    }
                    NewTrace.TraceJump traceJump = newTrace.jump;
                    if (traceJump != null && !TextUtils.isEmpty(traceJump.getJumpDesc())) {
                        arrayList.add(new com.xunmeng.pinduoduo.express.e.l(traceJump, listId));
                    }
                }
            } else if (getItemViewType(b) == 8) {
                MarketEntity marketEntity = (MarketEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aa, ar(b));
                if (marketEntity != null) {
                    arrayList.add(new com.xunmeng.pinduoduo.express.e.j(marketEntity, listId));
                }
            } else if (getItemViewType(b) == 4 && !com.xunmeng.pinduoduo.express.util.c.a(this.ab)) {
                CabinetInfo cabinetInfo = this.ab;
                if (cabinetInfo != null) {
                    result2 = cabinetInfo.result;
                } else {
                    result2 = null;
                }
                if (result2 != null) {
                    arrayList.add(new com.xunmeng.pinduoduo.express.e.b(listId, listId));
                }
            } else if (getItemViewType(b) == 4 && !com.xunmeng.pinduoduo.express.util.c.a(this.ab)) {
                CabinetInfo cabinetInfo2 = this.ab;
                if (cabinetInfo2 != null) {
                    result = cabinetInfo2.result;
                } else {
                    result = null;
                }
                if (result != null && result.getPackageMergeResponse() != null) {
                    arrayList.add(new com.xunmeng.pinduoduo.express.e.d(null, listId));
                }
            } else if (getItemViewType(b) == 18 && com.xunmeng.pinduoduo.express.util.c.j(this.ac)) {
                arrayList.add(new com.xunmeng.pinduoduo.express.e.h(com.pushsdk.a.d, listId));
            } else if (getItemViewType(b) == 17 && com.xunmeng.pinduoduo.express.util.c.c(this.d, this.ab)) {
                arrayList.add(new com.xunmeng.pinduoduo.express.e.e(null, listId));
            } else if (com.xunmeng.pinduoduo.express.util.a.e() && getItemViewType(b) == 21 && com.xunmeng.pinduoduo.express.util.c.c(this.d, this.ab)) {
                arrayList.add(new com.xunmeng.pinduoduo.express.e.f(com.pushsdk.a.d, listId));
            } else if (getItemViewType(b) == 5 && com.xunmeng.pinduoduo.express.util.c.g(this.d)) {
                arrayList.add(new com.xunmeng.pinduoduo.express.e.g(Boolean.valueOf(com.xunmeng.pinduoduo.express.util.c.i(this.d)), listId));
            } else if (getItemViewType(b) == 12) {
                if (com.xunmeng.pinduoduo.express.util.c.f(cVar.getContext())) {
                    arrayList.add(new k(null, listId));
                }
            } else if (getItemViewType(b) == 2) {
                NewShipping newShipping3 = this.d;
                if (newShipping3 != null && !TextUtils.isEmpty(newShipping3.getPackageInfoJumpUrl()) && !TextUtils.isEmpty(this.d.getPackageInfo())) {
                    arrayList.add(new com.xunmeng.pinduoduo.express.e.c(this.d.getPackageInfoJumpUrl(), cVar.getListId()));
                }
            } else if (getItemViewType(b) == 15 && (newShipping = this.d) != null && newShipping.getSignCodeInfo() != null) {
                arrayList.add(new i(cVar.getListId()));
            }
        }
        return arrayList;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f14708a, false, 21883);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.V) > 0) {
            return this.o.getCount();
        }
        if (this.h) {
            return this.aj.getCount();
        }
        return 1;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f14708a, false, 21884);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.V) > 0) {
            return this.o.getItemViewType(i);
        }
        return this.aj.getItemViewType(i);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public int getPreLoadingOffset() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f14708a, false, 21877);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.V) > 0) {
            if (getItemCount() > 4) {
                return 4;
            }
            return getItemCount();
        } else if (this.h) {
            if (getItemCount() > 4) {
                return 4;
            }
            return getItemCount();
        } else {
            return 0;
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        if (com.android.efix.d.c(new Object[]{recyclerView}, this, f14708a, false, 21878).f1422a) {
            return;
        }
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            final GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.xunmeng.pinduoduo.express.a.b.4
                public static com.android.efix.a b;

                @Override // android.support.v7.widget.GridLayoutManager.SpanSizeLookup
                public int getSpanSize(int i) {
                    com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 21783);
                    if (c.f1422a) {
                        return ((Integer) c.b).intValue();
                    }
                    return gridLayoutManager.getSpanCount();
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        WeakReference<com.xunmeng.pinduoduo.express.interfaces.c> weakReference;
        com.xunmeng.pinduoduo.express.interfaces.c cVar;
        com.xunmeng.pinduoduo.express.interfaces.c cVar2;
        boolean z;
        boolean z2;
        WeakReference<com.xunmeng.pinduoduo.express.interfaces.c> weakReference2;
        com.xunmeng.pinduoduo.express.interfaces.c cVar3;
        boolean z3;
        com.xunmeng.pinduoduo.express.interfaces.c cVar4;
        com.xunmeng.pinduoduo.express.interfaces.c cVar5;
        WeakReference<com.xunmeng.pinduoduo.express.interfaces.c> weakReference3;
        com.xunmeng.pinduoduo.express.interfaces.c cVar6;
        SmartListDelegateAdapter smartListDelegateAdapter;
        com.xunmeng.pinduoduo.express.interfaces.c cVar7;
        WeakReference<com.xunmeng.pinduoduo.express.interfaces.c> weakReference4;
        com.xunmeng.pinduoduo.express.interfaces.c cVar8;
        WeakReference<com.xunmeng.pinduoduo.express.interfaces.c> weakReference5;
        com.xunmeng.pinduoduo.express.interfaces.c cVar9;
        com.xunmeng.pinduoduo.express.interfaces.c cVar10;
        boolean z4;
        boolean z5;
        com.xunmeng.pinduoduo.express.interfaces.c cVar11;
        boolean z6 = false;
        boolean z7 = true;
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, f14708a, false, 21836).f1422a) {
            return;
        }
        String str = null;
        if (viewHolder instanceof p) {
            WeakReference<com.xunmeng.pinduoduo.express.interfaces.c> weakReference6 = this.g;
            if (weakReference6 != null && (cVar11 = weakReference6.get()) != null) {
                ((p) viewHolder).h(cVar11, this.d, this.ae, this, cVar11.t());
            }
        } else if (viewHolder instanceof j) {
            WeakReference<com.xunmeng.pinduoduo.express.interfaces.c> weakReference7 = this.g;
            if (weakReference7 != null) {
                cVar2 = weakReference7.get();
            } else {
                cVar2 = null;
            }
            if (cVar2 != null) {
                j jVar = (j) viewHolder;
                jVar.a(cVar2, this.d, this.e, this.ae, this, this.k);
                if (this.d != null) {
                    if (cVar2.t() && this.ai) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolean z8 = this.ag;
                    if (this.d.getSignCodeInfo() != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    jVar.c(z, z8, z2);
                }
            }
        } else if ((viewHolder instanceof com.xunmeng.pinduoduo.express.c.b) && (weakReference = this.g) != null && (cVar = weakReference.get()) != null) {
            ((com.xunmeng.pinduoduo.express.c.b) viewHolder).b(cVar, this.d, this.Z, this);
        }
        if (viewHolder instanceof com.xunmeng.pinduoduo.express.c.d) {
            WeakReference<com.xunmeng.pinduoduo.express.interfaces.c> weakReference8 = this.g;
            if (weakReference8 != null) {
                cVar10 = weakReference8.get();
            } else {
                cVar10 = null;
            }
            if (cVar10 != null) {
                com.xunmeng.pinduoduo.express.c.d dVar = (com.xunmeng.pinduoduo.express.c.d) viewHolder;
                CabinetInfo cabinetInfo = this.ab;
                String str2 = this.k;
                NewShipping newShipping = this.d;
                if (cVar10.t() && this.ai) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                dVar.k(cVar10, cabinetInfo, str2, this, newShipping, z4);
                if (cVar10.t() && this.ai) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                dVar.m(z5);
            }
        } else if (viewHolder instanceof s) {
            ((s) viewHolder).a(this.ab);
        } else if (viewHolder instanceof t) {
            ((t) viewHolder).a(this.d, this.ab);
        } else if (viewHolder instanceof u) {
            WeakReference<com.xunmeng.pinduoduo.express.interfaces.c> weakReference9 = this.g;
            if (weakReference9 != null) {
                cVar5 = weakReference9.get();
            } else {
                cVar5 = null;
            }
            if (cVar5 != null) {
                ((u) viewHolder).d(cVar5, this.d, this.ab);
            }
        } else if (viewHolder instanceof r) {
            WeakReference<com.xunmeng.pinduoduo.express.interfaces.c> weakReference10 = this.g;
            if (weakReference10 != null && (cVar4 = weakReference10.get()) != null) {
                ((r) viewHolder).b(this, cVar4.t(), this.d);
            }
        } else if (viewHolder instanceof y) {
            ((y) viewHolder).a(this.ac);
        } else if ((viewHolder instanceof v) && (weakReference2 = this.g) != null && (cVar3 = weakReference2.get()) != null) {
            v vVar = (v) viewHolder;
            vVar.a(this.d);
            if (this.d != null) {
                if (cVar3.t() && this.ai && !this.d.displayShipNo()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                vVar.b(z3);
            }
        }
        if ((viewHolder instanceof com.xunmeng.pinduoduo.express.c.g) && (weakReference5 = this.g) != null && (cVar9 = weakReference5.get()) != null) {
            ((com.xunmeng.pinduoduo.express.c.g) viewHolder).d(cVar9, this.d);
        }
        if ((viewHolder instanceof com.xunmeng.pinduoduo.express.c.f) && (weakReference4 = this.g) != null && (cVar8 = weakReference4.get()) != null) {
            ((com.xunmeng.pinduoduo.express.c.f) viewHolder).d(cVar8, this.d);
        }
        if (viewHolder instanceof aa) {
            WeakReference<com.xunmeng.pinduoduo.express.interfaces.c> weakReference11 = this.g;
            if (weakReference11 != null && (cVar7 = weakReference11.get()) != null) {
                aa aaVar = (aa) viewHolder;
                aaVar.c = this.Y;
                aaVar.d(this.b, this.d, this.V, this.W, aq(i), this.ae, this.X, this, this.k, (cVar7.t() || !this.ah) ? false : false);
            }
        } else if (viewHolder instanceof h) {
            h hVar = (h) viewHolder;
            List<NewTrace> list = this.V;
            int i2 = this.X;
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.W) > this.X) {
                z6 = true;
            }
            hVar.a(list, this, i2, z6);
        } else if (viewHolder instanceof l) {
            int ar = ar(i);
            l lVar = (l) viewHolder;
            MarketEntity marketEntity = (MarketEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.aa, ar);
            if (ar == 0) {
                z6 = true;
            }
            lVar.a(marketEntity, z6);
        } else if (viewHolder instanceof o) {
            ((o) viewHolder).a();
        } else if ((viewHolder instanceof NewNestedChildRecyclerViewHolder) && (smartListDelegateAdapter = this.n) != null) {
            smartListDelegateAdapter.onBindViewHolder(viewHolder, i);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.express.c.a) {
            NewShipping newShipping2 = this.d;
            if (newShipping2 != null) {
                str = newShipping2.getExternalJumpUrl();
            }
            ((com.xunmeng.pinduoduo.express.c.a) viewHolder).a(str);
        } else if ((viewHolder instanceof z) && (weakReference3 = this.g) != null && (cVar6 = weakReference3.get()) != null) {
            z zVar = (z) viewHolder;
            zVar.a(cVar6, this.d);
            if (cVar6.t() && this.ai) {
                z6 = true;
            }
            zVar.b(z6);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        if (com.android.efix.d.c(new Object[]{viewHolder}, this, f14708a, false, 21881).f1422a) {
            return;
        }
        super.onBindLoadingFooter(viewHolder);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        RecyclerView.ViewHolder av;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i)}, this, f14708a, false, 21856);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        switch (i) {
            case 1:
                av = av(viewGroup);
                this.q = av;
                break;
            case 2:
                av = aJ(viewGroup);
                break;
            case 3:
                av = ax(viewGroup);
                break;
            case 4:
                av = az(viewGroup);
                break;
            case 5:
                av = aG(viewGroup);
                break;
            case 6:
                av = aE(viewGroup);
                break;
            case 7:
                av = aD(viewGroup);
                break;
            case 8:
                av = aK(viewGroup);
                break;
            case 9:
            case 10:
            case 14:
            case 16:
            case 20:
            default:
                SmartListDelegateAdapter smartListDelegateAdapter = this.n;
                if (smartListDelegateAdapter != null) {
                    RecyclerView.ViewHolder onCreateHolder = smartListDelegateAdapter.onCreateHolder(viewGroup, 20);
                    this.ak = onCreateHolder;
                    return onCreateHolder;
                }
                throw new IllegalArgumentException("Illegal viewType");
            case 11:
                av = aC(viewGroup);
                break;
            case 12:
                av = aw(viewGroup);
                break;
            case 13:
                av = aL(viewGroup);
                break;
            case 15:
                av = as(viewGroup);
                break;
            case 17:
                av = aA(viewGroup);
                break;
            case 18:
                av = aF(viewGroup);
                break;
            case 19:
                av = at(viewGroup);
                break;
            case VideoShootType.GenerateOncePublishVideoByNative /* 21 */:
                av = aB(viewGroup);
                break;
            case VideoShootType.VideoShootTypeMixVideoAndPhoto /* 22 */:
                av = aH(viewGroup);
                break;
            case VideoShootType.VideoRecordMealByLego /* 23 */:
                av = aI(viewGroup);
                break;
            case VideoShootType.VideoShootTypeMusicAlbum /* 24 */:
                av = ay(viewGroup);
                break;
        }
        au(av.itemView);
        return av;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateLoadingHeader(ViewGroup viewGroup) {
        com.xunmeng.pinduoduo.express.interfaces.c cVar;
        int i;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, f14708a, false, 21882);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        com.xunmeng.pinduoduo.app_base_ui.holder.a aVar = (com.xunmeng.pinduoduo.app_base_ui.holder.a) super.onCreateLoadingHeader(viewGroup);
        WeakReference<com.xunmeng.pinduoduo.express.interfaces.c> weakReference = this.g;
        if (weakReference != null && (cVar = weakReference.get()) != null) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.V) == 0) {
                aVar.f6989a.setBackgroundColor(cVar.getContext().getResources().getColor(R.color.pdd_res_0x7f060074));
            } else {
                LoadingHeader loadingHeader = aVar.f6989a;
                Resources resources = cVar.getContext().getResources();
                if (cVar.t()) {
                    i = R.color.pdd_res_0x7f060089;
                } else {
                    i = R.color.pdd_res_0x7f060086;
                }
                loadingHeader.setBackgroundColor(resources.getColor(i));
            }
        }
        return aVar;
    }

    public void s(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f14708a, false, 21822).f1422a) {
            return;
        }
        this.ai = z;
        notifyItemChanged(this.o.getPositionStart(3));
        notifyItemChanged(this.o.getPositionStart(2));
        notifyItemChanged(this.o.getPositionStart(4));
        if (com.xunmeng.pinduoduo.express.util.a.j()) {
            notifyItemChanged(this.o.getPositionStart(15));
            notifyItemChanged(this.o.getPositionStart(5));
        }
    }

    public void t() {
        if (com.android.efix.d.c(new Object[0], this, f14708a, false, 21824).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "goods_id", this.i);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "order_sn", this.k);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "external", String.valueOf(this.l));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "tab_count", String.valueOf(3));
        this.n = new com.xunmeng.android_ui.smart_list.business.bottom_recommend.a().i(this).h(this.T).l(5).o(hashMap).k(new com.xunmeng.android_ui.smart_list.a() { // from class: com.xunmeng.pinduoduo.express.a.b.14
            public static com.android.efix.a u;

            @Override // com.xunmeng.android_ui.smart_list.a
            public BaseFragment i() {
                com.xunmeng.pinduoduo.express.interfaces.c cVar;
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, u, false, 21796);
                if (c.f1422a) {
                    return (BaseFragment) c.b;
                }
                if (b.this.g != null) {
                    cVar = b.this.g.get();
                } else {
                    cVar = null;
                }
                return (BaseFragment) cVar;
            }

            @Override // com.xunmeng.android_ui.smart_list.a
            public IDataLoaderStateListener r() {
                com.xunmeng.pinduoduo.express.interfaces.c cVar;
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, u, false, 21797);
                if (c.f1422a) {
                    return (IDataLoaderStateListener) c.b;
                }
                if (b.this.g != null) {
                    cVar = b.this.g.get();
                } else {
                    cVar = null;
                }
                return (IDataLoaderStateListener) cVar;
            }

            @Override // com.xunmeng.android_ui.smart_list.a
            public int f() {
                return 15;
            }
        }).p();
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        WeakReference<com.xunmeng.pinduoduo.express.interfaces.c> weakReference;
        com.xunmeng.pinduoduo.express.interfaces.c cVar;
        com.xunmeng.pinduoduo.express.entry.b bVar;
        CabinetInfo.Result result;
        if (com.android.efix.d.c(new Object[]{list}, this, f14708a, false, 21834).f1422a || list == null || (weakReference = this.g) == null || (cVar = weakReference.get()) == null) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if (trackable instanceof m) {
                NewEventTrackerUtils.with(cVar.getContext()).pageElSn(1334339).impr().track();
            } else if (trackable instanceof com.xunmeng.pinduoduo.express.e.a) {
                NewEventTrackerUtils.with(cVar.getContext()).pageElSn(1427294).impr().track();
            } else if (trackable instanceof com.xunmeng.pinduoduo.express.e.l) {
                if (trackable.t instanceof NewTrace.TraceJump) {
                    NewEventTrackerUtils.with(cVar.getContext()).pageElSn(1688989).append("trace_jump_type", ((NewTrace.TraceJump) trackable.t).getJumpType()).append("orderSn", this.k).impr().track();
                }
            } else if (trackable instanceof com.xunmeng.pinduoduo.express.e.o) {
                if (trackable.t instanceof NewTrace.TrackEvent) {
                    NewTrace.TrackEvent trackEvent = (NewTrace.TrackEvent) trackable.t;
                    EventTrackSafetyUtils.with(cVar.getContext()).pageElSn(1118176).append("msg_type", trackEvent.getMsgType()).append("sub_type", trackEvent.getSubType()).impr().track();
                }
            } else if (trackable instanceof com.xunmeng.pinduoduo.express.e.j) {
                if (trackable.t instanceof MarketEntity) {
                    MarketEntity marketEntity = (MarketEntity) trackable.t;
                    EventTrackSafetyUtils.with(cVar.getContext()).pageElSn(984914).append("activity_type", marketEntity.getActivityType()).append("user_type", marketEntity.getUserType()).appendSafely("ad", (Object) marketEntity.getPrecTracker()).impr().track();
                }
            } else if (trackable instanceof k) {
                NewEventTrackerUtils.with(cVar.getContext()).pageElSn(2090789).append("goods_id", this.i).append("order_sn", this.k).impr().track();
            } else if (trackable instanceof n) {
                if (this.d != null) {
                    com.xunmeng.pinduoduo.express.util.e.b(cVar.getContext(), this.d.subscribeStatus, false);
                }
            } else if (trackable instanceof com.xunmeng.pinduoduo.express.e.e) {
                com.xunmeng.pinduoduo.express.util.e.c(cVar.getContext());
            } else if (trackable instanceof com.xunmeng.pinduoduo.express.e.f) {
                NewShipping newShipping = this.d;
                if (newShipping != null && newShipping.cabinetInfo != null && com.xunmeng.pinduoduo.aop_defensor.l.u(this.d.cabinetInfo.getPhoneProtectInfos()) > 2 && (bVar = (com.xunmeng.pinduoduo.express.entry.b) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d.cabinetInfo.getPhoneProtectInfos(), com.xunmeng.pinduoduo.aop_defensor.l.u(this.d.cabinetInfo.getPhoneProtectInfos()) - 1)) != null) {
                    com.xunmeng.pinduoduo.express.util.e.h(cVar.getContext(), 3299516, false, bVar.b);
                }
            } else if (trackable instanceof com.xunmeng.pinduoduo.express.e.b) {
                ((com.xunmeng.pinduoduo.express.e.b) trackable).a(this.ab, this.d, cVar);
            } else if (trackable instanceof com.xunmeng.pinduoduo.express.e.d) {
                CabinetInfo cabinetInfo = this.ab;
                if (cabinetInfo != null && (result = cabinetInfo.result) != null && result.getPackageMergeResponse() != null) {
                    EventTrackSafetyUtils.with(cVar.getContext()).pageElSn(5408556).impr().track();
                }
            } else if (trackable instanceof com.xunmeng.pinduoduo.express.e.g) {
                com.xunmeng.pinduoduo.express.util.e.e(cVar.getContext(), false);
                if ((trackable.t instanceof Boolean) && com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) trackable.t)) {
                    com.xunmeng.pinduoduo.express.util.e.f(cVar.getContext(), false);
                }
            } else if (trackable instanceof com.xunmeng.pinduoduo.express.e.h) {
                com.xunmeng.pinduoduo.express.util.e.g(cVar.getContext(), false);
            } else if (trackable instanceof com.xunmeng.pinduoduo.express.e.c) {
                ((com.xunmeng.pinduoduo.express.e.c) trackable).a(cVar.getContext());
            } else if (trackable instanceof i) {
                EventTrackSafetyUtils.with(cVar.getContext()).pageElSn(6867183).impr().track();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f14708a, false, 21903).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    public void u(NewShipping newShipping, boolean z, boolean z2) {
        int i = 1;
        if (com.android.efix.d.c(new Object[]{newShipping, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f14708a, false, 21827).f1422a) {
            return;
        }
        this.loadingMore = true;
        this.hasMorePage = true;
        this.d = newShipping;
        this.f = z;
        if (!com.xunmeng.pinduoduo.express.util.a.y() && newShipping != null && newShipping.titleExpireTime != null) {
            this.al.removeCallbacks(this.am);
            long c = com.xunmeng.pinduoduo.aop_defensor.p.c(newShipping.titleExpireTime) - TimeStamp.getRealLocalTimeV2();
            if (c < 0) {
                c = 0;
            }
            this.al.postDelayed("OrderExpressAdapter#setTopNotificationGone", this.am, c);
        }
        this.ae = aN(newShipping);
        PLog.logI("OrderExpressAdapter", "isSpl:" + this.ae, "0");
        this.ah = com.xunmeng.pinduoduo.express.util.c.h(newShipping);
        if (this.ae) {
            NewTrace newTrace = new NewTrace();
            newTrace.info = ap(this.f);
            newTrace.status = com.pushsdk.a.d;
            this.V.clear();
            this.W.clear();
            if (newShipping == null) {
                this.h = true;
            } else {
                this.V.add(newTrace);
            }
            notifyDataSetChanged();
            return;
        }
        if (!this.ag) {
            aO();
        }
        if (newShipping != null && newShipping.traces != null) {
            this.V.clear();
            this.W.clear();
            List<NewTrace> c2 = com.xunmeng.pinduoduo.express.util.f.c(newShipping.traces);
            this.W.addAll(c2);
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(c2) > 0) {
                if (!TextUtils.equals(((NewTrace) com.xunmeng.pinduoduo.aop_defensor.l.y(c2, 0)).status, "SIGN") && !z2) {
                    i = 2;
                }
                this.X = i;
            }
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(c2);
            int i2 = this.X;
            if (u > i2 && this.Y) {
                this.V.addAll(c2.subList(0, i2));
            } else {
                this.V.addAll(c2);
            }
        }
        notifyDataSetChanged();
    }

    public void v(List<MarketEntity> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f14708a, false, 21832).f1422a) {
            return;
        }
        this.aa.clear();
        if (list != null) {
            this.aa.addAll(list);
        }
        notifyDataSetChanged();
    }

    public boolean w() {
        CabinetInfo cabinetInfo;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f14708a, false, 21845);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        CabinetInfo cabinetInfo2 = this.ab;
        return ((cabinetInfo2 == null || cabinetInfo2.result == null || this.ab.result.status != 3) && ((cabinetInfo = this.ab) == null || cabinetInfo.result == null || this.ab.result.getCnInOutBound() == null)) ? false : true;
    }

    public int x(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f14708a, false, 21855);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.V) > 0) {
            return i - this.o.getPositionStart(20);
        }
        if (this.h) {
            return i - this.aj.getPositionStart(20);
        }
        return -1;
    }

    public void y() {
        if (com.android.efix.d.c(new Object[0], this, f14708a, false, 21885).f1422a) {
            return;
        }
        CabinetInfo cabinetInfo = this.ab;
        if (cabinetInfo != null) {
            cabinetInfo.countDown = true;
        }
        notifyItemChanged(this.o.getPositionStart(4), this.ao);
    }

    public void z(CabinetInfo cabinetInfo) {
        if (com.android.efix.d.c(new Object[]{cabinetInfo}, this, f14708a, false, 21886).f1422a) {
            return;
        }
        this.ab = cabinetInfo;
        if (cabinetInfo != null) {
            CabinetInfo.Result result = cabinetInfo.result;
            if (result != null) {
                CabinetInfo.ScanCodeInfo scanCodeInfo = result.scanCodeInfo;
                this.ac = scanCodeInfo;
                if (scanCodeInfo != null) {
                    PLog.logI("OrderExpressAdapter", "updateCabinetInfo, " + this.ac.toString(), "0");
                }
            } else {
                this.ac = null;
            }
        } else {
            this.ac = null;
        }
        if (com.xunmeng.pinduoduo.express.util.c.a(cabinetInfo)) {
            this.ag = false;
            aO();
        } else {
            this.ag = true;
        }
        notifyItemChanged(this.o.getPositionStart(2));
        notifyItemChanged(this.o.getPositionStart(4), this.ao);
        notifyItemChanged(this.o.getPositionStart(18), this.ao);
        notifyItemChanged(this.o.getPositionStart(3), this.ao);
        notifyItemChanged(this.o.getPositionStart(21), this.ao);
    }

    public b(String str, boolean z, com.xunmeng.pinduoduo.express.interfaces.c cVar, String str2, boolean z2) {
        this.o.add(9999).add(1).add(4).add(15).add(18).add(24).add(2).add(5).add(3, new ICondition() { // from class: com.xunmeng.pinduoduo.express.a.b.11

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f14711a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f14711a, false, 21794);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                return !TextUtils.isEmpty(b.this.k);
            }
        }).add(22, new ICondition() { // from class: com.xunmeng.pinduoduo.express.a.b.10

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f14710a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f14710a, false, 21795);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                if (b.this.j || AbTest.instance().isFlowControl("ab_app_express_disable_comment_entry_6370", false)) {
                    return false;
                }
                return com.xunmeng.pinduoduo.express.c.e.c(b.this.d, 1);
            }
        }).add(23, new ICondition() { // from class: com.xunmeng.pinduoduo.express.a.b.9

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f14723a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f14723a, false, 21793);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                if (b.this.j || AbTest.instance().isFlowControl("ab_app_express_disable_comment_entry_6370", false)) {
                    return false;
                }
                return com.xunmeng.pinduoduo.express.c.e.c(b.this.d, 2);
            }
        }).add(17).add(21).add(12).add(6, this.V).add(7).add(8, this.aa).add(13, new ICondition() { // from class: com.xunmeng.pinduoduo.express.a.b.8

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f14722a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f14722a, false, 21792);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                return (b.this.d == null || !b.this.b || TextUtils.isEmpty(b.this.d.getExternalJumpUrl())) ? false : true;
            }
        }).add(9998, new ICondition() { // from class: com.xunmeng.pinduoduo.express.a.b.7
            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                if (b.this.n != null) {
                    return false;
                }
                return true;
            }
        }).addAndType(19, 20).add(20, new ICondition() { // from class: com.xunmeng.pinduoduo.express.a.b.1
            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                if (b.this.n != null) {
                    return true;
                }
                return false;
            }
        }).build();
        this.aj.add(9999).add(11).add(9998, new ICondition() { // from class: com.xunmeng.pinduoduo.express.a.b.13
            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                if (b.this.n != null) {
                    return false;
                }
                return true;
            }
        }).add(20, new ICondition() { // from class: com.xunmeng.pinduoduo.express.a.b.12
            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                if (b.this.n != null) {
                    return true;
                }
                return false;
            }
        }).build();
        this.am = new Runnable() { // from class: com.xunmeng.pinduoduo.express.a.b.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f14714a;

            @Override // java.lang.Runnable
            public void run() {
                if (!com.android.efix.d.c(new Object[0], this, f14714a, false, 21782).f1422a && b.this.q != null) {
                    com.xunmeng.pinduoduo.express.util.f.b(b.this.q.itemView, false);
                }
            }
        };
        this.an = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.express.a.b.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f14715a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                com.xunmeng.pinduoduo.express.interfaces.c cVar2;
                if (!com.android.efix.d.c(new Object[]{view}, this, f14715a, false, 21786).f1422a && (view.getTag() instanceof Goods)) {
                    Goods goods = (Goods) view.getTag();
                    HashMap hashMap = new HashMap(9);
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "rec_goods_id", goods.goods_id);
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "idx", String.valueOf(goods.realPosition));
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", "67648");
                    NewEventTrackerUtils.appendTrans(hashMap, "p_rec", goods.p_rec);
                    NewEventTrackerUtils.appendTrans(hashMap, "ad", goods.ad);
                    NewEventTrackerUtils.appendTrans(hashMap, "p_search", goods.p_search);
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "list_width", "2");
                    if (b.this.g != null && (cVar2 = b.this.g.get()) != null && !TextUtils.isEmpty(cVar2.getListId())) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "list_id", cVar2.getListId());
                    }
                    EventTrackSafetyUtils.trackEvent(view.getContext(), EventStat.Event.ORDER_GOODS_EXPRESS, hashMap);
                    com.xunmeng.pinduoduo.router.e.n(view.getContext(), goods, hashMap);
                }
            }
        };
        this.r = true;
        this.ao = new Object();
        this.g = new WeakReference<>(cVar);
        this.ad = str2;
        this.ae = aM();
        this.b = z;
        this.U = LayoutInflater.from(cVar.getContext());
        if (!com.xunmeng.pinduoduo.aop_defensor.l.R(str, "chat") && !com.xunmeng.pinduoduo.aop_defensor.l.R(str, "scan_home") && !com.xunmeng.pinduoduo.aop_defensor.l.R(str, "chat_box")) {
            this.S = false;
        } else {
            this.S = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void Q(com.xunmeng.pinduoduo.express.interfaces.c cVar, IDialog iDialog, View view) {
        PermissionManager.requestNotificationPermission(cVar.getContext(), null);
        iDialog.dismiss();
    }

    public void N(ProductListView productListView) {
        this.T = productListView;
    }
}
