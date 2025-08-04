package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* loaded from: classes.dex */
public final class s3 implements e75 {
    public final u3 a = new u3();
    public final ija b = new ija(2786);
    public boolean c;

    @Override // defpackage.e75
    public final void S(i75 i75Var) {
        this.a.k(i75Var, new pse(0, 1, 1, (byte) 0));
        i75Var.w();
        i75Var.M(new wc0(-9223372036854775807L));
    }

    @Override // defpackage.e75
    public final void d(long j, long j2) {
        this.c = false;
        this.a.a();
    }

    @Override // defpackage.e75
    public final int g(g75 g75Var, le4 le4Var) throws EOFException, InterruptedIOException {
        ija ijaVar = this.b;
        int i = ((r74) g75Var).read(ijaVar.a, 0, 2786);
        if (i == -1) {
            return -1;
        }
        ijaVar.G(0);
        ijaVar.F(i);
        boolean z = this.c;
        u3 u3Var = this.a;
        if (!z) {
            u3Var.n = 0L;
            this.c = true;
        }
        u3Var.f(ijaVar);
        return 0;
    }

    @Override // defpackage.e75
    public final boolean n(g75 g75Var) throws EOFException, InterruptedIOException {
        int iT;
        ija ijaVar = new ija(10);
        int i = 0;
        while (true) {
            ((r74) g75Var).r(ijaVar.a, 0, 10, false);
            ijaVar.G(0);
            if (ijaVar.x() != 4801587) {
                break;
            }
            ijaVar.H(3);
            int iT2 = ijaVar.t();
            i += iT2 + 10;
            ((r74) g75Var).b(iT2, false);
        }
        r74 r74Var = (r74) g75Var;
        r74Var.Y = 0;
        r74Var.b(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            r74Var.r(ijaVar.a, 0, 6, false);
            ijaVar.G(0);
            if (ijaVar.A() != 2935) {
                r74Var.Y = 0;
                i3++;
                if (i3 - i >= 8192) {
                    return false;
                }
                r74Var.b(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = ijaVar.a;
                if (bArr.length < 6) {
                    iT = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    iT = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) * 2;
                } else {
                    byte b = bArr[4];
                    iT = z3d.t((b & 192) >> 6, b & 63);
                }
                if (iT == -1) {
                    return false;
                }
                r74Var.b(iT - 6, false);
            }
        }
    }

    @Override // defpackage.e75
    public final void release() {
    }
}
