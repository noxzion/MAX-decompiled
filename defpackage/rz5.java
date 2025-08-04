package defpackage;

import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteQuery;

/* loaded from: classes.dex */
public final class rz5 extends b97 implements m26 {
    public final /* synthetic */ f4e a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rz5(f4e f4eVar) {
        super(4);
        this.a = f4eVar;
    }

    @Override // defpackage.m26
    public final Object h(Object obj, Object obj2, Object obj3, Object obj4) {
        SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
        this.a.o(new xz5(sQLiteQuery));
        return new SQLiteCursor((SQLiteCursorDriver) obj2, (String) obj3, sQLiteQuery);
    }
}
