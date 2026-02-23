package com.xunmeng.pinduoduo.router.pinbridge;

import android.content.Intent;
import android.os.Bundle;
import com.aimi.android.common.callback.ICommonCallBack;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.entity.AddressEntity;
import com.xunmeng.pinduoduo.interfaces.g;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d implements com.xunmeng.pinduoduo.web.o.a {

    /* renamed from: a  reason: collision with root package name */
    private g f20036a;

    @Override // com.xunmeng.pinduoduo.web.o.a
    public void onResult(int i, int i2, Intent intent) {
        ICommonCallBack callbackFromKey = this.f20036a.getCallbackFromKey("am_forward");
        String str = com.pushsdk.a.d;
        if (i2 == -1) {
            if (intent == null) {
                return;
            }
            if (intent.hasExtra("select_address")) {
                AddressEntity addressEntity = (AddressEntity) j.n(intent).get("result");
                List<AddressEntity> list = (List) j.n(intent).get("address");
                int i3 = j.n(intent).getInt("address_gift_status", 0);
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject = new JSONObject();
                if (callbackFromKey != null) {
                    if (addressEntity != null) {
                        try {
                            str = addressEntity.getAddress_id();
                        } catch (Exception e) {
                            Logger.e("AddressPresenter", e);
                            return;
                        }
                    }
                    jSONObject.put("selected_address_id", str);
                    if (list != null) {
                        for (AddressEntity addressEntity2 : list) {
                            jSONArray.put(new JSONObject(JSONFormatUtils.getGson().toJson(addressEntity2)));
                        }
                        jSONObject.put("addresses", jSONArray);
                    }
                    jSONObject.put("address_gift_status", i3);
                    callbackFromKey.invoke(0, jSONObject);
                }
            } else if (intent.hasExtra("create_address")) {
                AddressEntity addressEntity3 = (AddressEntity) j.n(intent).get("result");
                JSONObject jSONObject2 = new JSONObject();
                if (callbackFromKey != null) {
                    try {
                        jSONObject2.put("operation", 0);
                        jSONObject2.put("address", new JSONObject(JSONFormatUtils.getGson().toJson(addressEntity3)));
                        callbackFromKey.invoke(0, jSONObject2);
                    } catch (Exception e2) {
                        Logger.e("AddressPresenter", e2);
                    }
                }
            }
        } else if (i2 == 0 && intent != null) {
            if (intent.hasExtra("select_address")) {
                Bundle n = j.n(intent);
                if (n == null) {
                    return;
                }
                String string = n.getString("selected_address_id", com.pushsdk.a.d);
                List<AddressEntity> list2 = (List) n.get("address");
                JSONArray jSONArray2 = new JSONArray();
                JSONObject jSONObject3 = new JSONObject();
                if (callbackFromKey != null) {
                    try {
                        jSONObject3.put("selected_address_id", string);
                        for (AddressEntity addressEntity4 : list2) {
                            jSONArray2.put(new JSONObject(JSONFormatUtils.getGson().toJson(addressEntity4)));
                        }
                        jSONObject3.put("addresses", jSONArray2);
                        callbackFromKey.invoke(0, jSONObject3);
                    } catch (Exception e3) {
                        Logger.e("AddressPresenter", e3);
                    }
                }
            } else if (intent.hasExtra("create_address")) {
                JSONObject jSONObject4 = new JSONObject();
                if (callbackFromKey != null) {
                    try {
                        jSONObject4.put("operation", 2);
                        jSONObject4.put("address", com.pushsdk.a.d);
                        callbackFromKey.invoke(0, jSONObject4);
                    } catch (Exception e4) {
                        Logger.e("AddressPresenter", e4);
                    }
                }
            }
        }
    }

    public d(g gVar) {
        this.f20036a = gVar;
    }
}
