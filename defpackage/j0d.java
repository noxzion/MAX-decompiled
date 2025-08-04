package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final class j0d extends c0d {
    public final boolean X;
    public final md4 Y;
    public final String Z = j0d.class.getName();
    public final long b;
    public final List c;
    public final j63 o;

    public j0d(long j, List list, j63 j63Var, boolean z, md4 md4Var) {
        this.b = j;
        this.c = list;
        this.o = j63Var;
        this.X = z;
        this.Y = md4Var;
    }

    @Override // defpackage.c0d
    public final void x() {
        String str;
        RuntimeException runtimeException;
        i22 i22VarB = d().B(this.b);
        if (i22VarB == null) {
            ((r4a) j()).c(new HandledException("chat is null"), true);
            return;
        }
        if (this.c == null) {
            to8 to8VarO = o();
            long j = this.b;
            cw8 cw8VarD = ((hz3) to8VarO.a).c.d();
            aec aecVar = cw8VarD.a;
            aecVar.b();
            yv8 yv8Var = cw8VarD.s;
            yz5 yz5VarF = yv8Var.f();
            yz5VarF.j(1, j);
            yz5VarF.j(2, 0L);
            yz5VarF.j(3, 0L);
            try {
                aecVar.c();
                try {
                    yz5VarF.n();
                    aecVar.r();
                    yv8Var.u(yz5VarF);
                    to8 to8VarO2 = o();
                    long j2 = this.b;
                    cw8 cw8VarD2 = ((hz3) to8VarO2.a).c.d();
                    aecVar = cw8VarD2.a;
                    aecVar.b();
                    th thVar = cw8VarD2.l;
                    yz5 yz5VarF2 = thVar.f();
                    cw8VarD2.a().getClass();
                    yz5VarF2.j(1, 10);
                    yz5VarF2.j(2, j2);
                    yz5VarF2.j(3, 0L);
                    yz5VarF2.j(4, 0L);
                    try {
                        aecVar.c();
                        try {
                            yz5VarF2.n();
                            aecVar.r();
                            thVar.u(yz5VarF2);
                            if (this.Y == md4.REGULAR) {
                                d().v(this.b);
                            }
                            pk pkVarA = a();
                            long j3 = this.b;
                            md4 md4Var = this.Y;
                            gy9 gy9Var = (gy9) pkVarA;
                            if (gy9Var.o(j3)) {
                                gy9.w(gy9Var, new m89(((j2b) gy9Var.z()).a.n(), j3, 0L, 0L, md4Var));
                            }
                            t().c(new l89(this.b, 0L, 0L, this.Y));
                            return;
                        } finally {
                        }
                    } catch (Throwable th) {
                        thVar.u(yz5VarF2);
                        throw th;
                    }
                } finally {
                }
            } catch (Throwable th2) {
                yv8Var.u(yz5VarF);
                throw th2;
            }
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            vo8 vo8VarQ = o().q(((Number) it.next()).longValue());
            if (vo8VarQ != null) {
                if (vo8VarQ.c == 0) {
                    arrayList2.add(vo8VarQ);
                    m().a(vo8VarQ);
                } else {
                    arrayList.add(vo8VarQ);
                }
            }
        }
        long j4 = i22VarB.b.a;
        boolean zIsEmpty = arrayList.isEmpty();
        ls8 ls8Var = ls8.DELETED;
        if (zIsEmpty) {
            str = ", messages.size() = ";
        } else {
            int size = arrayList.size();
            StringBuilder sb = new StringBuilder("deleteServerMessages: chatId = ");
            long j5 = this.b;
            sb.append(j5);
            sb.append(", messages.size() = ");
            sb.append(size);
            udd.q(this.Z, sb.toString());
            ArrayList arrayList3 = new ArrayList(arrayList.size());
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                try {
                    arrayList3.add(Long.valueOf(((vo8) it2.next()).b));
                } finally {
                }
            }
            ((hz3) o().a).c.d().o(j5, arrayList3, ls8Var);
            pk pkVarA2 = a();
            ArrayList arrayList4 = new ArrayList(arrayList.size());
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                try {
                    arrayList4.add(Long.valueOf(((vo8) it3.next()).c));
                } finally {
                }
            }
            str = ", messages.size() = ";
            ((gy9) pkVarA2).C(this.b, j4, arrayList3, arrayList4, this.o, this.X, this.Y);
            y(arrayList);
        }
        if (!arrayList2.isEmpty()) {
            udd.q(this.Z, "deleteLocalMessages: chatId = " + this.b + str + arrayList2.size());
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                vo8 vo8Var = (vo8) it4.next();
                d0d d0dVar = this.a;
                if (d0dVar == null) {
                    d0dVar = null;
                }
                zs8 zs8Var = (zs8) d0dVar.z.getValue();
                long j6 = vo8Var.b;
                fn6 fn6Var = udd.e;
                if (fn6Var != null) {
                    zs8Var.getClass();
                    if (fn6Var.c()) {
                        fn6Var.d(tn7.X, "zs8", us8.i(j6, "cancel: messageId="), null);
                    }
                }
                ((uc5) zs8Var.c.getValue()).a(j6);
            }
            to8 to8VarO3 = o();
            long j7 = this.b;
            ArrayList arrayList5 = new ArrayList(arrayList2.size());
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                try {
                    arrayList5.add(Long.valueOf(((vo8) it5.next()).b));
                } finally {
                }
            }
            ((hz3) to8VarO3.a).c.d().o(j7, arrayList5, ls8Var);
            y(arrayList2);
        }
        if (this.c.contains(Long.valueOf(i22VarB.b.j))) {
            d().v(this.b);
        } else if (this.c.contains(Long.valueOf(i22VarB.b.x))) {
            d().u(this.b, null, 0L);
        }
        t().c(new l89(this.b, this.c, null));
    }

    public final void y(ArrayList arrayList) {
        i22 i22VarB;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            vo8 vo8Var = (vo8) it.next();
            if (vo8Var != null && (i22VarB = d().B(vo8Var.x0)) != null) {
                d0d d0dVar = this.a;
                if (d0dVar == null) {
                    d0dVar = null;
                }
                eha ehaVar = (eha) d0dVar.p.getValue();
                long j = i22VarB.b.a;
                ehaVar.getClass();
                eha.b(j, vo8Var.b);
            }
        }
    }
}
