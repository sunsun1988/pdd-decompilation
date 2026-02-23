package com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.room;

import android.arch.persistence.a.b;
import android.arch.persistence.a.c;
import android.arch.persistence.room.RoomDatabase;
import android.arch.persistence.room.b.b;
import android.arch.persistence.room.d;
import android.arch.persistence.room.g;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.dao.IGroupDao;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.dao.IGroupMemberDao;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class GroupDatabase_Impl extends GroupDatabase {
    private volatile IGroupDao i;
    private volatile IGroupMemberDao j;

    @Override // android.arch.persistence.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        b c = super.getOpenHelper().c();
        try {
            super.beginTransaction();
            c.j("DELETE FROM `msgGroup`");
            c.j("DELETE FROM `groupMember`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            c.f("PRAGMA wal_checkpoint(FULL)").close();
            if (!c.e()) {
                c.j("VACUUM");
            }
        }
    }

    @Override // android.arch.persistence.room.RoomDatabase
    protected d createInvalidationTracker() {
        return new d(this, "msgGroup", "groupMember");
    }

    @Override // android.arch.persistence.room.RoomDatabase
    protected c createOpenHelper(android.arch.persistence.room.a aVar) {
        return aVar.f80a.a(c.b.d(aVar.b).e(aVar.c).f(new g(aVar, new g.a(1) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.room.GroupDatabase_Impl.1
            @Override // android.arch.persistence.room.g.a
            public void createAllTables(b bVar) {
                bVar.j("CREATE TABLE IF NOT EXISTS `msgGroup` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `groupId` TEXT, `groupName` TEXT, `avatar` TEXT, `groupMembers` TEXT, `ownerId` TEXT, `modifyTime` INTEGER NOT NULL, `pingYin` TEXT, `groupExt` TEXT)");
                bVar.j("CREATE UNIQUE INDEX `index_msgGroup_groupId` ON `msgGroup` (`groupId`)");
                bVar.j("CREATE TABLE IF NOT EXISTS `groupMember` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `uid` TEXT, `groupId` TEXT, `groupName` TEXT, `userNick` TEXT, `remarkName` TEXT, `avatar` TEXT, `groupRole` TEXT, `modifyTime` INTEGER NOT NULL, `pingYin` TEXT, `groupExt` TEXT)");
                bVar.j("CREATE UNIQUE INDEX `index_groupMember_uid_groupId` ON `groupMember` (`uid`, `groupId`)");
                bVar.j("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                bVar.j("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \"3e20b5c87a313ffd0d8efb82d204325c\")");
            }

            @Override // android.arch.persistence.room.g.a
            public void dropAllTables(b bVar) {
                bVar.j("DROP TABLE IF EXISTS `msgGroup`");
                bVar.j("DROP TABLE IF EXISTS `groupMember`");
            }

            @Override // android.arch.persistence.room.g.a
            protected void onCreate(b bVar) {
                if (GroupDatabase_Impl.this.mCallbacks != null) {
                    int u = l.u(GroupDatabase_Impl.this.mCallbacks);
                    for (int i = 0; i < u; i++) {
                        ((RoomDatabase.b) l.y(GroupDatabase_Impl.this.mCallbacks, i)).a(bVar);
                    }
                }
            }

            @Override // android.arch.persistence.room.g.a
            public void onOpen(b bVar) {
                GroupDatabase_Impl.this.mDatabase = bVar;
                GroupDatabase_Impl.this.internalInitInvalidationTracker(bVar);
                if (GroupDatabase_Impl.this.mCallbacks != null) {
                    int u = l.u(GroupDatabase_Impl.this.mCallbacks);
                    for (int i = 0; i < u; i++) {
                        ((RoomDatabase.b) l.y(GroupDatabase_Impl.this.mCallbacks, i)).b(bVar);
                    }
                }
            }

            @Override // android.arch.persistence.room.g.a
            protected void validateMigration(b bVar) {
                HashMap hashMap = new HashMap(9);
                l.K(hashMap, "id", new b.a("id", "INTEGER", false, 1));
                l.K(hashMap, GroupMemberFTSPO.GROUP_ID, new b.a(GroupMemberFTSPO.GROUP_ID, "TEXT", false, 0));
                l.K(hashMap, GroupMemberFTSPO.GROUP_NAME, new b.a(GroupMemberFTSPO.GROUP_NAME, "TEXT", false, 0));
                l.K(hashMap, "avatar", new b.a("avatar", "TEXT", false, 0));
                l.K(hashMap, "groupMembers", new b.a("groupMembers", "TEXT", false, 0));
                l.K(hashMap, "ownerId", new b.a("ownerId", "TEXT", false, 0));
                l.K(hashMap, "modifyTime", new b.a("modifyTime", "INTEGER", true, 0));
                l.K(hashMap, "pingYin", new b.a("pingYin", "TEXT", false, 0));
                l.K(hashMap, "groupExt", new b.a("groupExt", "TEXT", false, 0));
                HashSet hashSet = new HashSet(0);
                HashSet hashSet2 = new HashSet(1);
                hashSet2.add(new b.d("index_msgGroup_groupId", true, Arrays.asList(GroupMemberFTSPO.GROUP_ID)));
                android.arch.persistence.room.b.b bVar2 = new android.arch.persistence.room.b.b("msgGroup", hashMap, hashSet, hashSet2);
                android.arch.persistence.room.b.b e = android.arch.persistence.room.b.b.e(bVar, "msgGroup");
                if (bVar2.equals(e)) {
                    HashMap hashMap2 = new HashMap(11);
                    l.K(hashMap2, "id", new b.a("id", "INTEGER", false, 1));
                    l.K(hashMap2, GroupMemberFTSPO.UID, new b.a(GroupMemberFTSPO.UID, "TEXT", false, 0));
                    l.K(hashMap2, GroupMemberFTSPO.GROUP_ID, new b.a(GroupMemberFTSPO.GROUP_ID, "TEXT", false, 0));
                    l.K(hashMap2, GroupMemberFTSPO.GROUP_NAME, new b.a(GroupMemberFTSPO.GROUP_NAME, "TEXT", false, 0));
                    l.K(hashMap2, GroupMemberFTSPO.USER_NICK, new b.a(GroupMemberFTSPO.USER_NICK, "TEXT", false, 0));
                    l.K(hashMap2, GroupMemberFTSPO.REMARK_NAME, new b.a(GroupMemberFTSPO.REMARK_NAME, "TEXT", false, 0));
                    l.K(hashMap2, "avatar", new b.a("avatar", "TEXT", false, 0));
                    l.K(hashMap2, "groupRole", new b.a("groupRole", "TEXT", false, 0));
                    l.K(hashMap2, "modifyTime", new b.a("modifyTime", "INTEGER", true, 0));
                    l.K(hashMap2, "pingYin", new b.a("pingYin", "TEXT", false, 0));
                    l.K(hashMap2, "groupExt", new b.a("groupExt", "TEXT", false, 0));
                    HashSet hashSet3 = new HashSet(0);
                    HashSet hashSet4 = new HashSet(1);
                    hashSet4.add(new b.d("index_groupMember_uid_groupId", true, Arrays.asList(GroupMemberFTSPO.UID, GroupMemberFTSPO.GROUP_ID)));
                    android.arch.persistence.room.b.b bVar3 = new android.arch.persistence.room.b.b("groupMember", hashMap2, hashSet3, hashSet4);
                    android.arch.persistence.room.b.b e2 = android.arch.persistence.room.b.b.e(bVar, "groupMember");
                    if (bVar3.equals(e2)) {
                        return;
                    }
                    throw new IllegalStateException("Migration didn't properly handle groupMember(com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberPO).\n Expected:\n" + bVar3 + "\n Found:\n" + e2);
                }
                throw new IllegalStateException("Migration didn't properly handle msgGroup(com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupPO).\n Expected:\n" + bVar2 + "\n Found:\n" + e);
            }
        }, "3e20b5c87a313ffd0d8efb82d204325c", "4447dd39fbd1760537cabcdf25e21986")).d());
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.room.GroupDatabase
    public IGroupDao groupDao() {
        IGroupDao iGroupDao;
        if (this.i != null) {
            return this.i;
        }
        synchronized (this) {
            if (this.i == null) {
                this.i = new com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.dao.c(this);
            }
            iGroupDao = this.i;
        }
        return iGroupDao;
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.room.GroupDatabase
    public IGroupMemberDao groupMemberDao() {
        IGroupMemberDao iGroupMemberDao;
        if (this.j != null) {
            return this.j;
        }
        synchronized (this) {
            if (this.j == null) {
                this.j = new com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.dao.d(this);
            }
            iGroupMemberDao = this.j;
        }
        return iGroupMemberDao;
    }
}
