package defpackage;

import android.net.Uri;
import java.io.EOFException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class zh6 extends x18 {
    public static final AtomicInteger a1 = new AtomicInteger();
    public final int A0;
    public final Uri B0;
    public final boolean C0;
    public final int D0;
    public final oz3 E0;
    public final xz3 F0;
    public final it4 G0;
    public final boolean H0;
    public final boolean I0;
    public final bke J0;
    public final wh6 K0;
    public final List L0;
    public final wn4 M0;
    public final vo6 N0;
    public final yze O0;
    public final boolean P0;
    public final boolean Q0;
    public it4 R0;
    public oj6 S0;
    public int T0;
    public boolean U0;
    public volatile boolean V0;
    public boolean W0;
    public ws6 X0;
    public boolean Y0;
    public boolean Z0;
    public final int z0;

    public zh6(wh6 wh6Var, oz3 oz3Var, xz3 xz3Var, vu5 vu5Var, boolean z, oz3 oz3Var2, xz3 xz3Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, bke bkeVar, wn4 wn4Var, it4 it4Var, vo6 vo6Var, yze yzeVar, boolean z6, bza bzaVar) {
        super(oz3Var, xz3Var, vu5Var, i, obj, j, j2, j3);
        this.P0 = z;
        this.D0 = i2;
        this.Z0 = z3;
        this.A0 = i3;
        this.F0 = xz3Var2;
        this.E0 = oz3Var2;
        this.U0 = xz3Var2 != null;
        this.Q0 = z2;
        this.B0 = uri;
        this.H0 = z5;
        this.J0 = bkeVar;
        this.I0 = z4;
        this.K0 = wh6Var;
        this.L0 = list;
        this.M0 = wn4Var;
        this.G0 = it4Var;
        this.N0 = vo6Var;
        this.O0 = yzeVar;
        this.C0 = z6;
        po5 po5Var = ws6.b;
        this.X0 = e8c.X;
        this.z0 = a1.getAndIncrement();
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

    @Override // defpackage.fj7
    public final void a() {
        this.V0 = true;
    }

    @Override // defpackage.x18
    public final boolean c() {
        throw null;
    }

    public final void d(oz3 oz3Var, xz3 xz3Var, boolean z, boolean z2) {
        xz3 xz3VarB;
        long j;
        long j2;
        if (z) {
            z = this.T0 != 0;
            xz3VarB = xz3Var;
        } else {
            xz3VarB = xz3Var.b(this.T0);
        }
        try {
            q74 q74VarG = g(oz3Var, xz3VarB, z2);
            if (z) {
                q74VarG.z(this.T0);
            }
            while (!this.V0) {
                try {
                    try {
                        if (((d75) this.R0.a).i(q74VarG, it4.o) != 0) {
                            break;
                        }
                    } catch (EOFException e) {
                        if ((this.o.X & 16384) == 0) {
                            throw e;
                        }
                        ((d75) this.R0.a).d(0L, 0L);
                        j = q74VarG.o;
                        j2 = xz3Var.f;
                    }
                } catch (Throwable th) {
                    this.T0 = (int) (q74VarG.o - xz3Var.f);
                    throw th;
                }
            }
            j = q74VarG.o;
            j2 = xz3Var.f;
            this.T0 = (int) (j - j2);
        } finally {
            bm3.f(oz3Var);
        }
    }

    public final int f(int i) {
        swb.h(!this.C0);
        if (i >= this.X0.size()) {
            return 0;
        }
        return ((Integer) this.X0.get(i)).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0159  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.q74 g(defpackage.oz3 r23, defpackage.xz3 r24, boolean r25) throws java.io.InterruptedIOException {
        /*
            Method dump skipped, instructions count: 921
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zh6.g(oz3, xz3, boolean):q74");
    }

    @Override // defpackage.fj7
    public final void load() {
        it4 it4Var;
        this.S0.getClass();
        if (this.R0 == null && (it4Var = this.G0) != null) {
            d75 d75Var = (d75) it4Var.a;
            if ((d75Var instanceof lse) || (d75Var instanceof my5)) {
                this.R0 = it4Var;
                this.U0 = false;
            }
        }
        if (this.U0) {
            oz3 oz3Var = this.E0;
            oz3Var.getClass();
            xz3 xz3Var = this.F0;
            xz3Var.getClass();
            d(oz3Var, xz3Var, this.Q0, false);
            this.T0 = 0;
            this.U0 = false;
        }
        if (this.V0) {
            return;
        }
        if (!this.I0) {
            d(this.x0, this.b, this.P0, true);
        }
        this.W0 = !this.V0;
    }
}
