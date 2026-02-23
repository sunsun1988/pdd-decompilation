package com.xunmeng.pinduoduo.search.entity;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.app_search_common.entity.MidHintEntity;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.search.entity.a;
import com.xunmeng.pinduoduo.search.entity.f;
import com.xunmeng.pinduoduo.search.entity.header.SearchDirectMallEntity;
import com.xunmeng.pinduoduo.search.entity.header.SearchStarMallAds;
import com.xunmeng.pinduoduo.search.s.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchResponse implements com.xunmeng.pinduoduo.search.k.b {
    public static final int STYLE_LONG_IMAGE = 2;
    public static final int STYLE_NORMAL = 0;
    public static final int STYLE_SINGLE_COLUMN = 1;
    @SerializedName("act_entry")
    private com.xunmeng.pinduoduo.search.entity.header.c actEntry;
    private transient SearchDirectMallEntity brandSiteEntity;
    private transient SearchDirectMallEntity directMallEntity;
    @SerializedName("dynamic_filter_bars")
    private d dynamicFilterBars;
    private int error_code;
    @SerializedName("expansion_list")
    private List<com.xunmeng.pinduoduo.search.f.a.a> expansionList;
    @SerializedName("exposure_ext_idx")
    private int exposureExtIdx;
    private v filter;
    private String flip;
    private transient List<com.xunmeng.pinduoduo.search.f.a> genericInsertEntities;
    @SerializedName("goods_type")
    private int goodsType;
    @SerializedName("header_list")
    private f headerResponse;
    @SerializedName("header_tips")
    private a headerTips;
    @SerializedName("hide_sort_bar")
    private boolean hideSortBar;
    @SerializedName("is_repeated")
    private boolean isAllowDuplicate;
    @SerializedName("last_page")
    private boolean isLastPage;
    private boolean is_black = false;
    private List<com.xunmeng.pinduoduo.search.entity.b.a> items;
    @SerializedName("landing_page")
    private String landingPage;
    private j mPhoneSellListEntity;
    @SerializedName("expansion")
    List<MidHintEntity> midHintEntityList;
    @SerializedName("org")

    /* renamed from: org  reason: collision with root package name */
    private int f20122org;
    private JsonElement p_search;
    private transient long parseEndTime;
    private transient long parseStartTime;
    @SerializedName("pre_load")
    private com.xunmeng.pinduoduo.app_search_common.entity.c preLoad;
    private int q_opt;
    private String qc;
    private String qc2;
    private int qc_level;
    @SerializedName("query_mode")
    private int queryMode;
    private transient com.xunmeng.pinduoduo.search.entity.header.e rebuyRecResponse;
    @SerializedName("rec_title")
    private String recListTitle;
    @SerializedName("rcmd_query")
    private String recQuery;
    @SerializedName("rcmd_query_list")
    private List<l> recommendQueryList;
    @SerializedName("referer_params")
    private String refererParams;
    private transient long requestStartTime;
    @SerializedName("rn")
    private String rn;
    @SerializedName("search_ext")
    private com.xunmeng.pinduoduo.search.entity.a searchExt;
    @SerializedName("search_mall")
    private b searchMall;
    private transient s searchMallAssociate;
    private transient List<SearchDirectMallEntity> searchMallList;
    @SerializedName("ads")
    private SearchStarMallAds searchStarMallAds;
    @SerializedName("special_query")
    private SpecialQuery specialQuery;
    private transient SearchStarMallAds.MallEntity starMallAdsEntity;
    private int style;
    @SerializedName("support_feat")
    private long supportFeat;
    private transient SearchDirectMallEntity talentSiteEntity;
    private long total;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName("items")
        private List<g> b;

        public List<g> a() {
            List<g> list = this.b;
            if (list == null) {
                return Collections.emptyList();
            }
            return list;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b {
        @SerializedName("malls")
        private List<SearchDirectMallEntity> b;

        public List<SearchDirectMallEntity> a() {
            List<SearchDirectMallEntity> list = this.b;
            if (list == null) {
                return Collections.emptyList();
            }
            return list;
        }
    }

    public void asyncParseHeaderList() {
        SearchDynamicViewEntity searchDynamicViewEntity;
        f fVar = this.headerResponse;
        if (fVar == null) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(fVar.b());
        while (V.hasNext()) {
            f.a aVar = (f.a) V.next();
            int c = aVar.c();
            if (c != 4) {
                if (c != 5) {
                    if (c != 13) {
                        if (c != 15) {
                            if (c != 18) {
                                switch (c) {
                                    case 7:
                                        this.directMallEntity = (SearchDirectMallEntity) JSONFormatUtils.fromJson(JSONFormatUtils.toJson(aVar.e()), SearchDirectMallEntity.class);
                                        getSearchMallList().add(this.directMallEntity);
                                        continue;
                                    case 8:
                                        this.brandSiteEntity = (SearchDirectMallEntity) JSONFormatUtils.fromJson(JSONFormatUtils.toJson(aVar.e()), SearchDirectMallEntity.class);
                                        getSearchMallList().add(this.brandSiteEntity);
                                        continue;
                                    case 9:
                                        this.talentSiteEntity = (SearchDirectMallEntity) JSONFormatUtils.fromJson(JSONFormatUtils.toJson(aVar.e()), com.xunmeng.pinduoduo.search.entity.header.d.class);
                                        getSearchMallList().add(this.talentSiteEntity);
                                        continue;
                                    case 10:
                                        this.actEntry = (com.xunmeng.pinduoduo.search.entity.header.c) JSONFormatUtils.fromJson(JSONFormatUtils.toJson(aVar.e()), com.xunmeng.pinduoduo.search.entity.header.c.class);
                                        continue;
                                    case 11:
                                        this.specialQuery = (SpecialQuery) JSONFormatUtils.fromJson(JSONFormatUtils.toJson(aVar.e()), SpecialQuery.class);
                                        continue;
                                }
                            } else if (com.xunmeng.pinduoduo.search.s.u.h() && !z.i() && (searchDynamicViewEntity = (SearchDynamicViewEntity) JSONFormatUtils.fromJson(aVar.e(), SearchDynamicViewEntity.class)) != null) {
                                searchDynamicViewEntity.addBaseExtraData2Data(SearchDynamicViewEntity.LOC_HEADER_AREA, this.rn, this.p_search);
                                aVar.a(searchDynamicViewEntity);
                            }
                        } else {
                            this.mPhoneSellListEntity = (j) JSONFormatUtils.fromJson(aVar.e(), j.class);
                        }
                    } else {
                        this.searchMallAssociate = (s) JSONFormatUtils.fromJson(JSONFormatUtils.toJson(aVar.e()), s.class);
                    }
                } else {
                    this.starMallAdsEntity = (SearchStarMallAds.MallEntity) JSONFormatUtils.fromJson(JSONFormatUtils.toJson(aVar.e()), SearchStarMallAds.MallEntity.class);
                }
            } else {
                this.rebuyRecResponse = (com.xunmeng.pinduoduo.search.entity.header.e) JSONFormatUtils.fromJson(JSONFormatUtils.toJson(aVar.e()), com.xunmeng.pinduoduo.search.entity.header.e.class);
            }
        }
    }

    public boolean enablePriceChange() {
        if (this.goodsType == 1) {
            return true;
        }
        return false;
    }

    public a.C0825a getAddress() {
        com.xunmeng.pinduoduo.search.entity.a aVar = this.searchExt;
        if (aVar != null) {
            return aVar.e();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.search.k.b
    public String getBrandSearchTips() {
        com.xunmeng.pinduoduo.search.entity.a aVar = this.searchExt;
        if (aVar != null) {
            return aVar.c();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.search.k.b
    public com.xunmeng.pinduoduo.search.entity.a.a getFilterTips() {
        com.xunmeng.pinduoduo.search.entity.a aVar = this.searchExt;
        if (aVar != null) {
            return aVar.j();
        }
        return null;
    }

    public List<com.xunmeng.pinduoduo.search.f.a> getGenericInsertEntities() {
        if (this.genericInsertEntities == null) {
            this.genericInsertEntities = new ArrayList();
        }
        List<com.xunmeng.pinduoduo.search.f.a.a> list = this.expansionList;
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.search.f.a aVar = new com.xunmeng.pinduoduo.search.f.a();
                aVar.b((com.xunmeng.pinduoduo.search.f.a.a) V.next());
                this.genericInsertEntities.add(aVar);
            }
        }
        List<MidHintEntity> list2 = this.midHintEntityList;
        if (list2 != null) {
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
            while (V2.hasNext()) {
                MidHintEntity midHintEntity = (MidHintEntity) V2.next();
                com.xunmeng.pinduoduo.search.f.a aVar2 = new com.xunmeng.pinduoduo.search.f.a();
                midHintEntity.setpSearch(this.p_search);
                aVar2.d(midHintEntity);
                this.genericInsertEntities.add(aVar2);
            }
        }
        return this.genericInsertEntities;
    }

    public List<g> getHeaderTipItems() {
        a aVar = this.headerTips;
        if (aVar == null) {
            return Collections.emptyList();
        }
        return aVar.a();
    }

    public List<com.xunmeng.pinduoduo.search.entity.b.a> getItems() {
        if (this.items == null) {
            this.items = new ArrayList();
        }
        return this.items;
    }

    public s getMallHintEntity() {
        s sVar = this.searchMallAssociate;
        if (sVar != null) {
            return sVar;
        }
        com.xunmeng.pinduoduo.search.entity.a aVar = this.searchExt;
        if (aVar == null) {
            return null;
        }
        return aVar.h();
    }

    public int getMinPriceRefreshAb() {
        com.xunmeng.pinduoduo.search.entity.a aVar = this.searchExt;
        if (aVar == null) {
            return 0;
        }
        return aVar.g();
    }

    public int getPrefetchGoodsScene() {
        com.xunmeng.pinduoduo.search.entity.a aVar = this.searchExt;
        if (aVar != null) {
            return aVar.a();
        }
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.search.k.b
    public List<m> getRichSortTips() {
        com.xunmeng.pinduoduo.search.entity.a aVar = this.searchExt;
        if (aVar != null) {
            return aVar.i();
        }
        return null;
    }

    public List<SearchDirectMallEntity> getSearchMallList() {
        if (this.searchMallList == null) {
            this.searchMallList = new ArrayList();
        }
        return this.searchMallList;
    }

    @Override // com.xunmeng.pinduoduo.search.k.b
    public String getSearchTips() {
        com.xunmeng.pinduoduo.search.entity.a aVar = this.searchExt;
        if (aVar != null) {
            return aVar.d();
        }
        return null;
    }

    public boolean hasWebLocalPage() {
        SpecialQuery specialQuery = this.specialQuery;
        if (specialQuery != null && !TextUtils.isEmpty(specialQuery.getWebActivePageUrl())) {
            return true;
        }
        return false;
    }

    public boolean isClickGoodsReport() {
        com.xunmeng.pinduoduo.search.entity.a aVar = this.searchExt;
        if (aVar != null && aVar.f()) {
            return true;
        }
        return false;
    }

    public boolean isHitNewQueryScene() {
        com.xunmeng.pinduoduo.search.entity.a aVar = this.searchExt;
        if (aVar != null && aVar.b() != 0) {
            return false;
        }
        return true;
    }

    public boolean isSearch() {
        if (this.f20122org == 1) {
            return true;
        }
        return false;
    }

    public boolean isXsearch() {
        if (this.f20122org == 2) {
            return true;
        }
        return false;
    }

    public void processElderVersion(SearchResponse searchResponse) {
        this.landingPage = searchResponse.getLandingPage();
        this.items = searchResponse.getItems();
        this.error_code = searchResponse.getError_code();
        this.qc_level = searchResponse.getQc_level();
        this.q_opt = searchResponse.getQ_opt();
        this.qc = searchResponse.getQc();
        this.qc2 = searchResponse.getQc2();
        this.rn = searchResponse.getRn();
        this.preLoad = searchResponse.getPreLoad();
        v filter = searchResponse.getFilter();
        if (filter != null) {
            v vVar = new v();
            this.filter = vVar;
            vVar.setNotShowPrice(filter.isNotShowPrice());
            this.filter.processElderVersion(filter);
            this.filter.setPrice(filter.getPrice());
            this.filter.b(filter.a());
        }
        this.flip = searchResponse.getFlip();
        this.p_search = searchResponse.getP_search();
        this.specialQuery = searchResponse.getSpecialQuery();
        this.isLastPage = searchResponse.isLastPage();
        d dynamicFilterBars = searchResponse.getDynamicFilterBars();
        if (dynamicFilterBars != null) {
            this.dynamicFilterBars = new d();
            List<com.xunmeng.pinduoduo.app_search_common.entity.sort.a> b2 = dynamicFilterBars.b();
            if (b2 != null && com.xunmeng.pinduoduo.aop_defensor.l.u(b2) > 4) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(b2);
                while (V.hasNext()) {
                    if (TextUtils.equals(((com.xunmeng.pinduoduo.app_search_common.entity.sort.a) V.next()).getSearchFilterParam(), "_social")) {
                        V.remove();
                    }
                }
            }
            this.dynamicFilterBars.f(dynamicFilterBars);
        }
        int style = searchResponse.getStyle();
        if (style == 1) {
            style = 0;
        }
        this.style = style;
        this.queryMode = searchResponse.getQueryMode();
        this.recQuery = searchResponse.getRecQuery();
        this.recommendQueryList = searchResponse.getRecommendQueryList();
        this.exposureExtIdx = searchResponse.getExposureExtIdx();
        this.hideSortBar = searchResponse.isHideSortBar();
        this.recListTitle = searchResponse.getRecListTitle();
        this.isAllowDuplicate = searchResponse.isAllowDuplicate();
        this.f20122org = searchResponse.getOrg();
        this.goodsType = searchResponse.getGoodsType();
        this.requestStartTime = searchResponse.getRequestStartTime();
        this.parseStartTime = searchResponse.getParseStartTime();
        this.parseEndTime = searchResponse.getParseEndTime();
    }

    public void setFilter(v vVar) {
        this.filter = vVar;
    }

    public void setParseEndTime(long j) {
        this.parseEndTime = j;
    }

    public void setParseStartTime(long j) {
        this.parseStartTime = j;
    }

    public void setRequestStartTime(long j) {
        this.requestStartTime = j;
    }

    public void setSpecialQuery(SpecialQuery specialQuery) {
        this.specialQuery = specialQuery;
    }

    public void setStyle(int i) {
        this.style = i;
    }

    public com.xunmeng.pinduoduo.search.entity.header.c getActivityEntry() {
        return this.actEntry;
    }

    @Override // com.xunmeng.pinduoduo.search.k.b
    public d getDynamicFilterBars() {
        return this.dynamicFilterBars;
    }

    public int getError_code() {
        return this.error_code;
    }

    public List<com.xunmeng.pinduoduo.search.f.a.a> getExpansionList() {
        return this.expansionList;
    }

    public int getExposureExtIdx() {
        return this.exposureExtIdx;
    }

    @Override // com.xunmeng.pinduoduo.search.k.b
    public v getFilter() {
        return this.filter;
    }

    public String getFlip() {
        return this.flip;
    }

    public int getGoodsType() {
        return this.goodsType;
    }

    public f getHeaderResponse() {
        return this.headerResponse;
    }

    public String getLandingPage() {
        return this.landingPage;
    }

    public int getOrg() {
        return this.f20122org;
    }

    public JsonElement getP_search() {
        return this.p_search;
    }

    public long getParseEndTime() {
        return this.parseEndTime;
    }

    public long getParseStartTime() {
        return this.parseStartTime;
    }

    public j getPhoneSellListEntity() {
        return this.mPhoneSellListEntity;
    }

    public com.xunmeng.pinduoduo.app_search_common.entity.c getPreLoad() {
        return this.preLoad;
    }

    public int getQ_opt() {
        return this.q_opt;
    }

    public String getQc() {
        return this.qc;
    }

    public String getQc2() {
        return this.qc2;
    }

    public int getQc_level() {
        return this.qc_level;
    }

    public int getQueryMode() {
        return this.queryMode;
    }

    public com.xunmeng.pinduoduo.search.entity.header.e getRebuyRecResponse() {
        return this.rebuyRecResponse;
    }

    public String getRecListTitle() {
        return this.recListTitle;
    }

    public String getRecQuery() {
        return this.recQuery;
    }

    public List<l> getRecommendQueryList() {
        return this.recommendQueryList;
    }

    public String getRefererParams() {
        return this.refererParams;
    }

    public long getRequestStartTime() {
        return this.requestStartTime;
    }

    public String getRn() {
        return this.rn;
    }

    public b getSearchDirectMallResponse() {
        return this.searchMall;
    }

    public com.xunmeng.pinduoduo.search.entity.a getSearchExt() {
        return this.searchExt;
    }

    public SearchStarMallAds getSearchStarMallAds() {
        return this.searchStarMallAds;
    }

    public SpecialQuery getSpecialQuery() {
        return this.specialQuery;
    }

    public SearchStarMallAds.MallEntity getStarMallAdsEntity() {
        return this.starMallAdsEntity;
    }

    public int getStyle() {
        return this.style;
    }

    public long getSupportFeat() {
        return this.supportFeat;
    }

    public long getTotal() {
        return this.total;
    }

    public boolean isAllowDuplicate() {
        return this.isAllowDuplicate;
    }

    @Override // com.xunmeng.pinduoduo.search.k.b
    public boolean isHideSortBar() {
        return this.hideSortBar;
    }

    public boolean isLastPage() {
        return this.isLastPage;
    }

    public boolean is_black() {
        return this.is_black;
    }
}
