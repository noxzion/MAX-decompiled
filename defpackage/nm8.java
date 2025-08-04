package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class nm8 implements ww3 {
    public static final n93 b;
    public final ArrayList a = new ArrayList();

    static {
        og9 og9Var = og9.a;
        be8 be8Var = new be8(7);
        og9Var.getClass();
        lu0 lu0Var = new lu0(be8Var, og9Var);
        xcc xccVar = xcc.a;
        be8 be8Var2 = new be8(8);
        xccVar.getClass();
        b = new n93(lu0Var, new lu0(be8Var2, xccVar));
    }

    @Override // defpackage.ww3
    public final long a(long j) {
        int i = 0;
        long jMin = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                break;
            }
            long j2 = ((xw3) arrayList.get(i)).b;
            long j3 = ((xw3) arrayList.get(i)).d;
            if (j < j2) {
                jMin = jMin == -9223372036854775807L ? j2 : Math.min(jMin, j2);
            } else {
                if (j < j3) {
                    jMin = jMin == -9223372036854775807L ? j3 : Math.min(jMin, j3);
                }
                i++;
            }
        }
        if (jMin != -9223372036854775807L) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.ww3
    public final boolean b(xw3 xw3Var, long j) {
        long j2 = xw3Var.b;
        oyb.d(j2 != -9223372036854775807L);
        oyb.d(xw3Var.c != -9223372036854775807L);
        boolean z = j2 <= j && j < xw3Var.d;
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j2 >= ((xw3) arrayList.get(size)).b) {
                arrayList.add(size + 1, xw3Var);
                return z;
            }
        }
        arrayList.add(0, xw3Var);
        return z;
    }

    @Override // defpackage.ww3
    public final ws6 c(long j) {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            if (j >= ((xw3) arrayList.get(0)).b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    xw3 xw3Var = (xw3) arrayList.get(i);
                    if (j >= xw3Var.b && j < xw3Var.d) {
                        arrayList2.add(xw3Var);
                    }
                    if (j < xw3Var.b) {
                        break;
                    }
                }
                e8c e8cVarR = ws6.r(b, arrayList2);
                ts6 ts6VarI = ws6.i();
                for (int i2 = 0; i2 < e8cVarR.size(); i2++) {
                    ts6VarI.f(((xw3) e8cVarR.get(i2)).a);
                }
                return ts6VarI.j();
            }
        }
        return ws6.m();
    }

    @Override // defpackage.ww3
    public final void clear() {
        this.a.clear();
    }

    @Override // defpackage.ww3
    public final long d(long j) {
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j < ((xw3) arrayList.get(0)).b) {
            return -9223372036854775807L;
        }
        long jMax = ((xw3) arrayList.get(0)).b;
        for (int i = 0; i < arrayList.size(); i++) {
            long j2 = ((xw3) arrayList.get(i)).b;
            long j3 = ((xw3) arrayList.get(i)).d;
            if (j3 > j) {
                if (j2 > j) {
                    break;
                }
                jMax = Math.max(jMax, j2);
            } else {
                jMax = Math.max(jMax, j3);
            }
        }
        return jMax;
    }

    @Override // defpackage.ww3
    public final void e(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i >= arrayList.size()) {
                return;
            }
            long j2 = ((xw3) arrayList.get(i)).b;
            if (j > j2 && j > ((xw3) arrayList.get(i)).d) {
                arrayList.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }
}
