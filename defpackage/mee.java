package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class mee {
    public final aec a;
    public final xp2 b;
    public final m54 c = new m54();
    public final tdc d;
    public final tdc e;
    public final tdc f;
    public final tdc g;
    public final tdc h;
    public final tdc i;

    public mee(OneMeRoomDatabase oneMeRoomDatabase) {
        this.a = oneMeRoomDatabase;
        this.b = new xp2(this, oneMeRoomDatabase, 2);
        new bw8(this, oneMeRoomDatabase, 4);
        this.d = new tdc(oneMeRoomDatabase, 12);
        new tdc(oneMeRoomDatabase, 13);
        this.e = new tdc(oneMeRoomDatabase, 14);
        this.f = new tdc(oneMeRoomDatabase, 15);
        this.g = new tdc(oneMeRoomDatabase, 16);
        this.h = new tdc(oneMeRoomDatabase, 17);
        this.i = new tdc(oneMeRoomDatabase, 18);
    }

    public static void a(mee meeVar, long j) {
        meeVar.c(j, lee.X);
        aec aecVar = meeVar.a;
        aecVar.b();
        tdc tdcVar = meeVar.f;
        yz5 yz5VarF = tdcVar.f();
        yz5VarF.j(1, j);
        try {
            aecVar.c();
            try {
                yz5VarF.n();
                aecVar.r();
            } finally {
                aecVar.l();
            }
        } finally {
            tdcVar.u(yz5VarF);
        }
    }

    public final ArrayList b(int i, List list) {
        StringBuilder sbL = hr1.l("SELECT id FROM tasks WHERE status in (");
        int size = list.size();
        a06.e(sbL, size);
        sbL.append(") LIMIT ");
        sbL.append("?");
        int i2 = size + 1;
        pec pecVarA = pec.a(i2, sbL.toString());
        Iterator it = list.iterator();
        int i3 = 1;
        while (it.hasNext()) {
            lee leeVar = (lee) it.next();
            this.c.getClass();
            pecVarA.j(i3, leeVar.a);
            i3++;
        }
        pecVarA.j(i2, i);
        aec aecVar = this.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                arrayList.add(cursorO.isNull(0) ? null : Long.valueOf(cursorO.getLong(0)));
            }
            return arrayList;
        } finally {
            cursorO.close();
            pecVarA.m();
        }
    }

    public final void c(long j, lee leeVar) {
        aec aecVar = this.a;
        aecVar.b();
        tdc tdcVar = this.d;
        yz5 yz5VarF = tdcVar.f();
        this.c.getClass();
        yz5VarF.j(1, leeVar.a);
        yz5VarF.j(2, j);
        try {
            aecVar.c();
            try {
                yz5VarF.n();
                aecVar.r();
            } finally {
                aecVar.l();
            }
        } finally {
            tdcVar.u(yz5VarF);
        }
    }
}
