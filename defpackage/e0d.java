package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class e0d extends c0d {
    public final /* synthetic */ int b;
    public final Object c;

    public e0d() {
        this.b = 0;
        this.c = e0d.class.getName();
    }

    @Override // defpackage.c0d
    public final void x() {
        Object obj = this.c;
        switch (this.b) {
            case 0:
                bfc bfcVar = ((hz3) ((a04) s().a.get())).f;
                om3 om3Var = lee.b;
                mee meeVarB = bfcVar.b();
                meeVarB.getClass();
                pec pecVarA = pec.a(1, "SELECT * FROM tasks WHERE status = ?");
                meeVarB.c.getClass();
                pecVarA.j(1, 10);
                aec aecVar = meeVarB.a;
                aecVar.b();
                Cursor cursorO = aecVar.o(pecVarA, null);
                try {
                    int iO = gp0.o(cursorO, "id");
                    int iO2 = gp0.o(cursorO, "type");
                    int iO3 = gp0.o(cursorO, "status");
                    int iO4 = gp0.o(cursorO, "fails_count");
                    int iO5 = gp0.o(cursorO, "depends_request_id");
                    int iO6 = gp0.o(cursorO, "dependency_type");
                    int iO7 = gp0.o(cursorO, "data");
                    int iO8 = gp0.o(cursorO, "created_time");
                    ArrayList arrayList = new ArrayList(cursorO.getCount());
                    while (cursorO.moveToNext()) {
                        arrayList.add(new aee(cursorO.getLong(iO), m54.t(cursorO.getInt(iO2)), m54.s(cursorO.getInt(iO3)), cursorO.getInt(iO4), cursorO.getLong(iO5), cursorO.getInt(iO6), cursorO.isNull(iO7) ? null : cursorO.getBlob(iO7), cursorO.getLong(iO8)));
                    }
                    cursorO.close();
                    pecVarA.m();
                    for (zde zdeVar : bfcVar.c(arrayList)) {
                        udd.q((String) obj, "mark processing task: " + zdeVar + " as failed");
                        s().c(zdeVar.a);
                    }
                    return;
                } catch (Throwable th) {
                    cursorO.close();
                    pecVarA.m();
                    throw th;
                }
            default:
                HashSet hashSet = new HashSet();
                Collection collection = (Collection) obj;
                if (collection == null || collection.contains(xv0.c)) {
                    hashSet.add(2);
                }
                if (collection == null || collection.contains(xv0.b)) {
                    hashSet.add(1);
                    hashSet.add(4);
                }
                if (true ^ hashSet.isEmpty()) {
                    nec necVar = ((hz3) o().a).c;
                    be8 be8Var = new be8(12);
                    necVar.getClass();
                    try {
                        ((OneMeRoomDatabase) necVar.a.m()).q(new px4(necVar, hashSet, be8Var, 28));
                        return;
                    } catch (Throwable th2) {
                        udd.s("RoomMessagesDatabase", "Can't update attach by type", th2);
                        return;
                    }
                }
                return;
        }
    }

    public e0d(HashSet hashSet) {
        this.b = 1;
        this.c = hashSet;
    }
}
