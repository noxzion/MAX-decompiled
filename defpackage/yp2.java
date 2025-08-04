package defpackage;

import android.database.Cursor;
import java.util.concurrent.ConcurrentHashMap;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class yp2 {
    public final aec a;
    public final xp2 b;
    public lw2 c;
    public final th d;
    public final th e;
    public final th f;
    public final th g;
    public final th h;

    public yp2(OneMeRoomDatabase oneMeRoomDatabase) {
        this.a = oneMeRoomDatabase;
        this.b = new xp2(this, oneMeRoomDatabase, 0);
        this.d = new th(oneMeRoomDatabase, 4);
        this.e = new th(oneMeRoomDatabase, 5);
        this.f = new th(oneMeRoomDatabase, 6);
        this.g = new th(oneMeRoomDatabase, 7);
        this.h = new th(oneMeRoomDatabase, 8);
    }

    public static void b(yp2 yp2Var) {
        aec aecVar = yp2Var.a;
        aecVar.b();
        th thVar = yp2Var.e;
        yz5 yz5VarF = thVar.f();
        try {
            aecVar.c();
            try {
                yz5VarF.n();
                aecVar.r();
                thVar.u(yz5VarF);
                aecVar.b();
                th thVar2 = yp2Var.h;
                yz5 yz5VarF2 = thVar2.f();
                try {
                    aecVar.c();
                    try {
                        yz5VarF2.n();
                        aecVar.r();
                    } finally {
                    }
                } finally {
                    thVar2.u(yz5VarF2);
                }
            } finally {
            }
        } catch (Throwable th) {
            thVar.u(yz5VarF);
            throw th;
        }
    }

    public static void c(yp2 yp2Var, long j) {
        aec aecVar = yp2Var.a;
        aecVar.b();
        th thVar = yp2Var.d;
        yz5 yz5VarF = thVar.f();
        yz5VarF.j(1, j);
        try {
            aecVar.c();
            try {
                yz5VarF.n();
                aecVar.r();
                thVar.u(yz5VarF);
                aecVar.b();
                th thVar2 = yp2Var.g;
                yz5 yz5VarF2 = thVar2.f();
                yz5VarF2.j(1, j);
                try {
                    aecVar.c();
                    try {
                        yz5VarF2.n();
                        aecVar.r();
                    } finally {
                    }
                } finally {
                    thVar2.u(yz5VarF2);
                }
            } finally {
            }
        } catch (Throwable th) {
            thVar.u(yz5VarF);
            throw th;
        }
    }

    public final synchronized lw2 a() {
        try {
            if (this.c == null) {
                this.c = (lw2) this.a.l.get(lw2.class);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.c;
    }

    public final long d(o72 o72Var, ConcurrentHashMap concurrentHashMap) {
        m16 m16VarA;
        aec aecVar = this.a;
        aecVar.b();
        aecVar.c();
        try {
            long jD = this.b.D(o72Var);
            aecVar.r();
            aecVar.l();
            Object obj = concurrentHashMap.get(Long.valueOf(jD));
            o62 o62Var = o72Var.c;
            if (!(obj == null ? false : obj.equals(o62Var.g))) {
                concurrentHashMap.remove(Long.valueOf(jD));
                String str = o62Var.g;
                if (str != null) {
                    if (str.length() == 0) {
                        str = null;
                    }
                    if (str != null && (m16VarA = o16.a(str)) != null) {
                        m16 m16Var = m16VarA.c;
                        String str2 = m16Var != null ? m16Var.a : null;
                        String str3 = m16Var != null ? m16Var.b : null;
                        aecVar.b();
                        th thVar = this.f;
                        yz5 yz5VarF = thVar.f();
                        yz5VarF.j(1, jD);
                        String str4 = m16VarA.a;
                        if (str4 == null) {
                            yz5VarF.W(2);
                        } else {
                            yz5VarF.f(2, str4);
                        }
                        String str5 = m16VarA.b;
                        if (str5 == null) {
                            yz5VarF.W(3);
                        } else {
                            yz5VarF.f(3, str5);
                        }
                        if (str2 == null) {
                            yz5VarF.W(4);
                        } else {
                            yz5VarF.f(4, str2);
                        }
                        if (str3 == null) {
                            yz5VarF.W(5);
                        } else {
                            yz5VarF.f(5, str3);
                        }
                        yz5VarF.j(6, o72Var.e);
                        try {
                            aecVar.c();
                            try {
                                yz5VarF.m();
                                aecVar.r();
                                thVar.u(yz5VarF);
                                String str6 = o62Var.g;
                                if (str6 != null) {
                                    concurrentHashMap.put(Long.valueOf(jD), str6);
                                }
                                udd.q(yp2.class.getName(), "update_fts_title_chat for #" + jD);
                            } finally {
                            }
                        } catch (Throwable th) {
                            thVar.u(yz5VarF);
                            throw th;
                        }
                    }
                }
            }
            return jD;
        } finally {
        }
    }

    public final long e(long j) {
        pec pecVarA = pec.a(1, "SELECT id FROM chats WHERE server_id = ?");
        pecVarA.j(1, j);
        aec aecVar = this.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            return cursorO.moveToFirst() ? cursorO.getLong(0) : 0L;
        } finally {
            cursorO.close();
            pecVarA.m();
        }
    }
}
