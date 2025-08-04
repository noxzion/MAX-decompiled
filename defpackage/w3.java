package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* loaded from: classes.dex */
public final class w3 implements e75 {
    public final u3 a = new u3(null, 0, 1);
    public final ija b = new ija(16384);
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
        int i = ((r74) g75Var).read(ijaVar.a, 0, 16384);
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
        int i;
        ija ijaVar = new ija(10);
        int i2 = 0;
        while (true) {
            ((r74) g75Var).r(ijaVar.a, 0, 10, false);
            ijaVar.G(0);
            if (ijaVar.x() != 4801587) {
                break;
            }
            ijaVar.H(3);
            int iT = ijaVar.t();
            i2 += iT + 10;
            ((r74) g75Var).b(iT, false);
        }
        r74 r74Var = (r74) g75Var;
        r74Var.Y = 0;
        r74Var.b(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            r74Var.r(ijaVar.a, 0, 7, false);
            ijaVar.G(0);
            int iA = ijaVar.A();
            if (iA == 44096 || iA == 44097) {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = ijaVar.a;
                if (bArr.length < 7) {
                    i = -1;
                } else {
                    int i6 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
                    if (i6 == 65535) {
                        i6 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
                    } else {
                        i5 = 4;
                    }
                    if (iA == 44097) {
                        i5 += 2;
                    }
                    i = i6 + i5;
                }
                if (i == -1) {
                    return false;
                }
                r74Var.b(i - 7, false);
            } else {
                r74Var.Y = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    return false;
                }
                r74Var.b(i4, false);
                i3 = 0;
            }
        }
    }

    @Override // defpackage.e75
    public final void release() {
    }
}
