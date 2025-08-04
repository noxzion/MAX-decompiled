package defpackage;

import androidx.media3.exoplayer.source.BehindLiveWindowException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class e64 {
    public final lj7 a;
    public final j8e b;
    public final int[] c;
    public final int d;
    public final qz3 e;
    public final long f;
    public final int g;
    public final wya h;
    public final a64[] i;
    public g55 j;
    public ey3 k;
    public int l;
    public BehindLiveWindowException m;
    public boolean n;

    public e64(a84 a84Var, lj7 lj7Var, ey3 ey3Var, j8e j8eVar, int i, int[] iArr, g55 g55Var, int i2, qz3 qz3Var, long j, int i3, boolean z, ArrayList arrayList, wya wyaVar) {
        this.a = lj7Var;
        this.k = ey3Var;
        this.b = j8eVar;
        this.c = iArr;
        this.j = g55Var;
        this.d = i2;
        this.e = qz3Var;
        this.l = i;
        this.f = j;
        this.g = i3;
        this.h = wyaVar;
        long jD = ey3Var.d(i);
        ArrayList arrayListA = a();
        this.i = new a64[g55Var.length()];
        int i4 = 0;
        while (i4 < this.i.length) {
            kac kacVar = (kac) arrayListA.get(g55Var.f(i4));
            hj0 hj0VarC = j8eVar.C(kacVar.b);
            int i5 = i4;
            this.i[i5] = new a64(jD, kacVar, hj0VarC == null ? (hj0) kacVar.b.get(0) : hj0VarC, a84Var.b(i2, kacVar.a, z, arrayList, wyaVar), 0L, kacVar.c(), 1);
            i4 = i5 + 1;
        }
    }

    public final ArrayList a() {
        List list = this.k.b(this.l).c;
        ArrayList arrayList = new ArrayList();
        for (int i : this.c) {
            arrayList.addAll(((y8) list.get(i)).c);
        }
        return arrayList;
    }

    public final a64 b(int i) {
        a64[] a64VarArr = this.i;
        a64 a64Var = a64VarArr[i];
        hj0 hj0VarC = this.b.C(((kac) a64Var.e).b);
        if (hj0VarC == null || hj0VarC.equals((hj0) a64Var.f)) {
            return a64Var;
        }
        a64 a64Var2 = new a64(a64Var.b, (kac) a64Var.e, hj0VarC, (ay2) a64Var.d, a64Var.c, (wy3) a64Var.g, 1);
        a64VarArr[i] = a64Var2;
        return a64Var2;
    }

    public final void c(g55 g55Var) {
        this.j = g55Var;
    }
}
