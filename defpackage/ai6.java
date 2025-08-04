package defpackage;

import android.net.Uri;
import java.io.EOFException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class ai6 extends y18 {
    public static final AtomicInteger b1 = new AtomicInteger();
    public final int A0;
    public final Uri B0;
    public final boolean C0;
    public final int D0;
    public final qz3 E0;
    public final yz3 F0;
    public final te G0;
    public final boolean H0;
    public final boolean I0;
    public final cke J0;
    public final xh6 K0;
    public final List L0;
    public final xn4 M0;
    public final wo6 N0;
    public final ija O0;
    public final boolean P0;
    public final boolean Q0;
    public final long R0;
    public te S0;
    public pj6 T0;
    public int U0;
    public boolean V0;
    public volatile boolean W0;
    public boolean X0;
    public ws6 Y0;
    public boolean Z0;
    public boolean a1;
    public final int z0;

    public ai6(xh6 xh6Var, qz3 qz3Var, yz3 yz3Var, xu5 xu5Var, boolean z, qz3 qz3Var2, yz3 yz3Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, cke ckeVar, long j4, xn4 xn4Var, te teVar, wo6 wo6Var, ija ijaVar, boolean z6, cza czaVar) {
        super(qz3Var, yz3Var, xu5Var, i, obj, j, j2, j3);
        this.P0 = z;
        this.D0 = i2;
        this.a1 = z3;
        this.A0 = i3;
        this.F0 = yz3Var2;
        this.E0 = qz3Var2;
        this.V0 = yz3Var2 != null;
        this.Q0 = z2;
        this.B0 = uri;
        this.H0 = z5;
        this.J0 = ckeVar;
        this.R0 = j4;
        this.I0 = z4;
        this.K0 = xh6Var;
        this.L0 = list;
        this.M0 = xn4Var;
        this.G0 = teVar;
        this.N0 = wo6Var;
        this.O0 = ijaVar;
        this.C0 = z6;
        po5 po5Var = ws6.b;
        this.Y0 = e8c.X;
        this.z0 = b1.getAndIncrement();
    }

    public static byte[] e(String str) {
        if (fja.A(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // defpackage.gj7
    public final void a() {
        this.W0 = true;
    }

    @Override // defpackage.y18
    public final boolean c() {
        throw null;
    }

    public final void d(qz3 qz3Var, yz3 yz3Var, boolean z, boolean z2) {
        yz3 yz3VarB;
        long j;
        long j2;
        if (z) {
            z = this.U0 != 0;
            yz3VarB = yz3Var;
        } else {
            yz3VarB = yz3Var.b(this.U0);
        }
        try {
            r74 r74VarG = g(qz3Var, yz3VarB, z2);
            if (z) {
                r74VarG.z(this.U0);
            }
            while (!this.W0) {
                try {
                    try {
                        if (((e75) this.S0.b).g(r74VarG, te.Y) != 0) {
                            break;
                        }
                    } catch (EOFException e) {
                        if ((this.o.f & 16384) == 0) {
                            throw e;
                        }
                        ((e75) this.S0.b).d(0L, 0L);
                        j = r74VarG.o;
                        j2 = yz3Var.f;
                    }
                } catch (Throwable th) {
                    this.U0 = (int) (r74VarG.o - yz3Var.f);
                    throw th;
                }
            }
            j = r74VarG.o;
            j2 = yz3Var.f;
            this.U0 = (int) (j - j2);
        } finally {
            vx3.i(qz3Var);
        }
    }

    public final int f(int i) {
        oyb.k(!this.C0);
        if (i >= this.Y0.size()) {
            return 0;
        }
        return ((Integer) this.Y0.get(i)).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0163  */
    /* JADX WARN: Type inference failed for: r4v18, types: [s1e] */
    /* JADX WARN: Type inference failed for: r4v34, types: [s1e] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.r74 g(defpackage.qz3 r31, defpackage.yz3 r32, boolean r33) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1020
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ai6.g(qz3, yz3, boolean):r74");
    }

    @Override // defpackage.gj7
    public final void load() {
        te teVar;
        this.T0.getClass();
        if (this.S0 == null && (teVar = this.G0) != null) {
            e75 e75VarM = ((e75) teVar.b).m();
            if ((e75VarM instanceof mse) || (e75VarM instanceof ny5)) {
                this.S0 = this.G0;
                this.V0 = false;
            }
        }
        if (this.V0) {
            qz3 qz3Var = this.E0;
            qz3Var.getClass();
            yz3 yz3Var = this.F0;
            yz3Var.getClass();
            d(qz3Var, yz3Var, this.Q0, false);
            this.U0 = 0;
            this.V0 = false;
        }
        if (this.W0) {
            return;
        }
        if (!this.I0) {
            d(this.x0, this.b, this.P0, true);
        }
        this.X0 = !this.W0;
    }
}
