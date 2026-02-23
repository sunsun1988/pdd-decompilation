package com.xunmeng.pinduoduo.app_address_lego;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.hybrid.module.AMNotification;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_address.d;
import com.xunmeng.pinduoduo.app_address_lego.CreateLegoAddressActivity;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.v;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.AddressEntity;
import com.xunmeng.pinduoduo.entity.AreaNewEntity;
import com.xunmeng.pinduoduo.interfaces.IRegionService;
import com.xunmeng.pinduoduo.lego.service.ILegoFactory;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class CreateLegoAddressActivity extends BaseActivity {
    private static final String w = "CreateLegoAddressActivity";
    private d.a B;
    private com.xunmeng.pinduoduo.app_address.a.a C;
    private View F;
    private String J;
    private ILegoFactory y;
    @EventTrackInfo(key = "address_id")
    private String addressId = com.pushsdk.a.d;
    private boolean x = false;
    private int z = -1;
    private boolean A = false;
    private final String D = "PDDNewAddressUpdataUINotificationKey";
    private final String E = "PDDAddressApplicationEnterForegroundNotificationKey";
    private String G = "添加收货地址";
    private AddressEntity H = null;
    private int I = 0;
    private IRegionService.b K = new IRegionService.b() { // from class: com.xunmeng.pinduoduo.app_address_lego.CreateLegoAddressActivity.1
        @Override // com.xunmeng.pinduoduo.interfaces.IRegionService.b
        public void b(AreaNewEntity areaNewEntity) {
            if (areaNewEntity == null) {
                return;
            }
            CreateLegoAddressActivity.this.B.a(areaNewEntity.getChildren());
        }

        @Override // com.xunmeng.pinduoduo.interfaces.IRegionService.b
        public void c(String str, String str2) {
            if (CreateLegoAddressActivity.this.B != null) {
                CreateLegoAddressActivity.this.B.c(str).d(str2);
            }
        }
    };

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_address_lego.CreateLegoAddressActivity$3  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass3 implements DialogInterface.OnDismissListener {
        AnonymousClass3() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b() {
            CreateLegoAddressActivity.this.A = false;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            String str = CreateLegoAddressActivity.w;
            Logger.logI(str, "onDismiss pickerClick " + CreateLegoAddressActivity.this.A, "0");
            if (CreateLegoAddressActivity.this.A) {
                ThreadPool.getInstance().postDelayTaskWithView(CreateLegoAddressActivity.this.F, ThreadBiz.Checkout, "CreateLegoAddressActivity#initAddressWindow", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_address_lego.f

                    /* renamed from: a  reason: collision with root package name */
                    private final CreateLegoAddressActivity.AnonymousClass3 f6828a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f6828a.b();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f6828a = this;
                    }
                }, 100L);
            }
        }
    }

    private com.xunmeng.pinduoduo.app_address.a.a aA() {
        if (this.C == null) {
            this.C = new com.xunmeng.pinduoduo.app_address.a.a() { // from class: com.xunmeng.pinduoduo.app_address_lego.CreateLegoAddressActivity.4
                @Override // com.xunmeng.pinduoduo.app_address.a.a
                public void a(AreaNewEntity areaNewEntity, AreaNewEntity areaNewEntity2, AreaNewEntity areaNewEntity3) {
                    ArrayList arrayList = new ArrayList();
                    if (areaNewEntity != null) {
                        arrayList.add(areaNewEntity);
                    }
                    if (areaNewEntity2 != null) {
                        arrayList.add(areaNewEntity2);
                    }
                    if (areaNewEntity3 != null) {
                        arrayList.add(areaNewEntity3);
                    }
                    JSONObject jSONObject = new JSONObject();
                    JSONObject as = CreateLegoAddressActivity.this.as();
                    try {
                        as.put("regions_data", new JSONArray(JSONFormatUtils.toJson(arrayList)));
                        jSONObject.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, as);
                    } catch (Exception e) {
                        com.xunmeng.pinduoduo.app_address_lego.a.b.b(CreateLegoAddressActivity.w + "_getOnAreaSelectListener.onSelect: " + e.toString());
                        Logger.e(CreateLegoAddressActivity.w, e);
                    }
                    AMNotification.get().broadcast("PDDNewAddressUpdataUINotificationKey", jSONObject);
                }
            };
        }
        return this.C;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject as() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("title", this.G);
            AddressEntity addressEntity = this.H;
            if (addressEntity != null) {
                jSONObject.put("address", k.a(JSONFormatUtils.toJson(addressEntity)));
            }
        } catch (JSONException e) {
            StringBuilder sb = new StringBuilder();
            String str = w;
            sb.append(str);
            sb.append("_getLegoParams: ");
            sb.append(e.toString());
            com.xunmeng.pinduoduo.app_address_lego.a.b.b(sb.toString());
            Logger.e(str, e);
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void av(JSONObject jSONObject) {
        int optInt = jSONObject.optInt("operation");
        AddressEntity addressEntity = (AddressEntity) JSONFormatUtils.fromJson(jSONObject.optJSONObject("address"), AddressEntity.class);
        String optString = jSONObject.optString("default_id");
        Intent intent = new Intent();
        if (optInt == 2) {
            intent.putExtra("create_address", "create_address");
            setResult(0, intent);
            return;
        }
        j.o(intent, "result", addressEntity);
        intent.putExtra("default_id", optString);
        intent.putExtra("fromFlag", this.z);
        if (optInt == 0) {
            intent.putExtra("create_address", "create_address");
        } else if (optInt == 1 && addressEntity != null) {
            intent.putExtra("address_snapshot_id", addressEntity.getAddressSnapshotId());
        }
        setResult(-1, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aw(JSONObject jSONObject) {
        ay((ArrayList) JSONFormatUtils.fromJson2List(jSONObject.optString("selected_regions"), AreaNewEntity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ax(JSONObject jSONObject) {
        EventStat.Op op;
        boolean optBoolean = jSONObject.optBoolean("is_click");
        JSONObject optJSONObject = jSONObject.optJSONObject("track_data");
        if (optBoolean) {
            op = EventStat.Op.CLICK;
        } else {
            op = EventStat.Op.IMPR;
        }
        EventTrackSafetyUtils.trackEvent(this, EventWrapper.wrap(op), JSONFormatUtils.json2Map(optJSONObject));
    }

    private void ay(final ArrayList<AreaNewEntity> arrayList) {
        if (arrayList == null) {
            return;
        }
        if (a() || aa.a()) {
            Logger.logI(w, "\u0005\u00071Yr", "0");
            this.A = true;
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Checkout).postDelayed("CreateAddressActivity#showAddressPickDialog", new Runnable(this, arrayList) { // from class: com.xunmeng.pinduoduo.app_address_lego.e

                /* renamed from: a  reason: collision with root package name */
                private final CreateLegoAddressActivity f6827a;
                private final ArrayList b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f6827a.b(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f6827a = this;
                    this.b = arrayList;
                }
            }, 100L);
        }
    }

    public boolean a() {
        d.a aVar = this.B;
        if (aVar != null && !aVar.g()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intent = new Intent();
        intent.putExtra("create_address", "create_address");
        setResult(0, intent);
        finish();
        overridePendingTransition(0, 0);
        super.onBackPressed();
    }

    private void ar() {
        Intent intent = getIntent();
        if (intent != null) {
            this.z = j.b(intent, "fromFlag", -1);
            Map<String, String> map = (Map) j.i(intent, BaseFragment.EXTRA_KEY_REFERER);
            if (map != null) {
                if (l.R("true", l.h(map, BaseFragment.EXTRA_REUSE_PAGE_CONTEXT))) {
                    if (this.ag == null) {
                        this.ag = new HashMap();
                    }
                    this.ag.clear();
                    map.remove(BaseFragment.EXTRA_REUSE_PAGE_CONTEXT);
                    this.ag.putAll(map);
                    this.x = true;
                } else {
                    initReferPageContext(map);
                }
            }
            String f = j.f(intent, "address_toast");
            this.G = j.f(intent, "address_title");
            this.J = j.f(intent, "oc_locationId");
            if (this.z == 0) {
                this.I = j.b(intent, "addresses_size", 0);
            }
            if (this.z == 1) {
                this.H = (AddressEntity) j.i(intent, "AddressEntity");
            }
            if (!TextUtils.isEmpty(f)) {
                ActivityToastUtil.showLongActivityToast(this, f);
            }
        }
    }

    private void at() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Fragment findFragmentById = supportFragmentManager.findFragmentById(R.id.pdd_res_0x7f090ced);
        if (g.b() && findFragmentById != null) {
            supportFragmentManager.beginTransaction().remove(findFragmentById).commit();
        }
        JSONObject as = as();
        try {
            as.put("first_load_lego", true);
            if (this.z == 0 && this.I == 0) {
                as.put("isFirstAddress", true);
                if (!TextUtils.isEmpty(this.J)) {
                    as.put("oc_locationId", this.J);
                }
            }
        } catch (JSONException e) {
            Logger.e(w, e);
        }
        ILegoFactory iLegoFactory = (ILegoFactory) Router.build("LegoFactory").getModuleService(ILegoFactory.class);
        this.y = iLegoFactory;
        iLegoFactory.url("pdd_new_address_lego.html?lego_minversion=5.75.0&lego_ssr_api=%2Fapi%2Fpdd_order_v2%2Fget_config%2Fpdd_new_address_lego&lego_type=v8&rp=0&lego_style=1").data(as).customAction(2090, new com.xunmeng.pinduoduo.lego.v8.g.b() { // from class: com.xunmeng.pinduoduo.app_address_lego.CreateLegoAddressActivity.2
            @Override // com.xunmeng.pinduoduo.lego.v8.g.b
            public Object a(List list, Context context) throws Exception {
                if (!list.isEmpty() && list.size() >= 2) {
                    int i = -1;
                    JSONObject jSONObject = new JSONObject();
                    Object a2 = com.xunmeng.el.v8.c.a.a((Parser.Node) list.get(0));
                    Object b = com.xunmeng.el.v8.c.a.b((Parser.Node) list.get(1), true);
                    if (a2 instanceof Long) {
                        i = ((Long) a2).intValue();
                    }
                    if (b instanceof JSONObject) {
                        jSONObject = (JSONObject) b;
                    }
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i == 4) {
                                    CreateLegoAddressActivity.this.ax(jSONObject);
                                }
                            } else {
                                CreateLegoAddressActivity.this.aw(jSONObject);
                            }
                        } else {
                            CreateLegoAddressActivity.this.av(jSONObject);
                        }
                    } else {
                        CreateLegoAddressActivity.this.au();
                    }
                    return null;
                }
                com.xunmeng.pinduoduo.app_address_lego.a.b.a(CreateLegoAddressActivity.w + "_initDataAndView_execute_arguments");
                return null;
            }
        }).loadInto(this, supportFragmentManager, R.id.pdd_res_0x7f090ced);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void au() {
        finish();
        v.a(this, this.F);
        overridePendingTransition(0, 0);
    }

    private void az() {
        d.a f = com.xunmeng.pinduoduo.app_address.d.f(this);
        this.B = f;
        f.e(aA());
        this.B.i(true);
        this.B.h(new AnonymousClass3());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(ArrayList arrayList) {
        if (!isFinishing() && this.B != null) {
            if (l.v(arrayList) >= 3) {
                this.B.b((AreaNewEntity) l.z(arrayList, 0), (AreaNewEntity) l.z(arrayList, 1), (AreaNewEntity) l.z(arrayList, 2)).f();
            } else {
                this.B.b(new AreaNewEntity(), new AreaNewEntity(), new AreaNewEntity()).f();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, com.aimi.android.common.interfaces.c
    public Map<String, String> getPageContext() {
        this.af = super.getPageContext();
        if (this.x) {
            this.af.putAll(getReferPageContext());
        }
        return this.af;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.pdd_res_0x7f0c008a);
        if (com.xunmeng.pinduoduo.app_address.b.c()) {
            ITracker.error().e(30001).d(8).l();
        }
        try {
            ar();
        } catch (Exception e) {
            com.xunmeng.pinduoduo.app_address_lego.a.b.b(w + "_initData: " + e.toString());
            Logger.e(w, e);
        }
        this.F = findViewById(R.id.pdd_res_0x7f090db5);
        az();
        at();
        ((IRegionService) Router.build("region_service").getModuleService(IRegionService.class)).getRegion(this.K);
        com.xunmeng.pdd_av_foundation.a.a.c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.xunmeng.pdd_av_foundation.a.a.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Checkout).postDelayed("CreateAddressActivity#analyzeAddressFromClipboard", new Runnable() { // from class: com.xunmeng.pinduoduo.app_address_lego.CreateLegoAddressActivity.5
            @Override // java.lang.Runnable
            public void run() {
                AMNotification.get().broadcast("PDDAddressApplicationEnterForegroundNotificationKey", com.pushsdk.a.d);
            }
        }, 800L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        com.xunmeng.pdd_av_foundation.a.a.e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.xunmeng.pdd_av_foundation.a.a.f();
    }
}
