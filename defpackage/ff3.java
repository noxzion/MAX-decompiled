package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class ff3 {
    public int A;
    public float B;
    public final int[] C;
    public float D;
    public boolean E;
    public boolean F;
    public int G;
    public int H;
    public final me3 I;
    public final me3 J;
    public final me3 K;
    public final me3 L;
    public final me3 M;
    public final me3 N;
    public final me3 O;
    public final me3 P;
    public final me3[] Q;
    public final ArrayList R;
    public final boolean[] S;
    public ff3 T;
    public int U;
    public int V;
    public float W;
    public int X;
    public int Y;
    public int Z;
    public int a0;
    public ky1 b;
    public int b0;
    public ky1 c;
    public int c0;
    public float d0;
    public float e0;
    public Object f0;
    public int g0;
    public String h0;
    public int i0;
    public String j;
    public int j0;
    public boolean k;
    public final float[] k0;
    public boolean l;
    public final ff3[] l0;
    public boolean m;
    public final ff3[] m0;
    public boolean n;
    public int n0;
    public int o;
    public int o0;
    public int p;
    public final int[] p0;
    public int q;
    public int r;
    public int s;
    public final int[] t;
    public int u;
    public int v;
    public float w;
    public int x;
    public int y;
    public float z;
    public boolean a = false;
    public ak6 d = null;
    public l1f e = null;
    public final boolean[] f = {true, true};
    public boolean g = true;
    public int h = -1;
    public int i = -1;

    public ff3() {
        new HashMap();
        this.k = false;
        this.l = false;
        this.m = false;
        this.n = false;
        this.o = -1;
        this.p = -1;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.t = new int[2];
        this.u = 0;
        this.v = 0;
        this.w = 1.0f;
        this.x = 0;
        this.y = 0;
        this.z = 1.0f;
        this.A = -1;
        this.B = 1.0f;
        this.C = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.D = 0.0f;
        this.E = false;
        this.F = false;
        this.G = 0;
        this.H = 0;
        me3 me3Var = new me3(this, 2);
        this.I = me3Var;
        me3 me3Var2 = new me3(this, 3);
        this.J = me3Var2;
        me3 me3Var3 = new me3(this, 4);
        this.K = me3Var3;
        me3 me3Var4 = new me3(this, 5);
        this.L = me3Var4;
        me3 me3Var5 = new me3(this, 6);
        this.M = me3Var5;
        me3 me3Var6 = new me3(this, 8);
        this.N = me3Var6;
        me3 me3Var7 = new me3(this, 9);
        this.O = me3Var7;
        me3 me3Var8 = new me3(this, 7);
        this.P = me3Var8;
        this.Q = new me3[]{me3Var, me3Var3, me3Var2, me3Var4, me3Var5, me3Var8};
        ArrayList arrayList = new ArrayList();
        this.R = arrayList;
        this.S = new boolean[2];
        this.p0 = new int[]{1, 1};
        this.T = null;
        this.U = 0;
        this.V = 0;
        this.W = 0.0f;
        this.X = -1;
        this.Y = 0;
        this.Z = 0;
        this.a0 = 0;
        this.d0 = 0.5f;
        this.e0 = 0.5f;
        this.g0 = 0;
        this.h0 = null;
        this.i0 = 0;
        this.j0 = 0;
        this.k0 = new float[]{-1.0f, -1.0f};
        this.l0 = new ff3[]{null, null};
        this.m0 = new ff3[]{null, null};
        this.n0 = -1;
        this.o0 = -1;
        arrayList.add(me3Var);
        arrayList.add(me3Var2);
        arrayList.add(me3Var3);
        arrayList.add(me3Var4);
        arrayList.add(me3Var6);
        arrayList.add(me3Var7);
        arrayList.add(me3Var8);
        arrayList.add(me3Var5);
    }

    public static void G(int i, int i2, String str, StringBuilder sb) {
        if (i == i2) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(i);
        sb.append(",\n");
    }

    public static void H(StringBuilder sb, String str, float f, float f2) {
        if (f == f2) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(f);
        sb.append(",\n");
    }

    public static void o(StringBuilder sb, String str, int i, int i2, int i3, int i4, int i5, float f) {
        sb.append(str);
        sb.append(" :  {\n");
        G(i, 0, "      size", sb);
        G(i2, 0, "      min", sb);
        G(i3, Integer.MAX_VALUE, "      max", sb);
        G(i4, 0, "      matchMin", sb);
        G(i5, 0, "      matchDef", sb);
        H(sb, "      matchPercent", f, 1.0f);
        sb.append("    },\n");
    }

    public static void p(StringBuilder sb, String str, me3 me3Var) {
        if (me3Var.f == null) {
            return;
        }
        sb.append("    ");
        sb.append(str);
        sb.append(" : [ '");
        sb.append(me3Var.f);
        sb.append("'");
        if (me3Var.h != Integer.MIN_VALUE || me3Var.g != 0) {
            sb.append(",");
            sb.append(me3Var.g);
            if (me3Var.h != Integer.MIN_VALUE) {
                sb.append(",");
                sb.append(me3Var.h);
                sb.append(",");
            }
        }
        sb.append(" ] ,\n");
    }

    public boolean A() {
        return this.k || (this.I.c && this.K.c);
    }

    public boolean B() {
        return this.l || (this.J.c && this.L.c);
    }

    public void C() {
        this.I.j();
        this.J.j();
        this.K.j();
        this.L.j();
        this.M.j();
        this.N.j();
        this.O.j();
        this.P.j();
        this.T = null;
        this.D = 0.0f;
        this.U = 0;
        this.V = 0;
        this.W = 0.0f;
        this.X = -1;
        this.Y = 0;
        this.Z = 0;
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.d0 = 0.5f;
        this.e0 = 0.5f;
        int[] iArr = this.p0;
        iArr[0] = 1;
        iArr[1] = 1;
        this.f0 = null;
        this.g0 = 0;
        this.i0 = 0;
        this.j0 = 0;
        float[] fArr = this.k0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.o = -1;
        this.p = -1;
        int[] iArr2 = this.C;
        iArr2[0] = Integer.MAX_VALUE;
        iArr2[1] = Integer.MAX_VALUE;
        this.r = 0;
        this.s = 0;
        this.w = 1.0f;
        this.z = 1.0f;
        this.v = Integer.MAX_VALUE;
        this.y = Integer.MAX_VALUE;
        this.u = 0;
        this.x = 0;
        this.A = -1;
        this.B = 1.0f;
        boolean[] zArr = this.f;
        zArr[0] = true;
        zArr[1] = true;
        this.F = false;
        boolean[] zArr2 = this.S;
        zArr2[0] = false;
        zArr2[1] = false;
        this.g = true;
        int[] iArr3 = this.t;
        iArr3[0] = 0;
        iArr3[1] = 0;
        this.h = -1;
        this.i = -1;
    }

    public final void D() {
        ff3 ff3Var = this.T;
        if (ff3Var != null && (ff3Var instanceof gf3)) {
            ((gf3) ff3Var).getClass();
        }
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((me3) arrayList.get(i)).j();
        }
    }

    public final void E() {
        this.k = false;
        this.l = false;
        this.m = false;
        this.n = false;
        ArrayList arrayList = this.R;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            me3 me3Var = (me3) arrayList.get(i);
            me3Var.c = false;
            me3Var.b = 0;
        }
    }

    public void F(jg8 jg8Var) {
        this.I.k();
        this.J.k();
        this.K.k();
        this.L.k();
        this.M.k();
        this.P.k();
        this.N.k();
        this.O.k();
    }

    public final void I(int i) {
        this.a0 = i;
        this.E = i > 0;
    }

    public final void J(int i, int i2) {
        if (this.k) {
            return;
        }
        this.I.l(i);
        this.K.l(i2);
        this.Y = i;
        this.U = i2 - i;
        this.k = true;
    }

    public final void K(int i, int i2) {
        if (this.l) {
            return;
        }
        this.J.l(i);
        this.L.l(i2);
        this.Z = i;
        this.V = i2 - i;
        if (this.E) {
            this.M.l(i + this.a0);
        }
        this.l = true;
    }

    public final void L(int i) {
        this.V = i;
        int i2 = this.c0;
        if (i < i2) {
            this.V = i2;
        }
    }

    public final void M(int i) {
        this.p0[0] = i;
    }

    public final void N(int i) {
        this.p0[1] = i;
    }

    public final void O(int i) {
        this.U = i;
        int i2 = this.b0;
        if (i < i2) {
            this.U = i2;
        }
    }

    public void P(boolean z, boolean z2) {
        int i;
        int i2;
        ak6 ak6Var = this.d;
        boolean z3 = z & ak6Var.g;
        l1f l1fVar = this.e;
        boolean z4 = z2 & l1fVar.g;
        int i3 = ak6Var.h.g;
        int i4 = l1fVar.h.g;
        int i5 = ak6Var.i.g;
        int i6 = l1fVar.i.g;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i5 = 0;
            i6 = 0;
            i3 = 0;
            i4 = 0;
        }
        int i8 = i5 - i3;
        int i9 = i6 - i4;
        if (z3) {
            this.Y = i3;
        }
        if (z4) {
            this.Z = i4;
        }
        if (this.g0 == 8) {
            this.U = 0;
            this.V = 0;
            return;
        }
        int[] iArr = this.p0;
        if (z3) {
            if (iArr[0] == 1 && i8 < (i2 = this.U)) {
                i8 = i2;
            }
            this.U = i8;
            int i10 = this.b0;
            if (i8 < i10) {
                this.U = i10;
            }
        }
        if (z4) {
            if (iArr[1] == 1 && i9 < (i = this.V)) {
                i9 = i;
            }
            this.V = i9;
            int i11 = this.c0;
            if (i9 < i11) {
                this.V = i11;
            }
        }
    }

    public void Q(id7 id7Var, boolean z) {
        int i;
        int i2;
        l1f l1fVar;
        ak6 ak6Var;
        me3 me3Var = this.I;
        id7Var.getClass();
        int iN = id7.n(me3Var);
        int iN2 = id7.n(this.J);
        int iN3 = id7.n(this.K);
        int iN4 = id7.n(this.L);
        if (z && (ak6Var = this.d) != null) {
            se4 se4Var = ak6Var.h;
            if (se4Var.j) {
                se4 se4Var2 = ak6Var.i;
                if (se4Var2.j) {
                    iN = se4Var.g;
                    iN3 = se4Var2.g;
                }
            }
        }
        if (z && (l1fVar = this.e) != null) {
            se4 se4Var3 = l1fVar.h;
            if (se4Var3.j) {
                se4 se4Var4 = l1fVar.i;
                if (se4Var4.j) {
                    iN2 = se4Var3.g;
                    iN4 = se4Var4.g;
                }
            }
        }
        int i3 = iN4 - iN2;
        if (iN3 - iN < 0 || i3 < 0 || iN == Integer.MIN_VALUE || iN == Integer.MAX_VALUE || iN2 == Integer.MIN_VALUE || iN2 == Integer.MAX_VALUE || iN3 == Integer.MIN_VALUE || iN3 == Integer.MAX_VALUE || iN4 == Integer.MIN_VALUE || iN4 == Integer.MAX_VALUE) {
            iN = 0;
            iN2 = 0;
            iN3 = 0;
            iN4 = 0;
        }
        int i4 = iN3 - iN;
        int i5 = iN4 - iN2;
        this.Y = iN;
        this.Z = iN2;
        if (this.g0 == 8) {
            this.U = 0;
            this.V = 0;
            return;
        }
        int[] iArr = this.p0;
        int i6 = iArr[0];
        if (i6 == 1 && i4 < (i2 = this.U)) {
            i4 = i2;
        }
        if (iArr[1] == 1 && i5 < (i = this.V)) {
            i5 = i;
        }
        this.U = i4;
        this.V = i5;
        int i7 = this.c0;
        if (i5 < i7) {
            this.V = i7;
        }
        int i8 = this.b0;
        if (i4 < i8) {
            this.U = i8;
        }
        int i9 = this.v;
        if (i9 > 0 && i6 == 3) {
            this.U = Math.min(this.U, i9);
        }
        int i10 = this.y;
        if (i10 > 0 && iArr[1] == 3) {
            this.V = Math.min(this.V, i10);
        }
        int i11 = this.U;
        if (i4 != i11) {
            this.h = i11;
        }
        int i12 = this.V;
        if (i5 != i12) {
            this.i = i12;
        }
    }

    public final void a(gf3 gf3Var, id7 id7Var, HashSet hashSet, int i, boolean z) {
        if (z) {
            if (!hashSet.contains(this)) {
                return;
            }
            udd.k(gf3Var, id7Var, this);
            hashSet.remove(this);
            b(id7Var, gf3Var.W(64));
        }
        if (i == 0) {
            HashSet hashSet2 = this.I.a;
            if (hashSet2 != null) {
                Iterator it = hashSet2.iterator();
                while (it.hasNext()) {
                    ((me3) it.next()).d.a(gf3Var, id7Var, hashSet, i, true);
                }
            }
            HashSet hashSet3 = this.K.a;
            if (hashSet3 != null) {
                Iterator it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    ((me3) it2.next()).d.a(gf3Var, id7Var, hashSet, i, true);
                }
                return;
            }
            return;
        }
        HashSet hashSet4 = this.J.a;
        if (hashSet4 != null) {
            Iterator it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                ((me3) it3.next()).d.a(gf3Var, id7Var, hashSet, i, true);
            }
        }
        HashSet hashSet5 = this.L.a;
        if (hashSet5 != null) {
            Iterator it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                ((me3) it4.next()).d.a(gf3Var, id7Var, hashSet, i, true);
            }
        }
        HashSet hashSet6 = this.M.a;
        if (hashSet6 != null) {
            Iterator it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                ((me3) it5.next()).d.a(gf3Var, id7Var, hashSet, i, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0654  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0657  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x06a5  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x06ad  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0712  */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(defpackage.id7 r59, boolean r60) {
        /*
            Method dump skipped, instructions count: 1994
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff3.b(id7, boolean):void");
    }

    public boolean c() {
        return this.g0 != 8;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03ac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x04cf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x04f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:353:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(defpackage.id7 r31, boolean r32, boolean r33, boolean r34, boolean r35, defpackage.nld r36, defpackage.nld r37, int r38, boolean r39, defpackage.me3 r40, defpackage.me3 r41, int r42, int r43, int r44, int r45, float r46, boolean r47, boolean r48, boolean r49, boolean r50, boolean r51, int r52, int r53, int r54, int r55, float r56, boolean r57) {
        /*
            Method dump skipped, instructions count: 1364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff3.d(id7, boolean, boolean, boolean, boolean, nld, nld, int, boolean, me3, me3, int, int, int, int, float, boolean, boolean, boolean, boolean, boolean, int, int, int, int, float, boolean):void");
    }

    public final void e(int i, ff3 ff3Var, int i2, int i3) {
        boolean z;
        if (i == 7) {
            if (i2 != 7) {
                if (i2 == 2 || i2 == 4) {
                    e(2, ff3Var, i2, 0);
                    e(4, ff3Var, i2, 0);
                    i(7).a(ff3Var.i(i2), 0);
                    return;
                } else {
                    if (i2 == 3 || i2 == 5) {
                        e(3, ff3Var, i2, 0);
                        e(5, ff3Var, i2, 0);
                        i(7).a(ff3Var.i(i2), 0);
                        return;
                    }
                    return;
                }
            }
            me3 me3VarI = i(2);
            me3 me3VarI2 = i(4);
            me3 me3VarI3 = i(3);
            me3 me3VarI4 = i(5);
            boolean z2 = true;
            if ((me3VarI == null || !me3VarI.h()) && (me3VarI2 == null || !me3VarI2.h())) {
                e(2, ff3Var, 2, 0);
                e(4, ff3Var, 4, 0);
                z = true;
            } else {
                z = false;
            }
            if ((me3VarI3 == null || !me3VarI3.h()) && (me3VarI4 == null || !me3VarI4.h())) {
                e(3, ff3Var, 3, 0);
                e(5, ff3Var, 5, 0);
            } else {
                z2 = false;
            }
            if (z && z2) {
                i(7).a(ff3Var.i(7), 0);
                return;
            } else if (z) {
                i(8).a(ff3Var.i(8), 0);
                return;
            } else {
                if (z2) {
                    i(9).a(ff3Var.i(9), 0);
                    return;
                }
                return;
            }
        }
        if (i == 8 && (i2 == 2 || i2 == 4)) {
            me3 me3VarI5 = i(2);
            me3 me3VarI6 = ff3Var.i(i2);
            me3 me3VarI7 = i(4);
            me3VarI5.a(me3VarI6, 0);
            me3VarI7.a(me3VarI6, 0);
            i(8).a(me3VarI6, 0);
            return;
        }
        if (i == 9 && (i2 == 3 || i2 == 5)) {
            me3 me3VarI8 = ff3Var.i(i2);
            i(3).a(me3VarI8, 0);
            i(5).a(me3VarI8, 0);
            i(9).a(me3VarI8, 0);
            return;
        }
        if (i == 8 && i2 == 8) {
            i(2).a(ff3Var.i(2), 0);
            i(4).a(ff3Var.i(4), 0);
            i(8).a(ff3Var.i(i2), 0);
            return;
        }
        if (i == 9 && i2 == 9) {
            i(3).a(ff3Var.i(3), 0);
            i(5).a(ff3Var.i(5), 0);
            i(9).a(ff3Var.i(i2), 0);
            return;
        }
        me3 me3VarI9 = i(i);
        me3 me3VarI10 = ff3Var.i(i2);
        if (me3VarI9.i(me3VarI10)) {
            if (i == 6) {
                me3 me3VarI11 = i(3);
                me3 me3VarI12 = i(5);
                if (me3VarI11 != null) {
                    me3VarI11.j();
                }
                if (me3VarI12 != null) {
                    me3VarI12.j();
                }
            } else if (i == 3 || i == 5) {
                me3 me3VarI13 = i(6);
                if (me3VarI13 != null) {
                    me3VarI13.j();
                }
                me3 me3VarI14 = i(7);
                if (me3VarI14.f != me3VarI10) {
                    me3VarI14.j();
                }
                me3 me3VarF = i(i).f();
                me3 me3VarI15 = i(9);
                if (me3VarI15.h()) {
                    me3VarF.j();
                    me3VarI15.j();
                }
            } else if (i == 2 || i == 4) {
                me3 me3VarI16 = i(7);
                if (me3VarI16.f != me3VarI10) {
                    me3VarI16.j();
                }
                me3 me3VarF2 = i(i).f();
                me3 me3VarI17 = i(8);
                if (me3VarI17.h()) {
                    me3VarF2.j();
                    me3VarI17.j();
                }
            }
            me3VarI9.a(me3VarI10, i3);
        }
    }

    public final void f(me3 me3Var, me3 me3Var2, int i) {
        if (me3Var.d == this) {
            e(me3Var.e, me3Var2.d, me3Var2.e, i);
        }
    }

    public final void g(id7 id7Var) {
        id7Var.k(this.I);
        id7Var.k(this.J);
        id7Var.k(this.K);
        id7Var.k(this.L);
        if (this.a0 > 0) {
            id7Var.k(this.M);
        }
    }

    public final void h() {
        if (this.d == null) {
            ak6 ak6Var = new ak6(this);
            ak6Var.h.e = 4;
            ak6Var.i.e = 5;
            ak6Var.f = 0;
            this.d = ak6Var;
        }
        if (this.e == null) {
            l1f l1fVar = new l1f(this);
            se4 se4Var = new se4(l1fVar);
            l1fVar.k = se4Var;
            l1fVar.l = null;
            l1fVar.h.e = 6;
            l1fVar.i.e = 7;
            se4Var.e = 8;
            l1fVar.f = 1;
            this.e = l1fVar;
        }
    }

    public me3 i(int i) {
        switch (hr1.t(i)) {
            case 0:
                return null;
            case 1:
                return this.I;
            case 2:
                return this.J;
            case 3:
                return this.K;
            case 4:
                return this.L;
            case 5:
                return this.M;
            case 6:
                return this.P;
            case 7:
                return this.N;
            case 8:
                return this.O;
            default:
                throw new AssertionError(th2.o(i));
        }
    }

    public final int j(int i) {
        int[] iArr = this.p0;
        if (i == 0) {
            return iArr[0];
        }
        if (i == 1) {
            return iArr[1];
        }
        return 0;
    }

    public final int k() {
        if (this.g0 == 8) {
            return 0;
        }
        return this.V;
    }

    public final ff3 l(int i) {
        me3 me3Var;
        me3 me3Var2;
        if (i != 0) {
            if (i == 1 && (me3Var2 = (me3Var = this.L).f) != null && me3Var2.f == me3Var) {
                return me3Var2.d;
            }
            return null;
        }
        me3 me3Var3 = this.K;
        me3 me3Var4 = me3Var3.f;
        if (me3Var4 == null || me3Var4.f != me3Var3) {
            return null;
        }
        return me3Var4.d;
    }

    public final ff3 m(int i) {
        me3 me3Var;
        me3 me3Var2;
        if (i != 0) {
            if (i == 1 && (me3Var2 = (me3Var = this.J).f) != null && me3Var2.f == me3Var) {
                return me3Var2.d;
            }
            return null;
        }
        me3 me3Var3 = this.I;
        me3 me3Var4 = me3Var3.f;
        if (me3Var4 == null || me3Var4.f != me3Var3) {
            return null;
        }
        return me3Var4.d;
    }

    public void n(StringBuilder sb) {
        sb.append("  " + this.j + ":{\n");
        StringBuilder sb2 = new StringBuilder("    actualWidth:");
        sb2.append(this.U);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("    actualHeight:" + this.V);
        sb.append("\n");
        sb.append("    actualLeft:" + this.Y);
        sb.append("\n");
        sb.append("    actualTop:" + this.Z);
        sb.append("\n");
        p(sb, "left", this.I);
        p(sb, "top", this.J);
        p(sb, "right", this.K);
        p(sb, "bottom", this.L);
        p(sb, "baseline", this.M);
        p(sb, "centerX", this.N);
        p(sb, "centerY", this.O);
        int i = this.U;
        int i2 = this.b0;
        int[] iArr = this.C;
        int i3 = iArr[0];
        int i4 = this.u;
        int i5 = this.r;
        float f = this.w;
        float[] fArr = this.k0;
        float f2 = fArr[0];
        o(sb, "    width", i, i2, i3, i4, i5, f);
        int i6 = this.V;
        int i7 = this.c0;
        int i8 = iArr[1];
        int i9 = this.x;
        int i10 = this.s;
        float f3 = this.z;
        float f4 = fArr[1];
        o(sb, "    height", i6, i7, i8, i9, i10, f3);
        float f5 = this.W;
        int i11 = this.X;
        if (f5 != 0.0f) {
            sb.append("    dimensionRatio");
            sb.append(" :  [");
            sb.append(f5);
            sb.append(",");
            sb.append(i11);
            sb.append("");
            sb.append("],\n");
        }
        H(sb, "    horizontalBias", this.d0, 0.5f);
        H(sb, "    verticalBias", this.e0, 0.5f);
        G(this.i0, 0, "    horizontalChainStyle", sb);
        G(this.j0, 0, "    verticalChainStyle", sb);
        sb.append("  }");
    }

    public final int q() {
        if (this.g0 == 8) {
            return 0;
        }
        return this.U;
    }

    public final int r() {
        ff3 ff3Var = this.T;
        return (ff3Var == null || !(ff3Var instanceof gf3)) ? this.Y : ((gf3) ff3Var).x0 + this.Y;
    }

    public final int s() {
        ff3 ff3Var = this.T;
        return (ff3Var == null || !(ff3Var instanceof gf3)) ? this.Z : ((gf3) ff3Var).y0 + this.Z;
    }

    public final boolean t(int i) {
        if (i == 0) {
            return (this.I.f != null ? 1 : 0) + (this.K.f != null ? 1 : 0) < 2;
        }
        return ((this.J.f != null ? 1 : 0) + (this.L.f != null ? 1 : 0)) + (this.M.f != null ? 1 : 0) < 2;
    }

    public String toString() {
        StringBuilder sbL = hr1.l("");
        sbL.append(this.h0 != null ? wn6.l(new StringBuilder("id: "), this.h0, " ") : "");
        sbL.append("(");
        sbL.append(this.Y);
        sbL.append(", ");
        sbL.append(this.Z);
        sbL.append(") - (");
        sbL.append(this.U);
        sbL.append(" x ");
        return wn6.j(sbL, this.V, ")");
    }

    public final boolean u(int i, int i2) {
        me3 me3Var;
        me3 me3Var2;
        me3 me3Var3;
        me3 me3Var4;
        if (i == 0) {
            me3 me3Var5 = this.I;
            me3 me3Var6 = me3Var5.f;
            if (me3Var6 != null && me3Var6.c && (me3Var4 = (me3Var3 = this.K).f) != null && me3Var4.c) {
                return (me3Var4.d() - me3Var3.e()) - (me3Var5.e() + me3Var5.f.d()) >= i2;
            }
        } else {
            me3 me3Var7 = this.J;
            me3 me3Var8 = me3Var7.f;
            if (me3Var8 != null && me3Var8.c && (me3Var2 = (me3Var = this.L).f) != null && me3Var2.c) {
                return (me3Var2.d() - me3Var.e()) - (me3Var7.e() + me3Var7.f.d()) >= i2;
            }
        }
        return false;
    }

    public final void v(int i, int i2, int i3, int i4, ff3 ff3Var) {
        i(i).b(ff3Var.i(i2), i3, i4, true);
    }

    public final boolean w(int i) {
        me3 me3Var;
        me3 me3Var2;
        int i2 = i * 2;
        me3[] me3VarArr = this.Q;
        me3 me3Var3 = me3VarArr[i2];
        me3 me3Var4 = me3Var3.f;
        return (me3Var4 == null || me3Var4.f == me3Var3 || (me3Var2 = (me3Var = me3VarArr[i2 + 1]).f) == null || me3Var2.f != me3Var) ? false : true;
    }

    public final boolean x() {
        me3 me3Var = this.I;
        me3 me3Var2 = me3Var.f;
        if (me3Var2 != null && me3Var2.f == me3Var) {
            return true;
        }
        me3 me3Var3 = this.K;
        me3 me3Var4 = me3Var3.f;
        return me3Var4 != null && me3Var4.f == me3Var3;
    }

    public final boolean y() {
        me3 me3Var = this.J;
        me3 me3Var2 = me3Var.f;
        if (me3Var2 != null && me3Var2.f == me3Var) {
            return true;
        }
        me3 me3Var3 = this.L;
        me3 me3Var4 = me3Var3.f;
        return me3Var4 != null && me3Var4.f == me3Var3;
    }

    public final boolean z() {
        return this.g && this.g0 != 8;
    }
}
