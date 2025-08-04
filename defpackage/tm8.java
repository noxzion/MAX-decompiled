package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* loaded from: classes.dex */
public final class tm8 implements s88, q88 {
    public q88 Y;
    public woe Z;
    public final s88[] a;
    public final IdentityHashMap b;
    public final s59 c;
    public s88[] w0;
    public y83 x0;
    public final ArrayList o = new ArrayList();
    public final HashMap X = new HashMap();

    public tm8(s59 s59Var, long[] jArr, s88... s88VarArr) {
        this.c = s59Var;
        this.a = s88VarArr;
        s59Var.getClass();
        po5 po5Var = ws6.b;
        e8c e8cVar = e8c.X;
        this.x0 = new y83(e8cVar, e8cVar);
        this.b = new IdentityHashMap();
        this.w0 = new s88[0];
        for (int i = 0; i < s88VarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.a[i] = new dje(s88VarArr[i], j);
            }
        }
    }

    @Override // defpackage.kyc
    public final boolean b() {
        return this.x0.b();
    }

    @Override // defpackage.q88
    public final void c(s88 s88Var) {
        ArrayList arrayList = this.o;
        arrayList.remove(s88Var);
        if (arrayList.isEmpty()) {
            s88[] s88VarArr = this.a;
            int i = 0;
            for (s88 s88Var2 : s88VarArr) {
                i += s88Var2.p().a;
            }
            uoe[] uoeVarArr = new uoe[i];
            int i2 = 0;
            for (int i3 = 0; i3 < s88VarArr.length; i3++) {
                woe woeVarP = s88VarArr[i3].p();
                int i4 = woeVarP.a;
                int i5 = 0;
                while (i5 < i4) {
                    uoe uoeVarA = woeVarP.a(i5);
                    xu5[] xu5VarArr = new xu5[uoeVarA.a];
                    for (int i6 = 0; i6 < uoeVarA.a; i6++) {
                        xu5 xu5Var = uoeVarA.d[i6];
                        uu5 uu5VarA = xu5Var.a();
                        StringBuilder sb = new StringBuilder();
                        sb.append(i3);
                        sb.append(":");
                        String str = xu5Var.a;
                        if (str == null) {
                            str = "";
                        }
                        sb.append(str);
                        uu5VarA.a = sb.toString();
                        xu5VarArr[i6] = uu5VarA.a();
                    }
                    uoe uoeVar = new uoe(i3 + ":" + uoeVarA.b, xu5VarArr);
                    this.X.put(uoeVar, uoeVarA);
                    uoeVarArr[i2] = uoeVar;
                    i5++;
                    i2++;
                }
            }
            this.Z = new woe(uoeVarArr);
            q88 q88Var = this.Y;
            q88Var.getClass();
            q88Var.c(this);
        }
    }

    @Override // defpackage.kyc
    public final long f() {
        return this.x0.f();
    }

    @Override // defpackage.s88
    public final long g(g55[] g55VarArr, boolean[] zArr, yjc[] yjcVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        ArrayList arrayList;
        int[] iArr = new int[g55VarArr.length];
        int[] iArr2 = new int[g55VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            int length = g55VarArr.length;
            identityHashMap = this.b;
            if (i2 >= length) {
                break;
            }
            yjc yjcVar = yjcVarArr[i2];
            Integer num = yjcVar == null ? null : (Integer) identityHashMap.get(yjcVar);
            iArr[i2] = num == null ? -1 : num.intValue();
            g55 g55Var = g55VarArr[i2];
            if (g55Var != null) {
                String str = g55Var.a().b;
                iArr2[i2] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i2] = -1;
            }
            i2++;
        }
        identityHashMap.clear();
        int length2 = g55VarArr.length;
        yjc[] yjcVarArr2 = new yjc[length2];
        yjc[] yjcVarArr3 = new yjc[g55VarArr.length];
        g55[] g55VarArr2 = new g55[g55VarArr.length];
        s88[] s88VarArr = this.a;
        ArrayList arrayList2 = new ArrayList(s88VarArr.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < s88VarArr.length) {
            int i4 = i;
            while (i4 < g55VarArr.length) {
                yjcVarArr3[i4] = iArr[i4] == i3 ? yjcVarArr[i4] : null;
                if (iArr2[i4] == i3) {
                    g55 g55Var2 = g55VarArr[i4];
                    g55Var2.getClass();
                    arrayList = arrayList2;
                    uoe uoeVar = (uoe) this.X.get(g55Var2.a());
                    uoeVar.getClass();
                    g55VarArr2[i4] = new pm8(g55Var2, uoeVar);
                } else {
                    arrayList = arrayList2;
                    g55VarArr2[i4] = null;
                }
                i4++;
                arrayList2 = arrayList;
            }
            ArrayList arrayList3 = arrayList2;
            int i5 = i3;
            s88[] s88VarArr2 = s88VarArr;
            g55[] g55VarArr3 = g55VarArr2;
            long jG = s88VarArr[i3].g(g55VarArr2, zArr, yjcVarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = jG;
            } else if (jG != j2) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z = false;
            for (int i6 = 0; i6 < g55VarArr.length; i6++) {
                if (iArr2[i6] == i5) {
                    yjc yjcVar2 = yjcVarArr3[i6];
                    yjcVar2.getClass();
                    yjcVarArr2[i6] = yjcVarArr3[i6];
                    identityHashMap.put(yjcVar2, Integer.valueOf(i5));
                    z = true;
                } else if (iArr[i6] == i5) {
                    oyb.k(yjcVarArr3[i6] == null);
                }
            }
            if (z) {
                arrayList3.add(s88VarArr2[i5]);
            }
            i3 = i5 + 1;
            arrayList2 = arrayList3;
            s88VarArr = s88VarArr2;
            g55VarArr2 = g55VarArr3;
            i = 0;
        }
        int i7 = i;
        ArrayList arrayList4 = arrayList2;
        System.arraycopy(yjcVarArr2, i7, yjcVarArr, i7, length2);
        this.w0 = (s88[]) arrayList4.toArray(new s88[i7]);
        AbstractList abstractListS = jjd.S(new be8(9), arrayList4);
        this.c.getClass();
        this.x0 = new y83(arrayList4, abstractListS);
        return j2;
    }

    @Override // defpackage.s88
    public final long h(long j, xtc xtcVar) {
        s88[] s88VarArr = this.w0;
        return (s88VarArr.length > 0 ? s88VarArr[0] : this.a[0]).h(j, xtcVar);
    }

    @Override // defpackage.s88
    public final void i() {
        for (s88 s88Var : this.a) {
            s88Var.i();
        }
    }

    @Override // defpackage.iyc
    public final void j(kyc kycVar) {
        q88 q88Var = this.Y;
        q88Var.getClass();
        q88Var.j(this);
    }

    @Override // defpackage.s88
    public final long k(long j) {
        long jK = this.w0[0].k(j);
        int i = 1;
        while (true) {
            s88[] s88VarArr = this.w0;
            if (i >= s88VarArr.length) {
                return jK;
            }
            if (s88VarArr[i].k(jK) != jK) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i++;
        }
    }

    @Override // defpackage.s88
    public final void l(q88 q88Var, long j) {
        this.Y = q88Var;
        ArrayList arrayList = this.o;
        s88[] s88VarArr = this.a;
        Collections.addAll(arrayList, s88VarArr);
        for (s88 s88Var : s88VarArr) {
            s88Var.l(this, j);
        }
    }

    @Override // defpackage.kyc
    public final boolean m(qj7 qj7Var) {
        ArrayList arrayList = this.o;
        if (arrayList.isEmpty()) {
            return this.x0.m(qj7Var);
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((s88) arrayList.get(i)).m(qj7Var);
        }
        return false;
    }

    @Override // defpackage.s88
    public final long o() {
        long j = -9223372036854775807L;
        for (s88 s88Var : this.w0) {
            long jO = s88Var.o();
            if (jO == -9223372036854775807L) {
                if (j != -9223372036854775807L && s88Var.k(j) != j) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j == -9223372036854775807L) {
                for (s88 s88Var2 : this.w0) {
                    if (s88Var2 == s88Var) {
                        break;
                    }
                    if (s88Var2.k(jO) != jO) {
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

    @Override // defpackage.s88
    public final woe p() {
        woe woeVar = this.Z;
        woeVar.getClass();
        return woeVar;
    }

    @Override // defpackage.kyc
    public final long r() {
        return this.x0.r();
    }

    @Override // defpackage.s88
    public final void s(long j, boolean z) {
        for (s88 s88Var : this.w0) {
            s88Var.s(j, z);
        }
    }

    @Override // defpackage.kyc
    public final void u(long j) {
        this.x0.u(j);
    }
}
