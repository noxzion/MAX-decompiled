package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.util.SparseIntArray;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes.dex */
public final class pj6 implements dj7, ij7, kyc, i75, ujc {
    public static final Set n1 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final int A0;
    public final ud B0;
    public final ArrayList C0;
    public final List D0;
    public final jj6 E0;
    public final jj6 F0;
    public final Handler G0;
    public final ArrayList H0;
    public final Map I0;
    public zx2 J0;
    public nj6[] K0;
    public int[] L0;
    public final HashSet M0;
    public final SparseIntArray N0;
    public lj6 O0;
    public int P0;
    public int Q0;
    public boolean R0;
    public boolean S0;
    public int T0;
    public xu5 U0;
    public xu5 V0;
    public boolean W0;
    public final l34 X;
    public woe X0;
    public final xu5 Y;
    public Set Y0;
    public final no4 Z;
    public int[] Z0;
    public final String a;
    public int a1;
    public final int b;
    public boolean b1;
    public final lv1 c;
    public boolean[] c1;
    public boolean[] d1;
    public long e1;
    public long f1;
    public boolean g1;
    public boolean h1;
    public boolean i1;
    public boolean j1;
    public long k1;
    public xn4 l1;
    public ai6 m1;
    public final uh6 o;
    public final fo4 w0;
    public final mk9 x0;
    public final ul7 y0 = new ul7("Loader:HlsSampleStreamWrapper", 1);
    public final jn z0;

    /* JADX WARN: Type inference failed for: r1v12, types: [jj6] */
    /* JADX WARN: Type inference failed for: r1v13, types: [jj6] */
    public pj6(String str, int i, lv1 lv1Var, uh6 uh6Var, Map map, l34 l34Var, long j, xu5 xu5Var, no4 no4Var, fo4 fo4Var, mk9 mk9Var, jn jnVar, int i2) {
        this.a = str;
        this.b = i;
        this.c = lv1Var;
        this.o = uh6Var;
        this.I0 = map;
        this.X = l34Var;
        this.Y = xu5Var;
        this.Z = no4Var;
        this.w0 = fo4Var;
        this.x0 = mk9Var;
        this.z0 = jnVar;
        this.A0 = i2;
        ud udVar = new ud(10, (byte) 0);
        udVar.c = null;
        udVar.b = false;
        udVar.o = null;
        this.B0 = udVar;
        this.L0 = new int[0];
        Set set = n1;
        this.M0 = new HashSet(set.size());
        this.N0 = new SparseIntArray(set.size());
        this.K0 = new nj6[0];
        this.d1 = new boolean[0];
        this.c1 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.C0 = arrayList;
        this.D0 = Collections.unmodifiableList(arrayList);
        this.H0 = new ArrayList();
        final int i3 = 0;
        this.E0 = new Runnable(this) { // from class: jj6
            public final /* synthetic */ pj6 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i3) {
                    case 0:
                        this.b.z();
                        break;
                    default:
                        pj6 pj6Var = this.b;
                        pj6Var.R0 = true;
                        pj6Var.z();
                        break;
                }
            }
        };
        final int i4 = 1;
        this.F0 = new Runnable(this) { // from class: jj6
            public final /* synthetic */ pj6 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i4) {
                    case 0:
                        this.b.z();
                        break;
                    default:
                        pj6 pj6Var = this.b;
                        pj6Var.R0 = true;
                        pj6Var.z();
                        break;
                }
            }
        };
        this.G0 = oze.o(null);
        this.e1 = j;
        this.f1 = j;
    }

    public static qh4 e(int i, int i2) {
        ez3.j0("Unmapped track with id " + i + " of type " + i2);
        return new qh4();
    }

    public static xu5 n(xu5 xu5Var, xu5 xu5Var2, boolean z) {
        String strC;
        String strV;
        if (xu5Var == null) {
            return xu5Var2;
        }
        String str = xu5Var2.n;
        int iG = c49.g(str);
        String str2 = xu5Var.j;
        if (oze.u(iG, str2) == 1) {
            strV = oze.v(iG, str2);
            strC = c49.c(strV);
        } else {
            String strA = c49.a(str2, str);
            strC = str;
            strV = strA;
        }
        uu5 uu5VarA = xu5Var2.a();
        uu5VarA.a = xu5Var.a;
        uu5VarA.b = xu5Var.b;
        uu5VarA.c = ws6.j(xu5Var.c);
        uu5VarA.d = xu5Var.d;
        uu5VarA.e = xu5Var.e;
        uu5VarA.f = xu5Var.f;
        uu5VarA.g = z ? xu5Var.g : -1;
        uu5VarA.h = z ? xu5Var.h : -1;
        uu5VarA.i = strV;
        if (iG == 2) {
            uu5VarA.s = xu5Var.t;
            uu5VarA.t = xu5Var.u;
            uu5VarA.u = xu5Var.v;
        }
        if (strC != null) {
            uu5VarA.d(strC);
        }
        int i = xu5Var.B;
        if (i != -1 && iG == 1) {
            uu5VarA.A = i;
        }
        a39 a39VarB = xu5Var.k;
        if (a39VarB != null) {
            a39 a39Var = xu5Var2.k;
            if (a39Var != null) {
                a39VarB = a39Var.b(a39VarB);
            }
            uu5VarA.j = a39VarB;
        }
        return new xu5(uu5VarA);
    }

    public static int v(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 3;
    }

    public final void A() throws IOException {
        this.y0.c();
        uh6 uh6Var = this.o;
        BehindLiveWindowException behindLiveWindowException = uh6Var.o;
        if (behindLiveWindowException != null) {
            throw behindLiveWindowException;
        }
        Uri uri = uh6Var.p;
        if (uri == null || !uh6Var.t) {
            return;
        }
        e84 e84Var = (e84) uh6Var.g.b.get(uri);
        e84Var.b.c();
        IOException iOException = e84Var.y0;
        if (iOException != null) {
            throw iOException;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15, types: [qh4] */
    @Override // defpackage.i75
    /* renamed from: B */
    public final bpe mo130B(int i, int i2) {
        Integer numValueOf = Integer.valueOf(i2);
        Set set = n1;
        boolean zContains = set.contains(numValueOf);
        HashSet hashSet = this.M0;
        SparseIntArray sparseIntArray = this.N0;
        nj6 nj6Var = null;
        if (zContains) {
            oyb.d(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.L0[i3] = i;
                }
                nj6Var = this.L0[i3] == i ? this.K0[i3] : e(i, i2);
            }
        } else {
            int i4 = 0;
            while (true) {
                nj6[] nj6VarArr = this.K0;
                if (i4 >= nj6VarArr.length) {
                    break;
                }
                if (this.L0[i4] == i) {
                    nj6Var = nj6VarArr[i4];
                    break;
                }
                i4++;
            }
        }
        if (nj6Var == null) {
            if (this.j1) {
                return e(i, i2);
            }
            int length = this.K0.length;
            boolean z = i2 == 1 || i2 == 2;
            nj6Var = new nj6(this.X, this.Z, this.w0, this.I0);
            nj6Var.t = this.e1;
            if (z) {
                nj6Var.I = this.l1;
                nj6Var.z = true;
            }
            long j = this.k1;
            if (nj6Var.F != j) {
                nj6Var.F = j;
                nj6Var.z = true;
            }
            if (this.m1 != null) {
                nj6Var.C = r2.z0;
            }
            nj6Var.f = this;
            int i5 = length + 1;
            int[] iArrCopyOf = Arrays.copyOf(this.L0, i5);
            this.L0 = iArrCopyOf;
            iArrCopyOf[length] = i;
            nj6[] nj6VarArr2 = this.K0;
            int i6 = oze.a;
            Object[] objArrCopyOf = Arrays.copyOf(nj6VarArr2, nj6VarArr2.length + 1);
            objArrCopyOf[nj6VarArr2.length] = nj6Var;
            this.K0 = (nj6[]) objArrCopyOf;
            boolean[] zArrCopyOf = Arrays.copyOf(this.d1, i5);
            this.d1 = zArrCopyOf;
            zArrCopyOf[length] = z;
            this.b1 |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (v(i2) > v(this.P0)) {
                this.Q0 = length;
                this.P0 = i2;
            }
            this.c1 = Arrays.copyOf(this.c1, i5);
        }
        if (i2 != 5) {
            return nj6Var;
        }
        if (this.O0 == null) {
            this.O0 = new lj6(nj6Var, this.A0);
        }
        return this.O0;
    }

    public final void C(uoe[] uoeVarArr, int... iArr) {
        this.X0 = j(uoeVarArr);
        this.Y0 = new HashSet();
        for (int i : iArr) {
            this.Y0.add(this.X0.a(i));
        }
        this.a1 = 0;
        Handler handler = this.G0;
        lv1 lv1Var = this.c;
        Objects.requireNonNull(lv1Var);
        handler.post(new oc4(27, lv1Var));
        this.S0 = true;
    }

    public final void D() {
        for (nj6 nj6Var : this.K0) {
            nj6Var.y(this.g1);
        }
        this.g1 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dj7
    public final void E(gj7 gj7Var, long j, long j2) {
        zx2 zx2Var = (zx2) gj7Var;
        this.J0 = null;
        uh6 uh6Var = this.o;
        uh6Var.getClass();
        if (zx2Var instanceof nh6) {
            nh6 nh6Var = (nh6) zx2Var;
            uh6Var.n = nh6Var.y0;
            Uri uri = nh6Var.b.a;
            byte[] bArr = nh6Var.A0;
            bArr.getClass();
            lv1 lv1Var = uh6Var.j;
            lv1Var.getClass();
            uri.getClass();
        }
        long j3 = zx2Var.a;
        Uri uri2 = zx2Var.x0.c;
        yi7 yi7Var = new yi7(j2);
        this.x0.getClass();
        this.z0.z(yi7Var, zx2Var.c, this.b, zx2Var.o, zx2Var.X, zx2Var.Y, zx2Var.Z, zx2Var.w0);
        if (this.S0) {
            this.c.j(this);
            return;
        }
        pj7 pj7Var = new pj7();
        pj7Var.a = this.e1;
        m(new qj7(pj7Var));
    }

    public final boolean F(long j, boolean z) {
        ai6 ai6Var;
        boolean z2;
        this.e1 = j;
        if (y()) {
            this.f1 = j;
            return true;
        }
        boolean z3 = this.o.q;
        ArrayList arrayList = this.C0;
        if (z3) {
            for (int i = 0; i < arrayList.size(); i++) {
                ai6Var = (ai6) arrayList.get(i);
                if (ai6Var.Z == j) {
                    break;
                }
            }
            ai6Var = null;
        } else {
            ai6Var = null;
        }
        if (this.R0 && !z) {
            int length = this.K0.length;
            for (int i2 = 0; i2 < length; i2++) {
                nj6 nj6Var = this.K0[i2];
                if (!(ai6Var != null ? nj6Var.z(ai6Var.f(i2)) : nj6Var.A(j, false)) && (this.d1[i2] || !this.b1)) {
                    z2 = false;
                    break;
                }
            }
            z2 = true;
            if (z2) {
                return false;
            }
        }
        this.f1 = j;
        this.i1 = false;
        arrayList.clear();
        ul7 ul7Var = this.y0;
        if (ul7Var.A()) {
            if (this.R0) {
                for (nj6 nj6Var2 : this.K0) {
                    nj6Var2.h();
                }
            }
            ul7Var.s();
        } else {
            ul7Var.c = null;
            D();
        }
        return true;
    }

    @Override // defpackage.i75
    public final void M(vtc vtcVar) {
    }

    @Override // defpackage.dj7
    public final sz0 U(gj7 gj7Var, long j, long j2, IOException iOException, int i) {
        boolean zU;
        sz0 sz0Var;
        int i2;
        zx2 zx2Var = (zx2) gj7Var;
        boolean z = zx2Var instanceof ai6;
        if (z && !((ai6) zx2Var).a1 && (iOException instanceof HttpDataSource$InvalidResponseCodeException) && ((i2 = ((HttpDataSource$InvalidResponseCodeException) iOException).o) == 410 || i2 == 404)) {
            return ul7.o;
        }
        long j3 = zx2Var.x0.b;
        Uri uri = zx2Var.x0.c;
        yi7 yi7Var = new yi7(j2);
        oze.h0(zx2Var.Z);
        oze.h0(zx2Var.w0);
        wi7 wi7Var = new wi7(i, iOException);
        uh6 uh6Var = this.o;
        nv4 nv4VarK = jjd.k(uh6Var.r);
        this.x0.getClass();
        sz0 sz0VarI = mk9.i(nv4VarK, wi7Var);
        if (sz0VarI == null || sz0VarI.b != 2) {
            zU = false;
        } else {
            g55 g55Var = uh6Var.r;
            zU = g55Var.u(g55Var.p(uh6Var.h.d(zx2Var.o)), sz0VarI.c);
        }
        if (zU) {
            if (z && j3 == 0) {
                ArrayList arrayList = this.C0;
                oyb.k(((ai6) arrayList.remove(arrayList.size() - 1)) == zx2Var);
                if (arrayList.isEmpty()) {
                    this.f1 = this.e1;
                } else {
                    ((ai6) gwf.t(arrayList)).Z0 = true;
                }
            }
            sz0Var = ul7.X;
        } else {
            long jM = mk9.m(wi7Var);
            sz0Var = jM != -9223372036854775807L ? new sz0(jM, 0, 5, false) : ul7.Y;
        }
        sz0 sz0Var2 = sz0Var;
        boolean z2 = !sz0Var2.a();
        this.z0.B(yi7Var, zx2Var.c, this.b, zx2Var.o, zx2Var.X, zx2Var.Y, zx2Var.Z, zx2Var.w0, iOException, z2);
        if (z2) {
            this.J0 = null;
        }
        if (zU) {
            if (this.S0) {
                this.c.j(this);
            } else {
                pj7 pj7Var = new pj7();
                pj7Var.a = this.e1;
                m(new qj7(pj7Var));
            }
        }
        return sz0Var2;
    }

    @Override // defpackage.ij7
    public final void a() {
        for (nj6 nj6Var : this.K0) {
            nj6Var.y(true);
            zn4 zn4Var = nj6Var.h;
            if (zn4Var != null) {
                zn4Var.f(nj6Var.e);
                nj6Var.h = null;
                nj6Var.g = null;
            }
        }
    }

    @Override // defpackage.kyc
    public final boolean b() {
        return this.y0.A();
    }

    @Override // defpackage.ujc
    public final void c() {
        this.G0.post(this.E0);
    }

    public final void d() {
        oyb.k(this.S0);
        this.X0.getClass();
        this.Y0.getClass();
    }

    @Override // defpackage.kyc
    public final long f() {
        if (y()) {
            return this.f1;
        }
        if (this.i1) {
            return Long.MIN_VALUE;
        }
        return t().w0;
    }

    public final woe j(uoe[] uoeVarArr) {
        for (int i = 0; i < uoeVarArr.length; i++) {
            uoe uoeVar = uoeVarArr[i];
            xu5[] xu5VarArr = new xu5[uoeVar.a];
            for (int i2 = 0; i2 < uoeVar.a; i2++) {
                xu5 xu5Var = uoeVar.d[i2];
                int iD = this.Z.d(xu5Var);
                uu5 uu5VarA = xu5Var.a();
                uu5VarA.J = iD;
                xu5VarArr[i2] = uu5VarA.a();
            }
            uoeVarArr[i] = new uoe(uoeVar.b, xu5VarArr);
        }
        return new woe(uoeVarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0282 A[PHI: r0
  0x0282: PHI (r0v13 sh6) = (r0v12 sh6), (r0v22 sh6) binds: [B:102:0x024d, B:110:0x026e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01d0  */
    @Override // defpackage.kyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m(defpackage.qj7 r60) {
        /*
            Method dump skipped, instructions count: 1412
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pj6.m(qj7):boolean");
    }

    public final void q(int i) {
        ArrayList arrayList;
        oyb.k(!this.y0.A());
        int i2 = i;
        loop0: while (true) {
            arrayList = this.C0;
            if (i2 >= arrayList.size()) {
                i2 = -1;
                break;
            }
            int i3 = i2;
            while (true) {
                if (i3 >= arrayList.size()) {
                    ai6 ai6Var = (ai6) arrayList.get(i2);
                    for (int i4 = 0; i4 < this.K0.length; i4++) {
                        if (this.K0[i4].n() > ai6Var.f(i4)) {
                            break;
                        }
                    }
                    break loop0;
                }
                if (((ai6) arrayList.get(i3)).C0) {
                    break;
                } else {
                    i3++;
                }
            }
            i2++;
        }
        if (i2 == -1) {
            return;
        }
        long j = t().w0;
        ai6 ai6Var2 = (ai6) arrayList.get(i2);
        oze.X(arrayList, i2, arrayList.size());
        for (int i5 = 0; i5 < this.K0.length; i5++) {
            this.K0[i5].j(ai6Var2.f(i5));
        }
        if (arrayList.isEmpty()) {
            this.f1 = this.e1;
        } else {
            ((ai6) gwf.t(arrayList)).Z0 = true;
        }
        this.i1 = false;
        int i6 = this.P0;
        long j2 = ai6Var2.Z;
        jn jnVar = this.z0;
        jnVar.getClass();
        jnVar.P(new i78(1, i6, null, 3, null, oze.h0(j2), oze.h0(j)));
    }

    @Override // defpackage.kyc
    public final long r() {
        long j;
        if (this.i1) {
            return Long.MIN_VALUE;
        }
        if (y()) {
            return this.f1;
        }
        long jMax = this.e1;
        ai6 ai6VarT = t();
        if (!ai6VarT.X0) {
            ArrayList arrayList = this.C0;
            ai6VarT = arrayList.size() > 1 ? (ai6) rf0.e(arrayList, 2) : null;
        }
        if (ai6VarT != null) {
            jMax = Math.max(jMax, ai6VarT.w0);
        }
        if (this.R0) {
            for (nj6 nj6Var : this.K0) {
                synchronized (nj6Var) {
                    j = nj6Var.v;
                }
                jMax = Math.max(jMax, j);
            }
        }
        return jMax;
    }

    public final ai6 t() {
        return (ai6) rf0.e(this.C0, 1);
    }

    @Override // defpackage.kyc
    public final void u(long j) {
        ul7 ul7Var = this.y0;
        if (ul7Var.w() || y()) {
            return;
        }
        boolean zA = ul7Var.A();
        uh6 uh6Var = this.o;
        List list = this.D0;
        if (zA) {
            this.J0.getClass();
            if (uh6Var.o != null ? false : uh6Var.r.t(j, this.J0, list)) {
                ul7Var.s();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && uh6Var.b((ai6) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            q(size);
        }
        int size2 = (uh6Var.o != null || uh6Var.r.length() < 2) ? list.size() : uh6Var.r.g(j, list);
        if (size2 < this.C0.size()) {
            q(size2);
        }
    }

    @Override // defpackage.i75
    public final void w() {
        this.j1 = true;
        this.G0.post(this.F0);
    }

    @Override // defpackage.dj7
    public final void x(gj7 gj7Var, long j, long j2, boolean z) {
        zx2 zx2Var = (zx2) gj7Var;
        this.J0 = null;
        long j3 = zx2Var.a;
        Uri uri = zx2Var.x0.c;
        yi7 yi7Var = new yi7(j2);
        this.x0.getClass();
        this.z0.x(yi7Var, zx2Var.c, this.b, zx2Var.o, zx2Var.X, zx2Var.Y, zx2Var.Z, zx2Var.w0);
        if (z) {
            return;
        }
        if (y() || this.T0 == 0) {
            D();
        }
        if (this.T0 > 0) {
            this.c.j(this);
        }
    }

    public final boolean y() {
        return this.f1 != -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z() {
        int i;
        if (!this.W0 && this.Z0 == null && this.R0) {
            int i2 = 0;
            for (nj6 nj6Var : this.K0) {
                if (nj6Var.q() == null) {
                    return;
                }
            }
            woe woeVar = this.X0;
            if (woeVar != null) {
                int i3 = woeVar.a;
                int[] iArr = new int[i3];
                this.Z0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        nj6[] nj6VarArr = this.K0;
                        if (i5 < nj6VarArr.length) {
                            xu5 xu5VarQ = nj6VarArr[i5].q();
                            oyb.l(xu5VarQ);
                            xu5 xu5Var = this.X0.a(i4).d[0];
                            String str = xu5Var.n;
                            String str2 = xu5VarQ.n;
                            int iG = c49.g(str2);
                            if (iG != 3) {
                                if (iG == c49.g(str)) {
                                    break;
                                } else {
                                    i5++;
                                }
                            } else if (oze.a(str2, str) && (!("application/cea-608".equals(str2) || "application/cea-708".equals(str2)) || xu5VarQ.G == xu5Var.G)) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                    }
                    this.Z0[i4] = i5;
                }
                Iterator it = this.H0.iterator();
                while (it.hasNext()) {
                    ((hj6) it.next()).a();
                }
                return;
            }
            int length = this.K0.length;
            int i6 = 0;
            int i7 = -1;
            int i8 = -2;
            while (true) {
                int i9 = 1;
                if (i6 >= length) {
                    break;
                }
                xu5 xu5VarQ2 = this.K0[i6].q();
                oyb.l(xu5VarQ2);
                String str3 = xu5VarQ2.n;
                if (c49.k(str3)) {
                    i9 = 2;
                } else if (!c49.h(str3)) {
                    i9 = c49.j(str3) ? 3 : -2;
                }
                if (v(i9) > v(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            uoe uoeVar = this.o.h;
            int i10 = uoeVar.a;
            this.a1 = -1;
            this.Z0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.Z0[i11] = i11;
            }
            uoe[] uoeVarArr = new uoe[length];
            int i12 = 0;
            while (i12 < length) {
                xu5 xu5VarQ3 = this.K0[i12].q();
                oyb.l(xu5VarQ3);
                String str4 = this.a;
                xu5 xu5Var2 = this.Y;
                if (i12 == i7) {
                    xu5[] xu5VarArr = new xu5[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        xu5 xu5VarF = uoeVar.d[i13];
                        if (i8 == 1 && xu5Var2 != null) {
                            xu5VarF = xu5VarF.f(xu5Var2);
                        }
                        xu5VarArr[i13] = i10 == 1 ? xu5VarQ3.f(xu5VarF) : n(xu5VarF, xu5VarQ3, true);
                    }
                    uoeVarArr[i12] = new uoe(str4, xu5VarArr);
                    this.a1 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !c49.h(xu5VarQ3.n)) {
                        xu5Var2 = null;
                    }
                    StringBuilder sbN = me4.n(str4, ":muxed:");
                    sbN.append(i12 < i7 ? i12 : i12 - 1);
                    i = 0;
                    uoeVarArr[i12] = new uoe(sbN.toString(), n(xu5Var2, xu5VarQ3, false));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.X0 = j(uoeVarArr);
            oyb.k(this.Y0 == null ? 1 : i14);
            this.Y0 = Collections.emptySet();
            this.S0 = true;
            this.c.z();
        }
    }
}
