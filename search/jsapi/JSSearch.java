package com.xunmeng.pinduoduo.search.jsapi;

import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.app_search_common.history.SearchHistoryModel;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.search.fragment.SearchInputFragment;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class JSSearch {
    private final SearchHistoryModel searchHistoryModel = new SearchHistoryModel();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$delete$1$JSSearch(int i, String str, ICommonCallBack iCommonCallBack, SearchHistoryModel searchHistoryModel) {
        List<String> list;
        if (i == 2) {
            list = searchHistoryModel.getMallHistoryList();
        } else {
            list = searchHistoryModel.get();
        }
        int indexOf = list.indexOf(str);
        if (indexOf == -1) {
            iCommonCallBack.invoke(60003, null);
            return;
        }
        searchHistoryModel.deleteGoodsItem(indexOf);
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void clear(BridgeRequest bridgeRequest, final ICommonCallBack<JSONObject> iCommonCallBack) {
        String str;
        if (bridgeRequest == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject data = bridgeRequest.getData();
        if (data == null) {
            iCommonCallBack.invoke(60003, null);
            return;
        }
        final int optInt = data.optInt("type", -1);
        String optString = data.optString(Consts.PAGE_SOURCE);
        if (!TextUtils.isEmpty(optString) && optInt != -1) {
            this.searchHistoryModel.bindContext(bridgeRequest.getContext());
            SearchHistoryModel searchHistoryModel = this.searchHistoryModel;
            if (SearchInputFragment.P(optString)) {
                str = "C0DF4AB11EA3CF51B836F72E31098AA9";
            } else {
                str = "search_view_" + optString;
            }
            searchHistoryModel.setCacheKey(str);
            this.searchHistoryModel.readFromCache(new com.xunmeng.pinduoduo.app_search_common.d.a(optInt, iCommonCallBack) { // from class: com.xunmeng.pinduoduo.search.jsapi.e
                private final int b;
                private final ICommonCallBack c;

                @Override // com.xunmeng.pinduoduo.app_search_common.d.a
                public void a(SearchHistoryModel searchHistoryModel2) {
                    JSSearch.lambda$clear$3$JSSearch(this.b, this.c, searchHistoryModel2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = optInt;
                    this.c = iCommonCallBack;
                }
            });
            return;
        }
        iCommonCallBack.invoke(60003, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void delete(BridgeRequest bridgeRequest, final ICommonCallBack<JSONObject> iCommonCallBack) {
        String str;
        if (bridgeRequest == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject data = bridgeRequest.getData();
        if (data == null) {
            iCommonCallBack.invoke(60003, null);
            return;
        }
        final String optString = data.optString(PayChannel.IconContentVO.TYPE_TEXT);
        String optString2 = data.optString(Consts.PAGE_SOURCE);
        final int optInt = data.optInt("type", -1);
        if (!TextUtils.isEmpty(optString2) && !TextUtils.isEmpty(optString) && optInt != -1) {
            this.searchHistoryModel.bindContext(bridgeRequest.getContext());
            SearchHistoryModel searchHistoryModel = this.searchHistoryModel;
            if (SearchInputFragment.P(optString2)) {
                str = "C0DF4AB11EA3CF51B836F72E31098AA9";
            } else {
                str = "search_view_" + optString2;
            }
            searchHistoryModel.setCacheKey(str);
            this.searchHistoryModel.readFromCache(new com.xunmeng.pinduoduo.app_search_common.d.a(optInt, optString, iCommonCallBack) { // from class: com.xunmeng.pinduoduo.search.jsapi.c
                private final int b;
                private final String c;
                private final ICommonCallBack d;

                @Override // com.xunmeng.pinduoduo.app_search_common.d.a
                public void a(SearchHistoryModel searchHistoryModel2) {
                    JSSearch.lambda$delete$1$JSSearch(this.b, this.c, this.d, searchHistoryModel2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = optInt;
                    this.c = optString;
                    this.d = iCommonCallBack;
                }
            });
            return;
        }
        iCommonCallBack.invoke(60003, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void query(BridgeRequest bridgeRequest, final ICommonCallBack<JSONObject> iCommonCallBack) {
        String str;
        if (bridgeRequest == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject data = bridgeRequest.getData();
        if (data == null) {
            iCommonCallBack.invoke(60003, null);
            return;
        }
        String optString = data.optString(Consts.PAGE_SOURCE);
        final int optInt = data.optInt("type", -1);
        if (!TextUtils.isEmpty(optString) && optInt != -1) {
            this.searchHistoryModel.bindContext(bridgeRequest.getContext());
            SearchHistoryModel searchHistoryModel = this.searchHistoryModel;
            if (SearchInputFragment.P(optString)) {
                str = "C0DF4AB11EA3CF51B836F72E31098AA9";
            } else {
                str = "search_view_" + optString;
            }
            searchHistoryModel.setCacheKey(str);
            this.searchHistoryModel.readFromCache(new com.xunmeng.pinduoduo.app_search_common.d.a(optInt, iCommonCallBack) { // from class: com.xunmeng.pinduoduo.search.jsapi.d
                private final int b;
                private final ICommonCallBack c;

                @Override // com.xunmeng.pinduoduo.app_search_common.d.a
                public void a(SearchHistoryModel searchHistoryModel2) {
                    JSSearch.lambda$query$2$JSSearch(this.b, this.c, searchHistoryModel2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = optInt;
                    this.c = iCommonCallBack;
                }
            });
            return;
        }
        iCommonCallBack.invoke(60003, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void update(BridgeRequest bridgeRequest, final ICommonCallBack<JSONObject> iCommonCallBack) {
        String str;
        if (bridgeRequest == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject data = bridgeRequest.getData();
        if (data == null) {
            iCommonCallBack.invoke(60003, null);
            return;
        }
        final String optString = data.optString(PayChannel.IconContentVO.TYPE_TEXT);
        String optString2 = data.optString(Consts.PAGE_SOURCE);
        final int optInt = data.optInt("type", -1);
        if (!TextUtils.isEmpty(optString2) && !TextUtils.isEmpty(optString) && optInt != -1) {
            this.searchHistoryModel.bindContext(bridgeRequest.getContext());
            SearchHistoryModel searchHistoryModel = this.searchHistoryModel;
            if (SearchInputFragment.P(optString2)) {
                str = "C0DF4AB11EA3CF51B836F72E31098AA9";
            } else {
                str = "search_view_" + optString2;
            }
            searchHistoryModel.setCacheKey(str);
            this.searchHistoryModel.readFromCache(new com.xunmeng.pinduoduo.app_search_common.d.a(optString, optInt, iCommonCallBack) { // from class: com.xunmeng.pinduoduo.search.jsapi.b
                private final String b;
                private final int c;
                private final ICommonCallBack d;

                @Override // com.xunmeng.pinduoduo.app_search_common.d.a
                public void a(SearchHistoryModel searchHistoryModel2) {
                    JSSearch.lambda$update$0$JSSearch(this.b, this.c, this.d, searchHistoryModel2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = optString;
                    this.c = optInt;
                    this.d = iCommonCallBack;
                }
            });
            return;
        }
        iCommonCallBack.invoke(60003, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$clear$3$JSSearch(int i, ICommonCallBack iCommonCallBack, SearchHistoryModel searchHistoryModel) {
        if (i == 2) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Lt", "0");
            searchHistoryModel.clearMallHistory();
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Lu", "0");
            searchHistoryModel.clear();
        }
        iCommonCallBack.invoke(0, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$query$2$JSSearch(int i, ICommonCallBack iCommonCallBack, SearchHistoryModel searchHistoryModel) {
        List<String> list;
        JSONObject jSONObject = new JSONObject();
        try {
            if (i == 2) {
                list = searchHistoryModel.getMallHistoryList();
            } else {
                list = searchHistoryModel.get();
            }
            jSONObject.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, new JSONArray((Collection) list));
            iCommonCallBack.invoke(0, jSONObject);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
            PLog.e("JSSearch", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$update$0$JSSearch(String str, int i, ICommonCallBack iCommonCallBack, SearchHistoryModel searchHistoryModel) {
        searchHistoryModel.add(str, str, i);
        iCommonCallBack.invoke(0, null);
    }
}
