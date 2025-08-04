package defpackage;

import com.google.android.exoplayer2.source.BehindLiveWindowException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class d64 {
    public final kj7 a;
    public final b0d b;
    public final int[] c;
    public final int d;
    public final oz3 e;
    public final long f;
    public final vya g;
    public final a64[] h;
    public f55 i;
    public dy3 j;
    public int k;
    public BehindLiveWindowException l;
    public boolean m;

    public d64(kj7 kj7Var, dy3 dy3Var, b0d b0dVar, int i, int[] iArr, f55 f55Var, int i2, oz3 oz3Var, long j, boolean z, ArrayList arrayList, vya vyaVar) {
        d75 my5Var;
        this.a = kj7Var;
        this.j = dy3Var;
        this.b = b0dVar;
        this.c = iArr;
        this.i = f55Var;
        this.d = i2;
        this.e = oz3Var;
        this.k = i;
        this.f = j;
        this.g = vyaVar;
        long jD = dy3Var.d(i);
        ArrayList arrayListA = a();
        this.h = new a64[f55Var.length()];
        int i3 = 0;
        while (i3 < this.h.length) {
            jac jacVar = (jac) arrayListA.get(f55Var.f(i3));
            gj0 gj0VarA = b0dVar.A(jacVar.b);
            a64[] a64VarArr = this.h;
            gj0 gj0Var = gj0VarA == null ? (gj0) jacVar.b.get(0) : gj0VarA;
            vu5 vu5Var = jacVar.a;
            String str = vu5Var.z0;
            pt0 pt0Var = null;
            if (b49.i(str)) {
                if ("application/x-rawcc".equals(str)) {
                    my5Var = new eyb(vu5Var);
                } else {
                    int i4 = i3;
                    a64VarArr[i4] = new a64(jD, jacVar, gj0Var, pt0Var, 0L, jacVar.c(), 0);
                    i3 = i4 + 1;
                }
            } else if (str != null && (str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska"))) {
                my5Var = new xw7(1);
            } else {
                my5Var = new my5(z ? 4 : 0, null, arrayList, vyaVar);
            }
            pt0Var = new pt0(my5Var, i2, vu5Var);
            int i42 = i3;
            a64VarArr[i42] = new a64(jD, jacVar, gj0Var, pt0Var, 0L, jacVar.c(), 0);
            i3 = i42 + 1;
        }
    }

    public final ArrayList a() {
        List list = this.j.b(this.k).c;
        ArrayList arrayList = new ArrayList();
        for (int i : this.c) {
            arrayList.addAll(((x8) list.get(i)).c);
        }
        return arrayList;
    }

    public final a64 b(int i) {
        a64[] a64VarArr = this.h;
        a64 a64Var = a64VarArr[i];
        gj0 gj0VarA = this.b.A(((jac) a64Var.e).b);
        if (gj0VarA == null || gj0VarA.equals((gj0) a64Var.f)) {
            return a64Var;
        }
        a64 a64Var2 = new a64(a64Var.b, (jac) a64Var.e, gj0VarA, (pt0) a64Var.d, a64Var.c, (vy3) a64Var.g, 0);
        a64VarArr[i] = a64Var2;
        return a64Var2;
    }
}
