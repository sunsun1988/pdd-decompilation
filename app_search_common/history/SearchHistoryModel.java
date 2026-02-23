package com.xunmeng.pinduoduo.app_search_common.history;

import android.arch.lifecycle.ViewModel;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_search_common.d.h;
import com.xunmeng.pinduoduo.app_search_common.g.a;
import com.xunmeng.pinduoduo.app_search_common.g.i;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.interfaces.OrderSearchHistoryService;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Observer;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class SearchHistoryModel extends ViewModel implements OrderSearchHistoryService {
    public static final String TAG = "SearchHistoryModel";
    private volatile boolean hasRead;
    private Observer mObserver;
    public h prefs;
    private volatile boolean read;
    private List<SearchHistoryEntity> tmpHistoryItemList;
    private int maxHistorySize = 40;
    public String mCacheKey = "C0DF4AB11EA3CF51B836F72E31098AA9";
    private final List<String> historyList = new CopyOnWriteArrayList();
    private final List<String> mallHistoryList = new CopyOnWriteArrayList();
    private final List<SearchHistoryEntity> mallHistoryItemList = new CopyOnWriteArrayList();
    private final List<SearchHistoryEntity> historyItemList = new CopyOnWriteArrayList();
    private boolean folded = true;

    public synchronized void add(SearchHistoryEntity searchHistoryEntity) {
        addToMem(searchHistoryEntity);
        asyncToSave();
    }

    @Override // com.xunmeng.pinduoduo.interfaces.OrderSearchHistoryService
    public synchronized void add(String str) {
        add(str, null, 1);
    }

    public synchronized void add(String str, String str2, int i) {
        SearchHistoryEntity searchHistoryEntity;
        if (str != null) {
            try {
                str = l.l(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (str2 != null) {
            str2 = l.l(str2);
        }
        if (str2 == null) {
            searchHistoryEntity = new SearchHistoryEntity(str);
        } else {
            searchHistoryEntity = new SearchHistoryEntity(str, str2, i);
        }
        add(searchHistoryEntity);
    }

    public synchronized void addToMem(SearchHistoryEntity searchHistoryEntity) {
        if (a.a() && !this.hasRead) {
            String str = TAG;
            Logger.logI(str, "add entity: " + searchHistoryEntity, "0");
            if (this.tmpHistoryItemList == null) {
                this.tmpHistoryItemList = new CopyOnWriteArrayList();
            }
            this.tmpHistoryItemList.add(searchHistoryEntity);
            return;
        }
        if (searchHistoryEntity.isMallQuery()) {
            String queryText = searchHistoryEntity.getQueryText();
            this.mallHistoryList.remove(queryText);
            l.C(this.mallHistoryList, 0, queryText);
            if (l.u(this.mallHistoryList) > this.maxHistorySize) {
                List<String> list = this.mallHistoryList;
                list.remove(l.u(list) - 1);
            }
            this.mallHistoryItemList.remove(searchHistoryEntity);
            l.C(this.mallHistoryItemList, 0, searchHistoryEntity);
            if (l.u(this.mallHistoryItemList) > this.maxHistorySize) {
                List<SearchHistoryEntity> list2 = this.mallHistoryItemList;
                list2.remove(l.u(list2) - 1);
            }
        } else {
            String shownText = searchHistoryEntity.getShownText();
            this.historyList.remove(shownText);
            l.C(this.historyList, 0, shownText);
            if (l.u(this.historyList) > this.maxHistorySize) {
                List<String> list3 = this.historyList;
                list3.remove(l.u(list3) - 1);
            }
            this.historyItemList.remove(searchHistoryEntity);
            l.C(this.historyItemList, 0, searchHistoryEntity);
            if (l.u(this.historyItemList) > this.maxHistorySize) {
                List<SearchHistoryEntity> list4 = this.historyItemList;
                list4.remove(l.u(list4) - 1);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.interfaces.OrderSearchHistoryService
    public synchronized void clear() {
        this.folded = true;
        this.historyList.clear();
        this.historyItemList.clear();
        Logger.logI(TAG, "\u0005\u00072gg", "0");
        notifyOnMainThread();
        asyncToSave();
    }

    public synchronized void clearMallHistory() {
        this.folded = true;
        this.mallHistoryList.clear();
        this.mallHistoryItemList.clear();
        notifyOnMainThread();
        asyncToSave();
    }

    public synchronized void deleteGoodsItem(int i) {
        if (i >= 0) {
            if (i < l.u(this.historyItemList)) {
                this.historyItemList.remove(i);
                this.historyList.remove(i);
                notifyOnMainThread();
                asyncToSave();
                return;
            }
        }
        if (!NewAppConfig.debuggable()) {
            return;
        }
        throw new IndexOutOfBoundsException("Size:" + l.u(this.historyItemList) + ", Index:" + i);
    }

    @Override // com.xunmeng.pinduoduo.interfaces.OrderSearchHistoryService
    public void readFromCache() {
        readFromCache(null);
    }

    public void readFromCache(final com.xunmeng.pinduoduo.app_search_common.d.a aVar) {
        this.read = true;
        this.hasRead = false;
        ThreadPool.getInstance().ioTask(ThreadBiz.Search, "SearchHistoryModel#readFromCache", new Runnable() { // from class: com.xunmeng.pinduoduo.app_search_common.history.SearchHistoryModel.1
            @Override // java.lang.Runnable
            public void run() {
                String str;
                if (i.e(SearchHistoryModel.this.mCacheKey)) {
                    String str2 = SearchHistoryModel.TAG;
                    Logger.logI(str2, "mmkv has " + SearchHistoryModel.this.mCacheKey, "0");
                    str = i.d(SearchHistoryModel.this.mCacheKey);
                } else {
                    String str3 = SearchHistoryModel.TAG;
                    Logger.logI(str3, "mmkv not has " + SearchHistoryModel.this.mCacheKey, "0");
                    h hVar = SearchHistoryModel.this.prefs;
                    String str4 = com.pushsdk.a.d;
                    if (hVar != null) {
                        str = SearchHistoryModel.this.prefs.getString(SearchHistoryModel.this.mCacheKey, com.pushsdk.a.d);
                    } else {
                        str = null;
                    }
                    String str5 = SearchHistoryModel.this.mCacheKey;
                    if (!TextUtils.isEmpty(str)) {
                        str4 = str;
                    }
                    i.c(str5, str4);
                }
                SearchHistoryModel.this.updateFromCache(JSONFormatUtils.fromJson2List(str, SearchHistoryEntity.class));
                if (aVar != null) {
                    ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).post("SearchHistoryModel#notifyOnMainThread", new Runnable() { // from class: com.xunmeng.pinduoduo.app_search_common.history.SearchHistoryModel.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            aVar.a(SearchHistoryModel.this);
                        }
                    });
                }
            }
        });
    }

    public synchronized void save() {
        this.read = false;
        List<SearchHistoryEntity> buildHistoryEntityList = buildHistoryEntityList();
        if (buildHistoryEntityList.isEmpty()) {
            i.c(this.mCacheKey, com.pushsdk.a.d);
        } else {
            i.c(this.mCacheKey, JSONFormatUtils.toJson(buildHistoryEntityList));
        }
    }

    @Override // com.xunmeng.pinduoduo.interfaces.OrderSearchHistoryService
    public void unregisterObserver() {
        this.mObserver = null;
    }

    public synchronized void updateFromCache(List<SearchHistoryEntity> list) {
        this.historyList.clear();
        this.historyItemList.clear();
        this.mallHistoryList.clear();
        this.mallHistoryItemList.clear();
        if (list != null && l.u(list) > 0) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                SearchHistoryEntity searchHistoryEntity = (SearchHistoryEntity) V.next();
                String shownText = searchHistoryEntity.getShownText();
                if (!TextUtils.isEmpty(shownText)) {
                    if (searchHistoryEntity.isMallQuery()) {
                        this.mallHistoryList.add(searchHistoryEntity.getQueryText());
                        this.mallHistoryItemList.add(searchHistoryEntity);
                    } else {
                        this.historyList.add(shownText);
                        this.historyItemList.add(searchHistoryEntity);
                    }
                }
            }
        }
        if (a.a()) {
            this.hasRead = true;
            List<SearchHistoryEntity> list2 = this.tmpHistoryItemList;
            if (list2 != null && l.u(list2) > 0) {
                Iterator V2 = l.V(this.tmpHistoryItemList);
                while (V2.hasNext()) {
                    addToMem((SearchHistoryEntity) V2.next());
                }
                asyncToSave();
            }
        }
        notifyOnMainThread();
    }

    private List<SearchHistoryEntity> buildHistoryEntityList() {
        ArrayList arrayList = new ArrayList(this.historyItemList);
        arrayList.addAll(this.mallHistoryItemList);
        return arrayList;
    }

    public void bindContext(Context context) {
        if (context != null && this.prefs == null) {
            this.prefs = h.a(context);
        }
    }

    private void asyncToSave() {
        ThreadPool.getInstance().ioTask(ThreadBiz.Search, "SearchHistoryModel#asyncToSave", new Runnable() { // from class: com.xunmeng.pinduoduo.app_search_common.history.SearchHistoryModel.2
            @Override // java.lang.Runnable
            public void run() {
                SearchHistoryModel.this.save();
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.interfaces.OrderSearchHistoryService
    public void notifyOnMainThread() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            Observer observer = this.mObserver;
            if (observer != null) {
                observer.update(null, null);
                return;
            }
            return;
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).post("SearchHistoryModel#notifyOnMainThread", new Runnable() { // from class: com.xunmeng.pinduoduo.app_search_common.history.SearchHistoryModel.3
            @Override // java.lang.Runnable
            public void run() {
                SearchHistoryModel.this.notifyOnMainThread();
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.interfaces.OrderSearchHistoryService
    public void registerObserver(Observer observer) {
        this.mObserver = observer;
    }

    @Override // com.xunmeng.pinduoduo.interfaces.OrderSearchHistoryService
    public void setCacheKey(String str) {
        this.mCacheKey = str;
    }

    @Override // com.xunmeng.pinduoduo.interfaces.OrderSearchHistoryService
    public void setFolded(boolean z) {
        this.folded = z;
    }

    @Override // com.xunmeng.pinduoduo.interfaces.OrderSearchHistoryService
    public void setMaxHistorySize(int i) {
        this.maxHistorySize = i;
    }

    @Override // com.xunmeng.pinduoduo.interfaces.OrderSearchHistoryService
    public List<String> get() {
        return this.historyList;
    }

    public List<String> getMallHistoryList() {
        return this.mallHistoryList;
    }

    @Override // com.xunmeng.pinduoduo.interfaces.OrderSearchHistoryService
    public boolean isFolded() {
        return this.folded;
    }

    public boolean isRead() {
        return this.read;
    }
}
