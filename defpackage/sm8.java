package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* loaded from: classes.dex */
public final class sm8 implements r88, p88 {
    public p88 Y;
    public voe Z;
    public final r88[] a;
    public final IdentityHashMap b;
    public final lu7 c;
    public r88[] w0;
    public wwc x0;
    public final ArrayList o = new ArrayList();
    public final HashMap X = new HashMap();

    public sm8(lu7 lu7Var, long[] jArr, r88... r88VarArr) {
        this.c = lu7Var;
        this.a = r88VarArr;
        lu7Var.getClass();
        this.x0 = new wwc(9, new jyc[0]);
        this.b = new IdentityHashMap();
        this.w0 = new r88[0];
        for (int i = 0; i < r88VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.a[i] = new qm8(r88VarArr[i], j);
            }
        }
    }

    @Override // defpackage.r88
    public final long D(long j, wtc wtcVar) {
        r88[] r88VarArr = this.w0;
        return (r88VarArr.length > 0 ? r88VarArr[0] : this.a[0]).D(j, wtcVar);
    }

    @Override // defpackage.jyc
    public final boolean F(long j) {
        ArrayList arrayList = this.o;
        if (arrayList.isEmpty()) {
            return this.x0.F(j);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((r88) arrayList.get(i)).F(j);
        }
        return false;
    }

    @Override // defpackage.r88
    public final void L(p88 p88Var, long j) {
        this.Y = p88Var;
        ArrayList arrayList = this.o;
        r88[] r88VarArr = this.a;
        Collections.addAll(arrayList, r88VarArr);
        for (r88 r88Var : r88VarArr) {
            r88Var.L(this, j);
        }
    }

    @Override // defpackage.r88
    public final long M(f55[] f55VarArr, boolean[] zArr, xjc[] xjcVarArr, boolean[] zArr2, long j) {
        HashMap map;
        IdentityHashMap identityHashMap;
        r88[] r88VarArr;
        HashMap map2;
        ArrayList arrayList;
        int[] iArr = new int[f55VarArr.length];
        int[] iArr2 = new int[f55VarArr.length];
        int i = 0;
        while (true) {
            int length = f55VarArr.length;
            map = this.X;
            identityHashMap = this.b;
            r88VarArr = this.a;
            if (i >= length) {
                break;
            }
            xjc xjcVar = xjcVarArr[i];
            Integer num = xjcVar == null ? null : (Integer) identityHashMap.get(xjcVar);
            iArr[i] = num == null ? -1 : num.intValue();
            iArr2[i] = -1;
            f55 f55Var = f55VarArr[i];
            if (f55Var != null) {
                toe toeVar = (toe) map.get(f55Var.a());
                toeVar.getClass();
                int i2 = 0;
                while (true) {
                    if (i2 >= r88VarArr.length) {
                        break;
                    }
                    if (r88VarArr[i2].p().b(toeVar) != -1) {
                        iArr2[i] = i2;
                        break;
                    }
                    i2++;
                }
            }
            i++;
        }
        identityHashMap.clear();
        int length2 = f55VarArr.length;
        xjc[] xjcVarArr2 = new xjc[length2];
        xjc[] xjcVarArr3 = new xjc[f55VarArr.length];
        f55[] f55VarArr2 = new f55[f55VarArr.length];
        ArrayList arrayList2 = new ArrayList(r88VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < r88VarArr.length) {
            int i4 = 0;
            while (i4 < f55VarArr.length) {
                xjcVarArr3[i4] = iArr[i4] == i3 ? xjcVarArr[i4] : null;
                if (iArr2[i4] == i3) {
                    f55 f55Var2 = f55VarArr[i4];
                    f55Var2.getClass();
                    arrayList = arrayList2;
                    toe toeVar2 = (toe) map.get(f55Var2.a());
                    toeVar2.getClass();
                    map2 = map;
                    f55VarArr2[i4] = new om8(f55Var2, toeVar2);
                } else {
                    map2 = map;
                    arrayList = arrayList2;
                    f55VarArr2[i4] = null;
                }
                i4++;
                arrayList2 = arrayList;
                map = map2;
            }
            HashMap map3 = map;
            ArrayList arrayList3 = arrayList2;
            int i5 = i3;
            f55[] f55VarArr3 = f55VarArr2;
            long jM = r88VarArr[i3].M(f55VarArr2, zArr, xjcVarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = jM;
            } else if (jM != j2) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z = false;
            for (int i6 = 0; i6 < f55VarArr.length; i6++) {
                if (iArr2[i6] == i5) {
                    xjc xjcVar2 = xjcVarArr3[i6];
                    xjcVar2.getClass();
                    xjcVarArr2[i6] = xjcVarArr3[i6];
                    identityHashMap.put(xjcVar2, Integer.valueOf(i5));
                    z = true;
                } else if (iArr[i6] == i5) {
                    swb.h(xjcVarArr3[i6] == null);
                }
            }
            if (z) {
                arrayList3.add(r88VarArr[i5]);
            }
            i3 = i5 + 1;
            arrayList2 = arrayList3;
            f55VarArr2 = f55VarArr3;
            map = map3;
        }
        System.arraycopy(xjcVarArr2, 0, xjcVarArr, 0, length2);
        r88[] r88VarArr2 = (r88[]) arrayList2.toArray(new r88[0]);
        this.w0 = r88VarArr2;
        this.c.getClass();
        this.x0 = new wwc(9, r88VarArr2);
        return j2;
    }

    @Override // defpackage.jyc
    public final boolean b() {
        return this.x0.b();
    }

    @Override // defpackage.hyc
    public final void c(jyc jycVar) {
        p88 p88Var = this.Y;
        p88Var.getClass();
        p88Var.c(this);
    }

    @Override // defpackage.p88
    public final void d(r88 r88Var) {
        ArrayList arrayList = this.o;
        arrayList.remove(r88Var);
        if (arrayList.isEmpty()) {
            r88[] r88VarArr = this.a;
            int i = 0;
            for (r88 r88Var2 : r88VarArr) {
                i += r88Var2.p().a;
            }
            toe[] toeVarArr = new toe[i];
            int i2 = 0;
            for (int i3 = 0; i3 < r88VarArr.length; i3++) {
                voe voeVarP = r88VarArr[i3].p();
                int i4 = voeVarP.a;
                int i5 = 0;
                while (i5 < i4) {
                    toe toeVarA = voeVarP.a(i5);
                    String str = toeVarA.b;
                    StringBuilder sb = new StringBuilder(me4.e(12, str));
                    sb.append(i3);
                    sb.append(":");
                    sb.append(str);
                    toe toeVar = new toe(sb.toString(), toeVarA.c);
                    this.X.put(toeVar, toeVarA);
                    toeVarArr[i2] = toeVar;
                    i5++;
                    i2++;
                }
            }
            this.Z = new voe(toeVarArr);
            p88 p88Var = this.Y;
            p88Var.getClass();
            p88Var.d(this);
        }
    }

    @Override // defpackage.jyc
    public final long f() {
        return this.x0.f();
    }

    @Override // defpackage.r88
    public final void i() {
        for (r88 r88Var : this.a) {
            r88Var.i();
        }
    }

    @Override // defpackage.r88
    public final long k(long j) {
        long jK = this.w0[0].k(j);
        int i = 1;
        while (true) {
            r88[] r88VarArr = this.w0;
            if (i >= r88VarArr.length) {
                return jK;
            }
            if (r88VarArr[i].k(jK) != jK) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i++;
        }
    }

    @Override // defpackage.r88
    public final long o() {
        long j = -9223372036854775807L;
        for (r88 r88Var : this.w0) {
            long jO = r88Var.o();
            if (jO == -9223372036854775807L) {
                if (j != -9223372036854775807L && r88Var.k(j) != j) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j == -9223372036854775807L) {
                for (r88 r88Var2 : this.w0) {
                    if (r88Var2 == r88Var) {
                        break;
                    }
                    if (r88Var2.k(jO) != jO) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j = jO;
            } else if (jO != j) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j;
    }

    @Override // defpackage.r88
    public final voe p() {
        voe voeVar = this.Z;
        voeVar.getClass();
        return voeVar;
    }

    @Override // defpackage.jyc
    public final long r() {
        return this.x0.r();
    }

    @Override // defpackage.r88
    public final void s(long j, boolean z) {
        for (r88 r88Var : this.w0) {
            r88Var.s(j, z);
        }
    }

    @Override // defpackage.jyc
    public final void u(long j) {
        this.x0.u(j);
    }
}
