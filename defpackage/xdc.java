package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class xdc {
    public static final xb4 g = new xb4(17);
    public final bec a;
    public final r7e b;
    public final r7e c;
    public final r7e d;
    public final t97 e;
    public final r7e f = new r7e(yr3.A0);

    public xdc(bec becVar, t97 t97Var) {
        this.a = becVar;
        final int i = 0;
        this.b = new r7e(new s16(this) { // from class: vdc
            public final /* synthetic */ xdc b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return ((OneMeRoomDatabase) this.b.a.m()).w();
                    case 1:
                        return ((OneMeRoomDatabase) this.b.a.m()).N();
                    default:
                        return ((OneMeRoomDatabase) this.b.a.m()).F();
                }
            }
        });
        final int i2 = 1;
        this.c = new r7e(new s16(this) { // from class: vdc
            public final /* synthetic */ xdc b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return ((OneMeRoomDatabase) this.b.a.m()).w();
                    case 1:
                        return ((OneMeRoomDatabase) this.b.a.m()).N();
                    default:
                        return ((OneMeRoomDatabase) this.b.a.m()).F();
                }
            }
        });
        final int i3 = 2;
        this.d = new r7e(new s16(this) { // from class: vdc
            public final /* synthetic */ xdc b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return ((OneMeRoomDatabase) this.b.a.m()).w();
                    case 1:
                        return ((OneMeRoomDatabase) this.b.a.m()).N();
                    default:
                        return ((OneMeRoomDatabase) this.b.a.m()).F();
                }
            }
        });
        this.e = t97Var;
    }

    public final p62 a(o72 o72Var) {
        ConcurrentHashMap concurrentHashMap = ((l16) this.f.getValue()).a;
        long j = o72Var.a;
        o62 o62Var = o72Var.c;
        String str = o62Var.g;
        if (str != null) {
            concurrentHashMap.put(Long.valueOf(j), str);
        }
        return new p62(o72Var.a, o62Var);
    }

    public final void b() {
        yp2 yp2VarC = c();
        aec aecVar = yp2VarC.a;
        aecVar.c();
        try {
            yp2.b(yp2VarC);
            aecVar.r();
            aecVar.l();
            ((l16) this.f.getValue()).a.clear();
            pkc pkcVar = (pkc) this.c.getValue();
            aec aecVar2 = pkcVar.a;
            aecVar2.b();
            tdc tdcVar = pkcVar.d;
            yz5 yz5VarF = tdcVar.f();
            try {
                aecVar2.c();
                try {
                    yz5VarF.n();
                    aecVar2.r();
                } finally {
                    aecVar2.l();
                }
            } finally {
                tdcVar.u(yz5VarF);
            }
        } catch (Throwable th) {
            aecVar.l();
            throw th;
        }
    }

    public final yp2 c() {
        return (yp2) this.b.getValue();
    }

    public final long d(o62 o62Var) {
        return ((Number) ((OneMeRoomDatabase) this.a.m()).p(new wdc(0, new nya(this, 9, o62Var)))).longValue();
    }

    public final p62 e(long j) {
        o72 o72Var;
        yp2 yp2VarC = c();
        yp2VarC.getClass();
        pec pecVarA = pec.a(1, "SELECT * FROM chats WHERE server_id = ?");
        pecVarA.j(1, j);
        aec aecVar = yp2VarC.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            int iO = gp0.o(cursorO, "id");
            int iO2 = gp0.o(cursorO, "server_id");
            int iO3 = gp0.o(cursorO, "data");
            int iO4 = gp0.o(cursorO, "favourite_index");
            int iO5 = gp0.o(cursorO, "sort_time");
            int iO6 = gp0.o(cursorO, "cid");
            if (cursorO.moveToFirst()) {
                o72Var = new o72(cursorO.getLong(iO), cursorO.getLong(iO2), yp2VarC.a().a(cursorO.isNull(iO3) ? null : cursorO.getBlob(iO3)), cursorO.getLong(iO4), cursorO.getLong(iO5), cursorO.getLong(iO6));
            } else {
                o72Var = null;
            }
            if (o72Var != null) {
                return a(o72Var);
            }
            return null;
        } finally {
            cursorO.close();
            pecVarA.m();
        }
    }

    public final p62 f(long j) {
        Object next;
        yp2 yp2VarC = c();
        yp2VarC.getClass();
        pec pecVarA = pec.a(1, "SELECT * FROM chats WHERE cid = ?");
        pecVarA.j(1, j);
        aec aecVar = yp2VarC.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            int iO = gp0.o(cursorO, "id");
            int iO2 = gp0.o(cursorO, "server_id");
            int iO3 = gp0.o(cursorO, "data");
            int iO4 = gp0.o(cursorO, "favourite_index");
            int iO5 = gp0.o(cursorO, "sort_time");
            int iO6 = gp0.o(cursorO, "cid");
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                arrayList.add(new o72(cursorO.getLong(iO), cursorO.getLong(iO2), yp2VarC.a().a(cursorO.isNull(iO3) ? null : cursorO.getBlob(iO3)), cursorO.getLong(iO4), cursorO.getLong(iO5), cursorO.getLong(iO6)));
            }
            cursorO.close();
            pecVarA.m();
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((o72) next).c.b == n62.a) {
                    break;
                }
            }
            o72 o72Var = (o72) next;
            if (o72Var != null) {
                return a(o72Var);
            }
            return null;
        } catch (Throwable th) {
            cursorO.close();
            pecVarA.m();
            throw th;
        }
    }

    public final void g(long j, o62 o62Var) {
        long jD = c().d(new o72(j, o62Var.a, o62Var, o62Var.a().e, pfa.n(((cw8) this.d.getValue()).k(o62Var.j), o62Var), o62Var.l), ((l16) this.f.getValue()).a);
        t97 t97Var = this.e;
        if (o62Var.f(((aqc) t97Var.getValue()).a())) {
            ((pkc) this.c.getValue()).a(((aqc) t97Var.getValue()).a(), jD);
        }
    }
}
