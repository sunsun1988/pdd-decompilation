package com.xunmeng.pinduoduo.comment.c;

import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.hybrid.module.AMNotification;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.comment.a.f;
import com.xunmeng.pinduoduo.comment.entity.CommentBaseMessage;
import com.xunmeng.pinduoduo.comment.entity.CommentCacheData;
import com.xunmeng.pinduoduo.comment.entity.CommentPageData;
import com.xunmeng.pinduoduo.comment_base.WorksTrackData;
import com.xunmeng.pinduoduo.comment_base.extension.CommentGoodsEntity;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.upload_base.entity.SelectVideoEntity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    private CommentPageData U;
    private CommentGoodsEntity V;
    private List<String> W;
    private List<String> X;
    private SelectVideoEntity Y;
    private String Z;
    private Pair<Integer, Integer> aa;
    private boolean ab;
    private CommentCacheData ad;
    private final com.xunmeng.pinduoduo.comment_base.extension.a T = new com.xunmeng.pinduoduo.comment_base.extension.a();
    private int ac = 0;

    /* renamed from: a  reason: collision with root package name */
    protected final Map<String, WorksTrackData> f13456a = new HashMap();

    public void K(List<String> list, List<String> list2, List<WorksTrackData> list3) {
        for (int i = 0; i < l.u(list); i++) {
            String str = (String) l.y(list, i);
            WorksTrackData worksTrackData = (WorksTrackData) l.y(list3, i);
            if (worksTrackData != null && this.f13456a.containsKey(str)) {
                this.f13456a.remove(str);
                l.I(this.f13456a, worksTrackData.getWorkId(), worksTrackData);
            }
        }
        List<String> list4 = this.W;
        if (list4 != null) {
            list4.clear();
            this.W.addAll(list2);
        }
    }

    public void u() {
        this.Y = null;
    }

    private List<String> ae(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            String str = (String) V.next();
            if (str != null && !str.contains(".mp4")) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    private List<String> af(List<CommentBaseMessage> list) {
        ArrayList arrayList = new ArrayList();
        if (l.u(list) > 0) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                arrayList.add(((CommentBaseMessage) V.next()).getContent());
            }
        }
        return arrayList;
    }

    private void ag(CommentBaseMessage commentBaseMessage) {
        if (commentBaseMessage == null) {
            return;
        }
        this.Y = new SelectVideoEntity(commentBaseMessage.getContent(), commentBaseMessage.getDuration(), commentBaseMessage.getMusicId());
    }

    public boolean B() {
        if (this.V == null) {
            return false;
        }
        if (com.xunmeng.pinduoduo.comment.f.a.N()) {
            if (!this.V.isExpertValid() || !this.V.isValidComment(x(), l.u(o()) + t())) {
                return false;
            }
            return true;
        } else if (!this.V.isExpertValid() || !this.V.isValidComment(l.m(w()), l.u(o()) + t())) {
            return false;
        } else {
            return true;
        }
    }

    public Pair<Integer, Integer> C() {
        if (this.aa == null) {
            this.aa = Pair.create(Integer.valueOf(ScreenUtil.getDisplayWidth()), Integer.valueOf(ScreenUtil.getDisplayHeight()));
        }
        return this.aa;
    }

    public void E(List<CommentBaseMessage> list, CommentBaseMessage commentBaseMessage) {
        for (String str : this.f13456a.keySet()) {
            WorksTrackData worksTrackData = (WorksTrackData) l.h(this.f13456a, str);
            if (worksTrackData != null) {
                if (commentBaseMessage != null && TextUtils.equals(commentBaseMessage.getContent(), str)) {
                    worksTrackData.setUrl(commentBaseMessage.getUrl());
                } else {
                    Iterator V = l.V(list);
                    while (true) {
                        if (!V.hasNext()) {
                            break;
                        }
                        CommentBaseMessage commentBaseMessage2 = (CommentBaseMessage) V.next();
                        if (commentBaseMessage2 != null && TextUtils.equals(commentBaseMessage2.getContent(), str)) {
                            worksTrackData.setUrl(commentBaseMessage2.getUrl());
                            break;
                        }
                    }
                }
            }
        }
    }

    public String G(String str) {
        JSONArray jSONArray = new JSONArray();
        if (TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007386", "0");
            return jSONArray.toString();
        }
        WorksTrackData worksTrackData = (WorksTrackData) l.h(this.f13456a, str);
        if (worksTrackData == null) {
            return jSONArray.toString();
        }
        JSONObject jSONObject = null;
        try {
            jSONObject = k.a(JSONFormatUtils.toJson(worksTrackData));
        } catch (JSONException e) {
            Logger.e("OrderCommentModel", e);
        }
        jSONArray.put(jSONObject);
        return jSONArray.toString();
    }

    public String H(List<String> list) {
        JSONArray jSONArray = new JSONArray();
        if (l.u(list) <= 0) {
            return jSONArray.toString();
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            WorksTrackData worksTrackData = (WorksTrackData) l.h(this.f13456a, (String) V.next());
            if (worksTrackData != null) {
                JSONObject jSONObject = null;
                try {
                    jSONObject = k.a(JSONFormatUtils.toJson(worksTrackData));
                } catch (JSONException e) {
                    Logger.e("OrderCommentModel", e);
                }
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray.toString();
    }

    public void J(WorksTrackData worksTrackData, SelectVideoEntity selectVideoEntity, String str) {
        this.Y = selectVideoEntity;
        if (worksTrackData != null && !TextUtils.isEmpty(str) && this.f13456a.containsKey(str)) {
            this.f13456a.remove(str);
            l.I(this.f13456a, selectVideoEntity.getPath(), worksTrackData);
        }
    }

    public String M() {
        JSONArray jSONArray = new JSONArray();
        try {
            for (String str : this.f13456a.keySet()) {
                JSONObject a2 = k.a(JSONFormatUtils.toJson((WorksTrackData) l.h(this.f13456a, str)));
                JSONObject optJSONObject = a2.optJSONObject("extra_params");
                if (optJSONObject != null) {
                    Iterator<String> keys = optJSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        a2.put(next, optJSONObject.optString(next));
                    }
                    a2.remove("extra_params");
                }
                jSONArray.put(a2);
            }
        } catch (JSONException e) {
            Logger.e("OrderCommentModel", e);
        }
        return jSONArray.toString();
    }

    public JSONObject O(JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cat_id", k().getCatId());
            jSONObject2.put("goods_name", k().getGoodsName());
            jSONObject2.put("goods_desc", k().getGoodsDesc());
            jSONObject2.put("goods_id", k().getGoodsId());
            jSONObject2.put("image_url", k().getImageUrl());
            jSONObject2.put("min_group_price", k().getMinGroupPrice());
            jSONObject2.put("min_on_sale_group_price", k().getMinOnSaleGroupPrice());
            jSONObject2.put("sold_quantity", k().getSoldQuantity());
            jSONObject.put("goods_info", jSONObject2);
            jSONObject.put("review_id", this.Z);
            jSONObject.put("goods_Id", k().getGoodsId());
            jSONObject.put("is_addition", this.T.c);
            return jSONObject;
        } catch (JSONException e) {
            Logger.e("OrderCommentModel", e);
            return jSONObject;
        }
    }

    public void Q() {
        if (com.xunmeng.pinduoduo.comment.f.a.M() && !TextUtils.isEmpty(n().payAfterUse)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("pay_after_use", n().payAfterUse);
            } catch (JSONException e) {
                Logger.e("OrderCommentModel", e);
            }
            AMNotification.get().broadcast("pdd_comment_exit_pay_after_use", jSONObject);
            Message0 message0 = new Message0("pdd_comment_exit_pay_after_use");
            message0.payload = jSONObject;
            MessageCenter.getInstance().send(message0);
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("order_sn", n().orderSn);
            jSONObject2.put("goods_id", k().getGoodsId());
        } catch (JSONException e2) {
            Logger.logI("OrderCommentModel", Log.getStackTraceString(e2), "0");
        }
        Logger.logI("OrderCommentModel", "notifyCommentBackToH5AndNative.param=" + jSONObject2.toString(), "0");
        AMNotification.get().broadcast("exit_comment_notify", jSONObject2);
        Message0 message02 = new Message0("exit_comment_notify");
        message02.payload = jSONObject2;
        MessageCenter.getInstance().send(message02);
    }

    public void d(CommentCacheData commentCacheData) {
        this.ad = commentCacheData;
        this.T.i = commentCacheData.getComprehensiveRating();
        this.T.g = commentCacheData.comment;
        ag(commentCacheData.videoInfo);
        this.W = af(commentCacheData.getImageInfo());
        this.ab = true;
        this.f13456a.putAll(commentCacheData.mWorksTrackMap);
    }

    public boolean i() {
        if (this.ac == 1) {
            return true;
        }
        return false;
    }

    public CommentGoodsEntity k() {
        if (this.V == null) {
            this.V = new CommentGoodsEntity();
        }
        return this.V;
    }

    public void m(CommentGoodsEntity commentGoodsEntity) {
        this.V = commentGoodsEntity;
        this.T.o = commentGoodsEntity.getReward().getType();
        if (com.xunmeng.pinduoduo.comment.f.a.J()) {
            this.T.j = commentGoodsEntity.phraseType;
        } else {
            this.T.j = commentGoodsEntity.isGuide() ? 1 : 0;
        }
        this.T.s = commentGoodsEntity.getPxqInfo().f13771a;
    }

    public CommentPageData n() {
        if (this.U == null) {
            this.U = new CommentPageData();
        }
        return this.U;
    }

    public List<String> o() {
        if (this.W == null) {
            this.W = new ArrayList();
        }
        return this.W;
    }

    public List<String> p() {
        if (this.X == null) {
            this.X = new ArrayList();
        }
        return this.X;
    }

    public int t() {
        if (this.Y != null) {
            return 1;
        }
        return 0;
    }

    public String w() {
        if (this.T.g == null) {
            this.T.g = com.pushsdk.a.d;
        }
        return this.T.g;
    }

    public int x() {
        if (this.T.g == null) {
            this.T.g = com.pushsdk.a.d;
        }
        return l.m(StringUtil.removeBlanks(this.T.g));
    }

    public void y(String str) {
        this.T.g = str;
    }

    public void D(int i, int i2) {
        this.aa = Pair.create(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public void F(List<WorksTrackData> list, List<String> list2) {
        int min = Math.min(l.u(list), l.u(list2));
        for (int i = 0; i < min; i++) {
            l.I(this.f13456a, (String) l.y(list2, i), (WorksTrackData) l.y(list, i));
        }
        a.c().pageElSn(3379274).append("works", H(list2)).click().track();
    }

    public void I(List<WorksTrackData> list, SelectVideoEntity selectVideoEntity) {
        Iterator V = l.V(list);
        while (V.hasNext()) {
            WorksTrackData worksTrackData = (WorksTrackData) V.next();
            if (worksTrackData != null && TextUtils.equals(selectVideoEntity.getPath(), worksTrackData.getWorkId())) {
                l.I(this.f13456a, selectVideoEntity.getPath(), worksTrackData);
                a.c().pageElSn(3379274).append("works", G(selectVideoEntity.getPath())).click().track();
                return;
            }
        }
    }

    public void N(StringBuilder sb, StringBuilder sb2, List<String> list) {
        Iterator V = l.V(list);
        boolean z = true;
        while (V.hasNext()) {
            WorksTrackData worksTrackData = (WorksTrackData) l.h(this.f13456a, (String) V.next());
            if (worksTrackData != null) {
                if (!z) {
                    sb.append(",");
                    sb2.append(",");
                }
                sb.append(worksTrackData.getMotionId());
                sb2.append(worksTrackData.getMotionType());
                z = false;
            }
        }
    }

    public void P(JSONObject jSONObject) {
        JSONObject O = O(jSONObject);
        Logger.logI(com.pushsdk.a.d, "\u0005\u000738J\u0005\u0007%s", "0", O.toString());
        AMNotification.get().broadcast("update_comment_notify", O);
        Message0 message0 = new Message0("update_comment_notify");
        message0.payload = O;
        MessageCenter.getInstance().send(message0);
    }

    public boolean b(ForwardProps forwardProps) {
        String str;
        String props = forwardProps.getProps();
        if (!TextUtils.isEmpty(props)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000737q\u0005\u0007%s", "0", props);
            CommentPageData commentPageData = (CommentPageData) JSONFormatUtils.fromJson(props, CommentPageData.class);
            this.U = commentPageData;
            if (commentPageData != null) {
                a.b(commentPageData.orderSn);
                this.T.e = this.U.goodsId;
                this.T.f = this.U.orderSn;
                this.T.h = this.U.requireId;
                this.T.d = this.U.reviewSource;
                this.T.t = this.U.videoSongId;
                this.W = JSONFormatUtils.fromJson2List(this.U.selectedPicList, String.class);
                this.X = ae(JSONFormatUtils.fromJson2List(this.U.originSelectedPicPath, String.class));
                this.Y = (SelectVideoEntity) JSONFormatUtils.fromJson(this.U.selectedVideo, SelectVideoEntity.class);
                List<WorksTrackData> fromJson2List = JSONFormatUtils.fromJson2List(this.U.worksTrackList, WorksTrackData.class);
                F(fromJson2List, this.W);
                SelectVideoEntity selectVideoEntity = this.Y;
                if (selectVideoEntity != null) {
                    I(fromJson2List, selectVideoEntity);
                }
                if (this.Y != null || this.W != null) {
                    this.ab = false;
                }
                com.xunmeng.pinduoduo.comment_base.extension.a aVar = this.T;
                if (this.ac == 1) {
                    str = "95703";
                } else if (aVar.c) {
                    str = "10042";
                } else {
                    str = "10022";
                }
                aVar.f13775a = str;
                return true;
            }
            HashMap hashMap = new HashMap();
            l.I(hashMap, "error_info", "comment page param parse error");
            l.I(hashMap, "error_detail", props);
            EventTrackSafetyUtils.trackError(NewBaseApplication.getContext(), 10054, hashMap);
        }
        return false;
    }

    public void c() {
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("comment.initial_ratings", "0");
        int i = 0;
        Logger.logI(com.pushsdk.a.d, "\u0005\u000737s\u0005\u0007%s", "0", y);
        int a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(y);
        if (a2 >= 0 && a2 <= 5) {
            i = a2;
        }
        this.T.i = i;
    }

    public boolean h() {
        if (!TextUtils.isEmpty(n().goodsId) && !l.R("0", n().goodsId)) {
            return true;
        }
        return false;
    }

    public boolean l() {
        if (k().getExpertStatus() == 3) {
            return true;
        }
        return false;
    }

    public void q(List<String> list) {
        p().addAll(list);
    }

    public void r(List<String> list) {
        o().addAll(list);
        if (l.u(o()) + t() > f.b && l.u(list) > (f.b - t()) + 1) {
            list.subList((f.b - t()) + 1, l.u(list)).clear();
        }
    }

    public void s(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int indexOf = o().indexOf(str);
        o().remove(str);
        if (indexOf >= 0 && indexOf < l.u(p())) {
            p().remove(indexOf);
        }
    }

    public void A(String str) {
        this.Z = str;
    }

    public void R(int i) {
        this.ac = i;
    }

    public void g(SelectVideoEntity selectVideoEntity) {
        this.Y = selectVideoEntity;
    }

    public Map<String, WorksTrackData> L() {
        return this.f13456a;
    }

    public int S() {
        return this.ac;
    }

    public CommentCacheData e() {
        return this.ad;
    }

    public boolean f() {
        return this.ab;
    }

    public com.xunmeng.pinduoduo.comment_base.extension.a j() {
        return this.T;
    }

    public SelectVideoEntity v() {
        return this.Y;
    }

    public String z() {
        return this.Z;
    }
}
