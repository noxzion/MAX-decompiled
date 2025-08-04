package defpackage;

import android.database.Cursor;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import ru.ok.tamtam.android.prefs.PmsKey;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final class di3 implements moa {
    public static final EnumSet r;
    public static final Set s;
    public static final bs t;
    public static final Set u;
    public static final Set v;
    public final nj4 f;
    public final tt0 g;
    public final g2b h;
    public final nj4 i;
    public final nj4 j;
    public final nj4 k;
    public final nj4 l;
    public final qmc m;
    public final lne n;
    public final nj4 o;
    public final ConcurrentHashMap a = new ConcurrentHashMap();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final CopyOnWriteArraySet c = new CopyOnWriteArraySet();
    public final Object d = new Object();
    public volatile boolean e = false;
    public final CopyOnWriteArraySet p = new CopyOnWriteArraySet();
    public ap3 q = null;

    static {
        mi3 mi3Var = mi3.b;
        mi3 mi3Var2 = mi3.a;
        r = EnumSet.of(mi3Var, mi3Var2);
        s = Collections.singleton(mi3Var2);
        li3 li3Var = li3.b;
        li3 li3Var2 = li3.a;
        t = kjd.d(null, li3Var, li3Var2);
        u = Collections.singleton(li3Var2);
        v = Collections.singleton(li3Var);
    }

    public di3(nj4 nj4Var, tt0 tt0Var, g2b g2bVar, nj4 nj4Var2, nj4 nj4Var3, nj4 nj4Var4, nj4 nj4Var5, qmc qmcVar, lne lneVar, nj4 nj4Var6) {
        this.f = nj4Var;
        this.g = tt0Var;
        this.h = g2bVar;
        this.i = nj4Var2;
        this.j = nj4Var3;
        this.k = nj4Var4;
        this.l = nj4Var5;
        this.m = qmcVar;
        this.n = lneVar;
        this.o = nj4Var6;
    }

    @Override // defpackage.moa
    public final void a(ArrayList arrayList) {
        udd.q("ContactController", "onPhonebookUpdated");
        y(arrayList);
    }

    public final void b() {
        if (this.e) {
            return;
        }
        synchronized (this.d) {
            try {
                if (!this.e) {
                    n();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final tf3 c(long j, of3 of3Var) {
        b();
        tf3 tf3VarI = i(j, false);
        if (tf3VarI == null) {
            ((r4a) ((g15) this.i.get())).c(new HandledException("contact is null"), true);
            return null;
        }
        oi3 oi3Var = tf3VarI.a;
        gi3 gi3VarC = oi3Var.c.c();
        try {
            of3Var.accept(gi3VarC);
            ni3 ni3VarA = gi3VarC.a();
            tf3 tf3Var = new tf3(new oi3(oi3Var.b, ni3VarA), ni3VarA.a == ((j2b) this.h).a.s(), (w6a) this.j.get());
            q(j, tf3Var, false, true);
            uq7 uq7Var = new uq7(1);
            uq7Var.f(j, tf3Var);
            f(uq7Var);
            return tf3Var;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    public final void d(long j, String str, String str2) {
        j2b j2bVar = (j2b) this.h;
        j2bVar.a.l("user.deviceAvatarPath", null);
        long jS = j2bVar.a.s();
        c(jS, new b52(str, str2, j, 3));
        this.g.c(new lp3(jS));
    }

    public final void e() {
        if (this.e && !this.a.isEmpty()) {
            for (tf3 tf3Var : this.a.values()) {
                tf3Var.b = null;
                tf3Var.c = null;
                tf3Var.o = null;
            }
            this.g.c(new lp3(this.a.keySet()));
        }
    }

    public final void f(uq7 uq7Var) {
        ap3 ap3Var = this.q;
        if (ap3Var == null || uq7Var.h() == 0) {
            return;
        }
        int iH = uq7Var.h();
        for (int i = 0; i < iH; i++) {
            long jE = uq7Var.e(i);
            tf3 tf3Var = (tf3) uq7Var.i(i);
            if (jE > 0) {
                ((mc9) ap3Var.e.computeIfAbsent(Long.valueOf(jE), new di(8, new yo3(ap3Var, jE, 0)))).setValue(tf3Var);
            }
        }
    }

    public final boolean g(long j) {
        tf3 tf3VarI = i(j, false);
        return tf3VarI != null && tf3VarI.c();
    }

    public final tf3 h(long j, boolean z) {
        tf3 tf3Var = (tf3) this.a.get(Long.valueOf(j));
        if (tf3Var != null || !z) {
            return tf3Var;
        }
        tf3 tf3VarB = tf3.b(j, ((j2b) this.h).a.m(), (w6a) this.j.get());
        q(j, tf3VarB, true, true);
        return tf3VarB;
    }

    public final tf3 i(long j, boolean z) {
        tf3 tf3Var;
        if (j > 0 && ((tf3Var = (tf3) this.a.get(Long.valueOf(j))) == null || tf3Var.a.b == 0 || tf3Var.w())) {
            b();
        }
        return h(j, z);
    }

    public final List j(Set set, Set set2) {
        tf3 tf3VarI = i(((j2b) this.h).a.s(), false);
        ArrayList arrayList = null;
        for (tf3 tf3Var : this.a.values()) {
            if (tf3VarI != null && tf3Var != tf3VarI && set.contains(tf3Var.a.c.k) && (set2 == null || set2.contains(tf3Var.a.c.i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(tf3Var);
            }
        }
        return arrayList == null ? Collections.emptyList() : arrayList;
    }

    public final List k() {
        return j(s, null);
    }

    public final void l() {
        b();
        ConcurrentHashMap concurrentHashMap = this.a;
        if (concurrentHashMap.isEmpty()) {
            return;
        }
        for (tf3 tf3Var : concurrentHashMap.values()) {
            w6a w6aVar = (w6a) this.j.get();
            boolean z = tf3Var.b != null;
            boolean z2 = tf3Var.c != null;
            boolean z3 = tf3Var.o != null;
            tf3Var.b = null;
            tf3Var.c = null;
            tf3Var.o = null;
            if (z) {
                tf3Var.b = w6aVar.j.b(0, tf3Var.d());
            }
            if (z2) {
                tf3Var.l(w6aVar);
            }
            if (z3) {
                tf3Var.m();
            }
        }
        this.g.c(new lp3(concurrentHashMap.keySet()));
    }

    public final boolean m(long j) {
        b();
        if (j <= 0 || j == -1) {
            return false;
        }
        g2b g2bVar = this.h;
        if (j == ((j2b) g2bVar).a.s()) {
            return false;
        }
        tf3 tf3VarH = h(j, false);
        if (e07.A(tf3VarH)) {
            return true;
        }
        if (tf3VarH.c()) {
            return false;
        }
        TimeUnit timeUnit = TimeUnit.SECONDS;
        j2b j2bVar = (j2b) g2bVar;
        yzc yzcVar = j2bVar.b;
        yzcVar.getClass();
        return j2bVar.a.m() - timeUnit.toMillis(yzcVar.o(PmsKey.f90noncontactsynctime, TimeUnit.HOURS.toSeconds(24L))) >= tf3VarH.a.c.s;
    }

    public final void n() {
        if (this.e) {
            return;
        }
        this.n.getClass();
        lne.a("ContactController.load()");
        udd.q("ContactController", "contacts loading started");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.n.getClass();
        lne.a("ContactController.selectContacts()");
        uq7 uq7Var = new uq7(32);
        ydc ydcVar = ((hz3) ((a04) this.f.get())).d;
        do3 do3VarX = ydcVar.x();
        do3VarX.getClass();
        pec pecVarA = pec.a(0, "SELECT * FROM contacts ORDER BY presence ASC");
        aec aecVar = do3VarX.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            int iO = gp0.o(cursorO, "id");
            int iO2 = gp0.o(cursorO, "server_id");
            int iO3 = gp0.o(cursorO, "presence");
            int iO4 = gp0.o(cursorO, "presence_type");
            int iO5 = gp0.o(cursorO, "data");
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                arrayList.add(new ij3(cursorO.getLong(iO), cursorO.getLong(iO2), cursorO.getInt(iO3), cursorO.getInt(iO4), ni3.b(cursorO.isNull(iO5) ? null : cursorO.getBlob(iO5))));
            }
            cursorO.close();
            pecVarA.m();
            ArrayList arrayList2 = new ArrayList(q23.H(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ij3 ij3Var = (ij3) it.next();
                ConcurrentHashMap concurrentHashMap = ((l16) ((r7e) ydcVar.o).getValue()).a;
                long j = ij3Var.a;
                ni3 ni3Var = ij3Var.e;
                concurrentHashMap.put(Long.valueOf(j), Integer.valueOf(ni3Var.f.hashCode()));
                arrayList2.add(new oi3(ij3Var.a, ni3Var, new l2b(ij3Var.d, ij3Var.c)));
            }
            Iterator it2 = arrayList2.iterator();
            while (true) {
                boolean z = true;
                if (!it2.hasNext()) {
                    break;
                }
                oi3 oi3Var = (oi3) it2.next();
                long j2 = oi3Var.c.a;
                if (j2 != ((j2b) this.h).a.s()) {
                    z = false;
                }
                tf3 tf3Var = new tf3(oi3Var, z, (w6a) this.j.get());
                uq7Var.f(j2, tf3Var);
                q(tf3Var.n(), tf3Var, false, false);
                q2b q2bVar = (q2b) this.k.get();
                q2bVar.getClass();
                q2bVar.d().f(tf3Var.n(), oi3Var.o);
            }
            Trace.endSection();
            this.e = true;
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, "ContactController", "contacts loaded in " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
            }
            this.n.getClass();
            Trace.endSection();
            f(uq7Var);
        } catch (Throwable th) {
            cursorO.close();
            pecVarA.m();
            throw th;
        }
    }

    public final void o(long j) {
        udd.q("ContactController", "markAsNotFoundContact, id = " + j);
        c(j, new ak0(26));
        nm3 nm3Var = new nm3(Collections.singletonList(Long.valueOf(j)));
        tt0 tt0Var = this.g;
        tt0Var.c(nm3Var);
        tt0Var.c(new lp3(j));
    }

    public final void p(ArrayList arrayList) {
        udd.q("ContactController", "onLogin start");
        u(arrayList);
        udd.q("ContactController", "onLogin finished");
    }

    public final void q(long j, tf3 tf3Var, boolean z, boolean z2) {
        nj4 nj4Var = this.f;
        if (z && j != 0) {
            b();
        }
        this.a.put(Long.valueOf(j), tf3Var);
        boolean zP = r1g.p(tf3Var.a.c.p);
        ConcurrentHashMap concurrentHashMap = this.b;
        if (zP) {
            concurrentHashMap.remove(Long.valueOf(j));
        } else {
            concurrentHashMap.put(Long.valueOf(j), tf3Var);
        }
        if (z2 && !tf3Var.w()) {
            try {
                ((hz3) ((a04) nj4Var.get())).a();
                x(tf3Var.a.b, tf3Var);
                ((hz3) ((a04) nj4Var.get())).c();
            } finally {
                ((hz3) ((a04) nj4Var.get())).b();
            }
        }
        Iterator it = this.p.iterator();
        if (it.hasNext()) {
            hr1.r(it.next());
            throw null;
        }
    }

    public final void r(long j, boolean z) {
        udd.q("ContactController", "setShowBlockPanel, id = " + j + ", show = " + z);
        c(j, new bi3(z ^ true));
    }

    public final void s(List list, long[] jArr) {
        List listEmptyList;
        nj4 nj4Var = this.j;
        nj4 nj4Var2 = this.f;
        if (jArr == null || jArr.length == 0) {
            listEmptyList = Collections.emptyList();
        } else {
            bs bsVar = new bs(jArr.length);
            for (long j : jArr) {
                bsVar.add(Long.valueOf(j));
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                bsVar.remove(Long.valueOf(((uj3) it.next()).a));
            }
            listEmptyList = new ArrayList(bsVar);
        }
        List<Long> list2 = listEmptyList;
        if (!list2.isEmpty()) {
            long jM = ((j2b) this.h).a.m();
            try {
                ((hz3) ((a04) nj4Var2.get())).a();
                for (Long l : list2) {
                    tf3 tf3VarI = i(l.longValue(), false);
                    if (tf3VarI == null || tf3VarI.a.b == 0) {
                        oi3 oi3Var = tf3.a(l.longValue(), jM, (w6a) nj4Var.get()).a;
                        q(l.longValue(), new tf3(new oi3(((hz3) ((a04) nj4Var2.get())).d.C(oi3Var.c), oi3Var.c), false, (w6a) nj4Var.get()), true, true);
                    } else {
                        c(l.longValue(), new f00(jM, 12));
                    }
                    tf3 tf3VarI2 = i(l.longValue(), false);
                    if (tf3VarI2 != null) {
                        tf3VarI2.b = null;
                        tf3VarI2.c = null;
                        tf3VarI2.o = null;
                    }
                }
                ((hz3) ((a04) nj4Var2.get())).c();
                ((hz3) ((a04) nj4Var2.get())).b();
                nm3 nm3Var = new nm3(list2);
                tt0 tt0Var = this.g;
                tt0Var.c(nm3Var);
                tt0Var.c(new lp3(list2));
            } catch (Throwable th) {
                ((hz3) ((a04) nj4Var2.get())).b();
                throw th;
            }
        }
        if (jArr == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            uj3 uj3Var = (uj3) it2.next();
            if (g(uj3Var.a)) {
                arrayList.add(uj3Var);
            } else {
                arrayList2.add(uj3Var);
            }
        }
        t(arrayList, mi3.a);
        t(arrayList2, mi3.b);
    }

    public final List t(List list, mi3 mi3Var) {
        tf3 tf3Var;
        if (list == null || list.isEmpty()) {
            return Collections.emptyList();
        }
        b();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "ContactController", "storeContactsFromServer, size = " + list.size() + ", type = " + mi3Var, null);
        }
        ((hz3) ((a04) this.f.get())).a();
        long jM = ((j2b) this.h).a.m();
        try {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            yzc yzcVar = ((j2b) this.h).b;
            yzcVar.getClass();
            List<ni3> listD = am7.D(list, new zx1(18, this), new zx1(18, this), mi3Var, timeUnit.toMillis(yzcVar.o(PmsKey.f90noncontactsynctime, TimeUnit.HOURS.toSeconds(24L))), jM);
            uq7 uq7Var = new uq7(listD.size());
            ArrayList arrayList = new ArrayList(listD.size());
            for (ni3 ni3Var : listD) {
                tf3 tf3VarI = i(ni3Var.a, false);
                boolean z = ni3Var.a == ((j2b) this.h).a.s();
                if (tf3VarI != null) {
                    long j = tf3VarI.a.b;
                    tf3Var = j == 0 ? new tf3(new oi3(((hz3) ((a04) this.f.get())).d.C(ni3Var), ni3Var), z, (w6a) this.j.get()) : new tf3(new oi3(j, ni3Var), z, (w6a) this.j.get());
                }
                tf3 tf3Var2 = tf3Var;
                q(tf3Var2.n(), tf3Var2, true, true);
                uq7Var.f(tf3Var2.n(), tf3Var2);
                arrayList.add(Long.valueOf(ni3Var.a));
            }
            if (mi3Var == mi3.a) {
                w(list);
            }
            ((hz3) ((a04) this.f.get())).c();
            f(uq7Var);
            ((hz3) ((a04) this.f.get())).b();
            return arrayList;
        } catch (Throwable th) {
            ((hz3) ((a04) this.f.get())).b();
            throw th;
        }
    }

    public final void u(List list) {
        if (list.isEmpty()) {
            return;
        }
        List listT = t(list, mi3.a);
        nj4 nj4Var = this.o;
        if (nj4Var.get() != null) {
            b92 b92Var = (b92) ((v72) nj4Var.get());
            qod qodVar = b92Var.L0;
            if (qodVar != null) {
                qodVar.cancel((CancellationException) null);
            }
            y82 y82Var = new y82(b92Var, null);
            b92Var.L0 = xs7.E(b92Var.Z, b92Var.Y, null, y82Var, 2);
        }
        this.g.c(new lp3(listT));
    }

    public final void v(List list) {
        if (list.isEmpty()) {
            return;
        }
        List listT = t(list, mi3.b);
        nj4 nj4Var = this.o;
        if (nj4Var.get() != null) {
            b92 b92Var = (b92) ((v72) nj4Var.get());
            qod qodVar = b92Var.L0;
            if (qodVar != null) {
                qodVar.cancel((CancellationException) null);
            }
            y82 y82Var = new y82(b92Var, null);
            b92Var.L0 = xs7.E(b92Var.Z, b92Var.Y, null, y82Var, 2);
        }
        this.g.c(new lp3(listT));
    }

    public final void w(List list) {
        j2b j2bVar = (j2b) this.h;
        long jMax = j2bVar.a.g.getLong("user.contactsLastSync", 0L);
        nu7 nu7Var = am7.c;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jMax = Math.max(jMax, ((uj3) it.next()).b);
        }
        j2bVar.a.k("user.contactsLastSync", Long.valueOf(jMax));
    }

    public final void x(long j, tf3 tf3Var) {
        ydc ydcVar = ((hz3) ((a04) this.f.get())).d;
        ni3 ni3Var = tf3Var.a.c;
        do3 do3VarX = ydcVar.x();
        ConcurrentHashMap concurrentHashMap = ((l16) ((r7e) ydcVar.o).getValue()).a;
        do3VarX.getClass();
        if (ni3Var.a() && ni3Var.j == 0) {
            return;
        }
        aec aecVar = do3VarX.a;
        aecVar.b();
        th thVar = do3VarX.c;
        yz5 yz5VarF = thVar.f();
        yz5VarF.j(1, ni3Var.a);
        yz5VarF.k(2, ni3Var.d());
        yz5VarF.j(3, j);
        try {
            aecVar.c();
            try {
                yz5VarF.n();
                aecVar.r();
                thVar.u(yz5VarF);
                do3VarX.c(ni3Var, concurrentHashMap);
            } finally {
                aecVar.l();
            }
        } catch (Throwable th) {
            thVar.u(yz5VarF);
            throw th;
        }
    }

    public final Set y(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return Collections.emptySet();
        }
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "ContactController", "updateWithPhoneBookData = " + arrayList.size(), null);
        }
        List listJ = j(r, t);
        nu7 nu7Var = am7.c;
        HashMap map = new HashMap();
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ioa ioaVar = (ioa) it.next();
                Iterator it2 = listJ.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        tf3 tf3Var = (tf3) it2.next();
                        if (tf3Var.o() > 0 && ioaVar.Y > 0 && tf3Var.o() == ioaVar.Y) {
                            map.put(Long.valueOf(tf3Var.n()), ioaVar);
                            break;
                        }
                    }
                }
            }
        }
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                c(((Long) entry.getKey()).longValue(), new zx1(17, (ioa) entry.getValue()));
            }
            this.g.c(new lp3(map.keySet()));
        }
        return map.keySet();
    }
}
