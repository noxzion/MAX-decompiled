package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class hic {
    public lrf a;
    public ArrayList b;

    public static long a(se4 se4Var, long j) {
        lrf lrfVar = se4Var.d;
        if (lrfVar instanceof pf6) {
            return j;
        }
        ArrayList arrayList = se4Var.k;
        int size = arrayList.size();
        long jMin = j;
        for (int i = 0; i < size; i++) {
            pe4 pe4Var = (pe4) arrayList.get(i);
            if (pe4Var instanceof se4) {
                se4 se4Var2 = (se4) pe4Var;
                if (se4Var2.d != lrfVar) {
                    jMin = Math.min(jMin, a(se4Var2, se4Var2.f + j));
                }
            }
        }
        if (se4Var != lrfVar.i) {
            return jMin;
        }
        long j2 = lrfVar.j();
        long j3 = j - j2;
        return Math.min(Math.min(jMin, a(lrfVar.h, j3)), j3 - r9.f);
    }

    public static long b(se4 se4Var, long j) {
        lrf lrfVar = se4Var.d;
        if (lrfVar instanceof pf6) {
            return j;
        }
        ArrayList arrayList = se4Var.k;
        int size = arrayList.size();
        long jMax = j;
        for (int i = 0; i < size; i++) {
            pe4 pe4Var = (pe4) arrayList.get(i);
            if (pe4Var instanceof se4) {
                se4 se4Var2 = (se4) pe4Var;
                if (se4Var2.d != lrfVar) {
                    jMax = Math.max(jMax, b(se4Var2, se4Var2.f + j));
                }
            }
        }
        if (se4Var != lrfVar.h) {
            return jMax;
        }
        long j2 = lrfVar.j();
        long j3 = j + j2;
        return Math.max(Math.max(jMax, b(lrfVar.i, j3)), j3 - r9.f);
    }
}
