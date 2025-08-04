package defpackage;

import java.util.ArrayList;
import java.util.TreeSet;

/* loaded from: classes.dex */
public final class dw0 {
    public final int a;
    public final String b;
    public final TreeSet c = new TreeSet();
    public final ArrayList d = new ArrayList();
    public z54 e;

    public dw0(int i, String str, z54 z54Var) {
        this.a = i;
        this.b = str;
        this.e = z54Var;
    }

    public final long a(long j, long j2) {
        oyb.d(j >= 0);
        oyb.d(j2 >= 0);
        pgd pgdVarB = b(j, j2);
        boolean z = true ^ pgdVarB.o;
        long j3 = pgdVarB.c;
        if (z) {
            return -Math.min(j3 != -1 ? j3 : Long.MAX_VALUE, j2);
        }
        long j4 = j + j2;
        long j5 = j4 >= 0 ? j4 : Long.MAX_VALUE;
        long jMax = pgdVarB.b + j3;
        if (jMax < j5) {
            for (pgd pgdVar : this.c.tailSet(pgdVarB, false)) {
                long j6 = pgdVar.b;
                if (j6 > jMax) {
                    break;
                }
                jMax = Math.max(jMax, j6 + pgdVar.c);
                if (jMax >= j5) {
                    break;
                }
            }
        }
        return Math.min(jMax - j, j2);
    }

    public final pgd b(long j, long j2) {
        pgd pgdVar = new pgd(this.b, j, -1L, -9223372036854775807L, null);
        TreeSet treeSet = this.c;
        pgd pgdVar2 = (pgd) treeSet.floor(pgdVar);
        if (pgdVar2 != null && pgdVar2.b + pgdVar2.c > j) {
            return pgdVar2;
        }
        pgd pgdVar3 = (pgd) treeSet.ceiling(pgdVar);
        if (pgdVar3 != null) {
            long j3 = pgdVar3.b - j;
            j2 = j2 == -1 ? j3 : Math.min(j3, j2);
        }
        return new pgd(this.b, j, j2, -9223372036854775807L, null);
    }

    public final boolean c(long j, long j2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                return false;
            }
            bw0 bw0Var = (bw0) arrayList.get(i);
            long j3 = bw0Var.b;
            long j4 = bw0Var.a;
            if (j3 == -1) {
                if (j >= j4) {
                    return true;
                }
            } else if (j2 != -1 && j4 <= j && j + j2 <= j4 + j3) {
                return true;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dw0.class != obj.getClass()) {
            return false;
        }
        dw0 dw0Var = (dw0) obj;
        return this.a == dw0Var.a && this.b.equals(dw0Var.b) && this.c.equals(dw0Var.c) && this.e.equals(dw0Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + me4.d(this.a * 31, 31, this.b);
    }
}
