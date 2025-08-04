package defpackage;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class gf3 extends ff3 {
    public int A0;
    public jy1[] B0;
    public jy1[] C0;
    public int D0;
    public boolean E0;
    public boolean F0;
    public WeakReference G0;
    public WeakReference H0;
    public WeakReference I0;
    public WeakReference J0;
    public final HashSet K0;
    public final sj0 L0;
    public ArrayList q0 = new ArrayList();
    public final w4g r0 = new w4g(this);
    public final re4 s0;
    public int t0;
    public ghb u0;
    public boolean v0;
    public final id7 w0;
    public int x0;
    public int y0;
    public int z0;

    public gf3() {
        re4 re4Var = new re4();
        re4Var.a = true;
        re4Var.b = true;
        re4Var.e = new ArrayList();
        new ArrayList();
        re4Var.g = null;
        re4Var.h = new sj0(0);
        re4Var.f = new ArrayList();
        re4Var.c = this;
        re4Var.d = this;
        this.s0 = re4Var;
        this.u0 = null;
        this.v0 = false;
        this.w0 = new id7();
        this.z0 = 0;
        this.A0 = 0;
        this.B0 = new jy1[4];
        this.C0 = new jy1[4];
        this.D0 = 257;
        this.E0 = false;
        this.F0 = false;
        this.G0 = null;
        this.H0 = null;
        this.I0 = null;
        this.J0 = null;
        this.K0 = new HashSet();
        this.L0 = new sj0(0);
    }

    public static void V(ff3 ff3Var, ghb ghbVar, sj0 sj0Var) {
        int i;
        int i2;
        if (ghbVar == null) {
            return;
        }
        if (ff3Var.g0 == 8 || (ff3Var instanceof bd6) || (ff3Var instanceof jg0)) {
            sj0Var.g = 0;
            sj0Var.h = 0;
            return;
        }
        int[] iArr = ff3Var.p0;
        sj0Var.b = iArr[0];
        sj0Var.d = iArr[1];
        sj0Var.e = ff3Var.q();
        sj0Var.f = ff3Var.k();
        sj0Var.k = false;
        sj0Var.j = 0;
        boolean z = sj0Var.b == 3;
        boolean z2 = sj0Var.d == 3;
        boolean z3 = z && ff3Var.W > 0.0f;
        boolean z4 = z2 && ff3Var.W > 0.0f;
        if (z && ff3Var.t(0) && ff3Var.r == 0 && !z3) {
            sj0Var.b = 2;
            if (z2 && ff3Var.s == 0) {
                sj0Var.b = 1;
            }
            z = false;
        }
        if (z2 && ff3Var.t(1) && ff3Var.s == 0 && !z4) {
            sj0Var.d = 2;
            if (z && ff3Var.r == 0) {
                sj0Var.d = 1;
            }
            z2 = false;
        }
        if (ff3Var.A()) {
            sj0Var.b = 1;
            z = false;
        }
        if (ff3Var.B()) {
            sj0Var.d = 1;
            z2 = false;
        }
        int[] iArr2 = ff3Var.t;
        if (z3) {
            if (iArr2[0] == 4) {
                sj0Var.b = 1;
            } else if (!z2) {
                if (sj0Var.d == 1) {
                    i2 = sj0Var.f;
                } else {
                    sj0Var.b = 2;
                    ghbVar.c(ff3Var, sj0Var);
                    i2 = sj0Var.h;
                }
                sj0Var.b = 1;
                sj0Var.e = (int) (ff3Var.W * i2);
            }
        }
        if (z4) {
            if (iArr2[1] == 4) {
                sj0Var.d = 1;
            } else if (!z) {
                if (sj0Var.b == 1) {
                    i = sj0Var.e;
                } else {
                    sj0Var.d = 2;
                    ghbVar.c(ff3Var, sj0Var);
                    i = sj0Var.g;
                }
                sj0Var.d = 1;
                if (ff3Var.X == -1) {
                    sj0Var.f = (int) (i / ff3Var.W);
                } else {
                    sj0Var.f = (int) (ff3Var.W * i);
                }
            }
        }
        ghbVar.c(ff3Var, sj0Var);
        ff3Var.O(sj0Var.g);
        ff3Var.L(sj0Var.h);
        ff3Var.E = sj0Var.c;
        ff3Var.I(sj0Var.i);
        sj0Var.j = 0;
    }

    @Override // defpackage.ff3
    public final void C() {
        this.w0.t();
        this.x0 = 0;
        this.y0 = 0;
        X();
    }

    @Override // defpackage.ff3
    public final void F(jg8 jg8Var) {
        super.F(jg8Var);
        int size = this.q0.size();
        for (int i = 0; i < size; i++) {
            ((ff3) this.q0.get(i)).F(jg8Var);
        }
    }

    @Override // defpackage.ff3
    public final void P(boolean z, boolean z2) {
        super.P(z, z2);
        int size = this.q0.size();
        for (int i = 0; i < size; i++) {
            ((ff3) this.q0.get(i)).P(z, z2);
        }
    }

    public final void R(ff3 ff3Var, int i) {
        if (i == 0) {
            int i2 = this.z0 + 1;
            jy1[] jy1VarArr = this.C0;
            if (i2 >= jy1VarArr.length) {
                this.C0 = (jy1[]) Arrays.copyOf(jy1VarArr, jy1VarArr.length * 2);
            }
            jy1[] jy1VarArr2 = this.C0;
            int i3 = this.z0;
            jy1VarArr2[i3] = new jy1(ff3Var, 0, this.v0);
            this.z0 = i3 + 1;
            return;
        }
        if (i == 1) {
            int i4 = this.A0 + 1;
            jy1[] jy1VarArr3 = this.B0;
            if (i4 >= jy1VarArr3.length) {
                this.B0 = (jy1[]) Arrays.copyOf(jy1VarArr3, jy1VarArr3.length * 2);
            }
            jy1[] jy1VarArr4 = this.B0;
            int i5 = this.A0;
            jy1VarArr4[i5] = new jy1(ff3Var, 1, this.v0);
            this.A0 = i5 + 1;
        }
    }

    public final void S(id7 id7Var) {
        boolean zW = W(64);
        b(id7Var, zW);
        int size = this.q0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            ff3 ff3Var = (ff3) this.q0.get(i);
            boolean[] zArr = ff3Var.S;
            zArr[0] = false;
            zArr[1] = false;
            if (ff3Var instanceof jg0) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                ff3 ff3Var2 = (ff3) this.q0.get(i2);
                if (ff3Var2 instanceof jg0) {
                    jg0 jg0Var = (jg0) ff3Var2;
                    for (int i3 = 0; i3 < jg0Var.r0; i3++) {
                        ff3 ff3Var3 = jg0Var.q0[i3];
                        if (jg0Var.t0 || ff3Var3.c()) {
                            int i4 = jg0Var.s0;
                            if (i4 == 0 || i4 == 1) {
                                ff3Var3.S[0] = true;
                            } else if (i4 == 2 || i4 == 3) {
                                ff3Var3.S[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.K0;
        hashSet.clear();
        for (int i5 = 0; i5 < size; i5++) {
            ff3 ff3Var4 = (ff3) this.q0.get(i5);
            ff3Var4.getClass();
            boolean z2 = ff3Var4 instanceof qj5;
            if (z2 || (ff3Var4 instanceof bd6)) {
                if (z2) {
                    hashSet.add(ff3Var4);
                } else {
                    ff3Var4.b(id7Var, zW);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                qj5 qj5Var = (qj5) ((ff3) it.next());
                for (int i6 = 0; i6 < qj5Var.r0; i6++) {
                    if (hashSet.contains(qj5Var.q0[i6])) {
                        qj5Var.b(id7Var, zW);
                        hashSet.remove(qj5Var);
                        break;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((ff3) it2.next()).b(id7Var, zW);
                }
                hashSet.clear();
            }
        }
        if (id7.p) {
            HashSet hashSet2 = new HashSet();
            for (int i7 = 0; i7 < size; i7++) {
                ff3 ff3Var5 = (ff3) this.q0.get(i7);
                ff3Var5.getClass();
                if (!(ff3Var5 instanceof qj5) && !(ff3Var5 instanceof bd6)) {
                    hashSet2.add(ff3Var5);
                }
            }
            a(this, id7Var, hashSet2, this.p0[0] == 2 ? 0 : 1, false);
            Iterator it3 = hashSet2.iterator();
            while (it3.hasNext()) {
                ff3 ff3Var6 = (ff3) it3.next();
                udd.k(this, id7Var, ff3Var6);
                ff3Var6.b(id7Var, zW);
            }
        } else {
            for (int i8 = 0; i8 < size; i8++) {
                ff3 ff3Var7 = (ff3) this.q0.get(i8);
                if (ff3Var7 instanceof gf3) {
                    int[] iArr = ff3Var7.p0;
                    int i9 = iArr[0];
                    int i10 = iArr[1];
                    if (i9 == 2) {
                        ff3Var7.M(1);
                    }
                    if (i10 == 2) {
                        ff3Var7.N(1);
                    }
                    ff3Var7.b(id7Var, zW);
                    if (i9 == 2) {
                        ff3Var7.M(i9);
                    }
                    if (i10 == 2) {
                        ff3Var7.N(i10);
                    }
                } else {
                    udd.k(this, id7Var, ff3Var7);
                    if (!(ff3Var7 instanceof qj5) && !(ff3Var7 instanceof bd6)) {
                        ff3Var7.b(id7Var, zW);
                    }
                }
            }
        }
        if (this.z0 > 0) {
            xy6.b(this, id7Var, null, 0);
        }
        if (this.A0 > 0) {
            xy6.b(this, id7Var, null, 1);
        }
    }

    public final boolean T(int i, boolean z) {
        boolean z2;
        re4 re4Var = this.s0;
        gf3 gf3Var = (gf3) re4Var.c;
        boolean z3 = false;
        int iJ = gf3Var.j(0);
        int iJ2 = gf3Var.j(1);
        int iR = gf3Var.r();
        int iS = gf3Var.s();
        ArrayList arrayList = (ArrayList) re4Var.e;
        if (z && (iJ == 2 || iJ2 == 2)) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                lrf lrfVar = (lrf) it.next();
                if (lrfVar.f == i && !lrfVar.k()) {
                    z = false;
                    break;
                }
            }
            if (i == 0) {
                if (z && iJ == 2) {
                    gf3Var.M(1);
                    gf3Var.O(re4Var.d(gf3Var, 0));
                    gf3Var.d.e.d(gf3Var.q());
                }
            } else if (z && iJ2 == 2) {
                gf3Var.N(1);
                gf3Var.L(re4Var.d(gf3Var, 1));
                gf3Var.e.e.d(gf3Var.k());
            }
        }
        int[] iArr = gf3Var.p0;
        if (i == 0) {
            int i2 = iArr[0];
            if (i2 == 1 || i2 == 4) {
                int iQ = gf3Var.q() + iR;
                gf3Var.d.i.d(iQ);
                gf3Var.d.e.d(iQ - iR);
                z2 = true;
            }
            z2 = false;
        } else {
            int i3 = iArr[1];
            if (i3 == 1 || i3 == 4) {
                int iK = gf3Var.k() + iS;
                gf3Var.e.i.d(iK);
                gf3Var.e.e.d(iK - iS);
                z2 = true;
            }
            z2 = false;
        }
        re4Var.g();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            lrf lrfVar2 = (lrf) it2.next();
            if (lrfVar2.f == i && (lrfVar2.b != gf3Var || lrfVar2.g)) {
                lrfVar2.e();
            }
        }
        Iterator it3 = arrayList.iterator();
        while (true) {
            if (!it3.hasNext()) {
                z3 = true;
                break;
            }
            lrf lrfVar3 = (lrf) it3.next();
            if (lrfVar3.f == i && (z2 || lrfVar3.b != gf3Var)) {
                if (!lrfVar3.h.j || !lrfVar3.i.j || (!(lrfVar3 instanceof ky1) && !lrfVar3.e.j)) {
                    break;
                }
            }
        }
        gf3Var.M(iJ);
        gf3Var.N(iJ2);
        return z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:349:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0607  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x066b  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0676 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:396:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0684  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x068b  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0714  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x07c1  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x07fe  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x0819 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0825 A[LOOP:14: B:499:0x0823->B:500:0x0825, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:512:0x088b  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x0897  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x08aa  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x08b3  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x08b7  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x08ee  */
    /* JADX WARN: Removed duplicated region for block: B:534:0x08f2  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x08f3 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void U() {
        /*
            Method dump skipped, instructions count: 2315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf3.U():void");
    }

    public final boolean W(int i) {
        return (this.D0 & i) == i;
    }

    public final void X() {
        this.q0.clear();
        super.C();
    }

    @Override // defpackage.ff3
    public final void n(StringBuilder sb) {
        sb.append(this.j + ":{\n");
        StringBuilder sb2 = new StringBuilder("  actualWidth:");
        sb2.append(this.U);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("  actualHeight:" + this.V);
        sb.append("\n");
        Iterator it = this.q0.iterator();
        while (it.hasNext()) {
            ((ff3) it.next()).n(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }
}
