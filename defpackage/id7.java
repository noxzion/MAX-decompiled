package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class id7 {
    public static boolean p = false;
    public static int q = 1000;
    public final v3b c;
    public as[] f;
    public final jg8 l;
    public as o;
    public boolean a = false;
    public int b = 0;
    public int d = 32;
    public int e = 32;
    public boolean g = false;
    public boolean[] h = new boolean[32];
    public int i = 1;
    public int j = 0;
    public int k = 32;
    public nld[] m = new nld[q];
    public int n = 0;

    public id7() {
        this.f = null;
        this.f = new as[32];
        s();
        jg8 jg8Var = new jg8(3);
        jg8Var.c = new o0b();
        jg8Var.b = new o0b();
        jg8Var.o = new nld[32];
        this.l = jg8Var;
        v3b v3bVar = new v3b(jg8Var);
        v3bVar.f = new nld[128];
        v3bVar.g = new nld[128];
        v3bVar.h = 0;
        v3bVar.i = new mn(v3bVar);
        this.c = v3bVar;
        this.o = new as(jg8Var);
    }

    public static int n(Object obj) {
        nld nldVar = ((me3) obj).i;
        if (nldVar != null) {
            return (int) (nldVar.X + 0.5f);
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v0 */
    public final nld a(int i) {
        o0b o0bVar = (o0b) this.l.b;
        int i2 = o0bVar.b;
        nld nldVar = null;
        if (i2 > 0) {
            int i3 = i2 - 1;
            ?? r3 = o0bVar.a;
            ?? r4 = r3[i3];
            r3[i3] = 0;
            o0bVar.b = i3;
            nldVar = r4;
        }
        nld nldVar2 = nldVar;
        if (nldVar2 == null) {
            nldVar2 = new nld(i);
            nldVar2.A0 = i;
        } else {
            nldVar2.c();
            nldVar2.A0 = i;
        }
        int i4 = this.n;
        int i5 = q;
        if (i4 >= i5) {
            int i6 = i5 * 2;
            q = i6;
            this.m = (nld[]) Arrays.copyOf(this.m, i6);
        }
        nld[] nldVarArr = this.m;
        int i7 = this.n;
        this.n = i7 + 1;
        nldVarArr[i7] = nldVar2;
        return nldVar2;
    }

    public final void b(nld nldVar, nld nldVar2, int i, float f, nld nldVar3, nld nldVar4, int i2, int i3) {
        as asVarL = l();
        if (nldVar2 == nldVar3) {
            asVarL.d.j(nldVar, 1.0f);
            asVarL.d.j(nldVar4, 1.0f);
            asVarL.d.j(nldVar2, -2.0f);
        } else if (f == 0.5f) {
            asVarL.d.j(nldVar, 1.0f);
            asVarL.d.j(nldVar2, -1.0f);
            asVarL.d.j(nldVar3, -1.0f);
            asVarL.d.j(nldVar4, 1.0f);
            if (i > 0 || i2 > 0) {
                asVarL.b = (-i) + i2;
            }
        } else if (f <= 0.0f) {
            asVarL.d.j(nldVar, -1.0f);
            asVarL.d.j(nldVar2, 1.0f);
            asVarL.b = i;
        } else if (f >= 1.0f) {
            asVarL.d.j(nldVar4, -1.0f);
            asVarL.d.j(nldVar3, 1.0f);
            asVarL.b = -i2;
        } else {
            float f2 = 1.0f - f;
            asVarL.d.j(nldVar, f2 * 1.0f);
            asVarL.d.j(nldVar2, f2 * (-1.0f));
            asVarL.d.j(nldVar3, (-1.0f) * f);
            asVarL.d.j(nldVar4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                asVarL.b = (i2 * f) + ((-i) * f2);
            }
        }
        if (i3 != 8) {
            asVarL.a(this, i3);
        }
        c(asVarL);
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01a5 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(defpackage.as r17) {
        /*
            Method dump skipped, instructions count: 429
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.id7.c(as):void");
    }

    public final void d(nld nldVar, int i) {
        int i2 = nldVar.c;
        if (i2 == -1) {
            nldVar.d(this, i);
            for (int i3 = 0; i3 < this.b + 1; i3++) {
                nld nldVar2 = ((nld[]) this.l.o)[i3];
            }
            return;
        }
        if (i2 == -1) {
            as asVarL = l();
            asVarL.a = nldVar;
            float f = i;
            nldVar.X = f;
            asVarL.b = f;
            asVarL.e = true;
            c(asVarL);
            return;
        }
        as asVar = this.f[i2];
        if (asVar.e) {
            asVar.b = i;
            return;
        }
        if (asVar.d.f() == 0) {
            asVar.e = true;
            asVar.b = i;
            return;
        }
        as asVarL2 = l();
        if (i < 0) {
            asVarL2.b = i * (-1);
            asVarL2.d.j(nldVar, 1.0f);
        } else {
            asVarL2.b = i;
            asVarL2.d.j(nldVar, -1.0f);
        }
        c(asVarL2);
    }

    public final void e(nld nldVar, nld nldVar2, int i, int i2) {
        if (i2 == 8 && nldVar2.Y && nldVar.c == -1) {
            nldVar.d(this, nldVar2.X + i);
            return;
        }
        as asVarL = l();
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            asVarL.b = i;
        }
        if (z) {
            asVarL.d.j(nldVar, 1.0f);
            asVarL.d.j(nldVar2, -1.0f);
        } else {
            asVarL.d.j(nldVar, -1.0f);
            asVarL.d.j(nldVar2, 1.0f);
        }
        if (i2 != 8) {
            asVarL.a(this, i2);
        }
        c(asVarL);
    }

    public final void f(nld nldVar, nld nldVar2, int i, int i2) {
        as asVarL = l();
        nld nldVarM = m();
        nldVarM.o = 0;
        asVarL.b(nldVar, nldVar2, nldVarM, i);
        if (i2 != 8) {
            asVarL.d.j(j(i2), (int) (asVarL.d.e(nldVarM) * (-1.0f)));
        }
        c(asVarL);
    }

    public final void g(nld nldVar, nld nldVar2, int i, int i2) {
        as asVarL = l();
        nld nldVarM = m();
        nldVarM.o = 0;
        asVarL.c(nldVar, nldVar2, nldVarM, i);
        if (i2 != 8) {
            asVarL.d.j(j(i2), (int) (asVarL.d.e(nldVarM) * (-1.0f)));
        }
        c(asVarL);
    }

    public final void h(as asVar) {
        int i;
        if (asVar.e) {
            asVar.a.d(this, asVar.b);
        } else {
            as[] asVarArr = this.f;
            int i2 = this.j;
            asVarArr[i2] = asVar;
            nld nldVar = asVar.a;
            nldVar.c = i2;
            this.j = i2 + 1;
            nldVar.e(this, asVar);
        }
        if (this.a) {
            int i3 = 0;
            while (i3 < this.j) {
                if (this.f[i3] == null) {
                    System.out.println("WTF");
                }
                as asVar2 = this.f[i3];
                if (asVar2 != null && asVar2.e) {
                    asVar2.a.d(this, asVar2.b);
                    ((o0b) this.l.c).a(asVar2);
                    this.f[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.j;
                        if (i4 >= i) {
                            break;
                        }
                        as[] asVarArr2 = this.f;
                        int i6 = i4 - 1;
                        as asVar3 = asVarArr2[i4];
                        asVarArr2[i6] = asVar3;
                        nld nldVar2 = asVar3.a;
                        if (nldVar2.c == i4) {
                            nldVar2.c = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.f[i5] = null;
                    }
                    this.j = i - 1;
                    i3--;
                }
                i3++;
            }
            this.a = false;
        }
    }

    public final void i() {
        for (int i = 0; i < this.j; i++) {
            as asVar = this.f[i];
            asVar.a.X = asVar.b;
        }
    }

    public final nld j(int i) {
        if (this.i + 1 >= this.e) {
            o();
        }
        nld nldVarA = a(4);
        int i2 = this.b + 1;
        this.b = i2;
        this.i++;
        nldVarA.b = i2;
        nldVarA.o = i;
        ((nld[]) this.l.o)[i2] = nldVarA;
        v3b v3bVar = this.c;
        v3bVar.i.b = nldVarA;
        float[] fArr = nldVarA.w0;
        Arrays.fill(fArr, 0.0f);
        fArr[nldVarA.o] = 1.0f;
        v3bVar.j(nldVarA);
        return nldVarA;
    }

    public final nld k(Object obj) {
        nld nldVar = null;
        if (obj == null) {
            return null;
        }
        if (this.i + 1 >= this.e) {
            o();
        }
        if (obj instanceof me3) {
            me3 me3Var = (me3) obj;
            nldVar = me3Var.i;
            if (nldVar == null) {
                me3Var.k();
                nldVar = me3Var.i;
            }
            int i = nldVar.b;
            jg8 jg8Var = this.l;
            if (i == -1 || i > this.b || ((nld[]) jg8Var.o)[i] == null) {
                if (i != -1) {
                    nldVar.c();
                }
                int i2 = this.b + 1;
                this.b = i2;
                this.i++;
                nldVar.b = i2;
                nldVar.A0 = 1;
                ((nld[]) jg8Var.o)[i2] = nldVar;
            }
        }
        return nldVar;
    }

    public final as l() {
        Object obj;
        jg8 jg8Var = this.l;
        o0b o0bVar = (o0b) jg8Var.c;
        int i = o0bVar.b;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = o0bVar.a;
            obj = objArr[i2];
            objArr[i2] = null;
            o0bVar.b = i2;
        } else {
            obj = null;
        }
        as asVar = (as) obj;
        if (asVar == null) {
            return new as(jg8Var);
        }
        asVar.a = null;
        asVar.d.b();
        asVar.b = 0.0f;
        asVar.e = false;
        return asVar;
    }

    public final nld m() {
        if (this.i + 1 >= this.e) {
            o();
        }
        nld nldVarA = a(3);
        int i = this.b + 1;
        this.b = i;
        this.i++;
        nldVarA.b = i;
        ((nld[]) this.l.o)[i] = nldVarA;
        return nldVarA;
    }

    public final void o() {
        int i = this.d * 2;
        this.d = i;
        this.f = (as[]) Arrays.copyOf(this.f, i);
        jg8 jg8Var = this.l;
        jg8Var.o = (nld[]) Arrays.copyOf((nld[]) jg8Var.o, this.d);
        int i2 = this.d;
        this.h = new boolean[i2];
        this.e = i2;
        this.k = i2;
    }

    public final void p() {
        v3b v3bVar = this.c;
        if (v3bVar.e()) {
            i();
            return;
        }
        if (!this.g) {
            q(v3bVar);
            return;
        }
        for (int i = 0; i < this.j; i++) {
            if (!this.f[i].e) {
                q(v3bVar);
                return;
            }
        }
        i();
    }

    public final void q(as asVar) {
        int i = 0;
        while (true) {
            if (i >= this.j) {
                break;
            }
            as asVar2 = this.f[i];
            int i2 = 1;
            if (asVar2.a.A0 != 1) {
                float f = 0.0f;
                if (asVar2.b < 0.0f) {
                    boolean z = false;
                    int i3 = 0;
                    while (!z) {
                        i3 += i2;
                        float f2 = Float.MAX_VALUE;
                        int i4 = -1;
                        int i5 = -1;
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < this.j) {
                            as asVar3 = this.f[i6];
                            if (asVar3.a.A0 != i2 && !asVar3.e && asVar3.b < f) {
                                int iF = asVar3.d.f();
                                int i8 = 0;
                                while (i8 < iF) {
                                    nld nldVarG = asVar3.d.g(i8);
                                    float fE = asVar3.d.e(nldVarG);
                                    if (fE > f) {
                                        for (int i9 = 0; i9 < 9; i9++) {
                                            float f3 = nldVarG.Z[i9] / fE;
                                            if ((f3 < f2 && i9 == i7) || i9 > i7) {
                                                i7 = i9;
                                                i5 = nldVarG.b;
                                                i4 = i6;
                                                f2 = f3;
                                            }
                                        }
                                    }
                                    i8++;
                                    f = 0.0f;
                                }
                            }
                            i6++;
                            f = 0.0f;
                            i2 = 1;
                        }
                        if (i4 != -1) {
                            as asVar4 = this.f[i4];
                            asVar4.a.c = -1;
                            asVar4.g(((nld[]) this.l.o)[i5]);
                            nld nldVar = asVar4.a;
                            nldVar.c = i4;
                            nldVar.e(this, asVar4);
                        } else {
                            z = true;
                        }
                        if (i3 > this.i / 2) {
                            z = true;
                        }
                        f = 0.0f;
                        i2 = 1;
                    }
                }
            }
            i++;
        }
        r(asVar);
        i();
    }

    public final void r(as asVar) {
        for (int i = 0; i < this.i; i++) {
            this.h[i] = false;
        }
        boolean z = false;
        int i2 = 0;
        while (!z) {
            i2++;
            if (i2 >= this.i * 2) {
                return;
            }
            nld nldVar = asVar.a;
            if (nldVar != null) {
                this.h[nldVar.b] = true;
            }
            nld nldVarD = asVar.d(this.h);
            if (nldVarD != null) {
                boolean[] zArr = this.h;
                int i3 = nldVarD.b;
                if (zArr[i3]) {
                    return;
                } else {
                    zArr[i3] = true;
                }
            }
            if (nldVarD != null) {
                float f = Float.MAX_VALUE;
                int i4 = -1;
                for (int i5 = 0; i5 < this.j; i5++) {
                    as asVar2 = this.f[i5];
                    if (asVar2.a.A0 != 1 && !asVar2.e && asVar2.d.c(nldVarD)) {
                        float fE = asVar2.d.e(nldVarD);
                        if (fE < 0.0f) {
                            float f2 = (-asVar2.b) / fE;
                            if (f2 < f) {
                                i4 = i5;
                                f = f2;
                            }
                        }
                    }
                }
                if (i4 > -1) {
                    as asVar3 = this.f[i4];
                    asVar3.a.c = -1;
                    asVar3.g(nldVarD);
                    nld nldVar2 = asVar3.a;
                    nldVar2.c = i4;
                    nldVar2.e(this, asVar3);
                }
            } else {
                z = true;
            }
        }
    }

    public final void s() {
        for (int i = 0; i < this.j; i++) {
            as asVar = this.f[i];
            if (asVar != null) {
                ((o0b) this.l.c).a(asVar);
            }
            this.f[i] = null;
        }
    }

    public final void t() {
        jg8 jg8Var;
        int i = 0;
        while (true) {
            jg8Var = this.l;
            nld[] nldVarArr = (nld[]) jg8Var.o;
            if (i >= nldVarArr.length) {
                break;
            }
            nld nldVar = nldVarArr[i];
            if (nldVar != null) {
                nldVar.c();
            }
            i++;
        }
        o0b o0bVar = (o0b) jg8Var.b;
        nld[] nldVarArr2 = this.m;
        int length = this.n;
        o0bVar.getClass();
        if (length > nldVarArr2.length) {
            length = nldVarArr2.length;
        }
        for (int i2 = 0; i2 < length; i2++) {
            nld nldVar2 = nldVarArr2[i2];
            int i3 = o0bVar.b;
            Object[] objArr = o0bVar.a;
            if (i3 < objArr.length) {
                objArr[i3] = nldVar2;
                o0bVar.b = i3 + 1;
            }
        }
        this.n = 0;
        Arrays.fill((nld[]) jg8Var.o, (Object) null);
        this.b = 0;
        v3b v3bVar = this.c;
        v3bVar.h = 0;
        v3bVar.b = 0.0f;
        this.i = 1;
        for (int i4 = 0; i4 < this.j; i4++) {
            as asVar = this.f[i4];
        }
        s();
        this.j = 0;
        this.o = new as(jg8Var);
    }
}
