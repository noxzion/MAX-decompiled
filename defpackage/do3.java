package defpackage;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class do3 {
    public final aec a;
    public final sh b;
    public final th c;
    public final th d;
    public final th e;
    public final th f;
    public final th g;
    public final th h;

    public do3(OneMeRoomDatabase oneMeRoomDatabase) {
        this.a = oneMeRoomDatabase;
        this.b = new sh(oneMeRoomDatabase, 3);
        this.c = new th(oneMeRoomDatabase, 9);
        this.d = new th(oneMeRoomDatabase, 10);
        this.e = new th(oneMeRoomDatabase, 11);
        this.f = new th(oneMeRoomDatabase, 12);
        this.g = new th(oneMeRoomDatabase, 13);
        this.h = new th(oneMeRoomDatabase, 14);
    }

    public static void a(do3 do3Var) {
        aec aecVar = do3Var.a;
        aecVar.b();
        th thVar = do3Var.e;
        yz5 yz5VarF = thVar.f();
        try {
            aecVar.c();
            try {
                yz5VarF.n();
                aecVar.r();
                thVar.u(yz5VarF);
                aecVar.b();
                th thVar2 = do3Var.h;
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

    public final void b(String str, String str2, String str3, String str4, String str5, long j) {
        aec aecVar = this.a;
        aecVar.b();
        th thVar = this.f;
        yz5 yz5VarF = thVar.f();
        yz5VarF.j(1, j);
        if (str == null) {
            yz5VarF.W(2);
        } else {
            yz5VarF.f(2, str);
        }
        if (str2 == null) {
            yz5VarF.W(3);
        } else {
            yz5VarF.f(3, str2);
        }
        if (str3 == null) {
            yz5VarF.W(4);
        } else {
            yz5VarF.f(4, str3);
        }
        if (str4 == null) {
            yz5VarF.W(5);
        } else {
            yz5VarF.f(5, str4);
        }
        if (str5 == null) {
            yz5VarF.W(6);
        } else {
            yz5VarF.f(6, str5);
        }
        try {
            aecVar.c();
            try {
                yz5VarF.m();
                aecVar.r();
            } finally {
                aecVar.l();
            }
        } finally {
            thVar.u(yz5VarF);
        }
    }

    public final void c(ni3 ni3Var, ConcurrentHashMap concurrentHashMap) {
        long j = ni3Var.a;
        if (ni3Var.j != 0) {
            aec aecVar = this.a;
            aecVar.b();
            th thVar = this.g;
            yz5 yz5VarF = thVar.f();
            yz5VarF.j(1, j);
            try {
                aecVar.c();
                try {
                    yz5VarF.n();
                    aecVar.r();
                    return;
                } finally {
                    aecVar.l();
                }
            } finally {
                thVar.u(yz5VarF);
            }
        }
        Object obj = concurrentHashMap.get(Long.valueOf(j));
        List list = ni3Var.f;
        if (obj == null ? false : obj.equals(Integer.valueOf(list.hashCode()))) {
            return;
        }
        concurrentHashMap.remove(Long.valueOf(j));
        p7c p7cVar = o16.a;
        m16 m16VarB = o16.b(list);
        if (m16VarB == null) {
            return;
        }
        String strC = ehe.c(ni3Var.p);
        if (r1g.p(strC)) {
            strC = "";
        }
        String strK = gsc.k(strC);
        m16 m16Var = m16VarB.c;
        b(strK, m16VarB.a, m16VarB.b, m16Var != null ? m16Var.a : null, m16Var != null ? m16Var.b : null, j);
        concurrentHashMap.put(Long.valueOf(j), Integer.valueOf(list.hashCode()));
    }
}
