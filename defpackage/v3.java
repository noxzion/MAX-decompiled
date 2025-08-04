package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* loaded from: classes.dex */
public final class v3 implements d75 {
    public final t3 a = new t3(null, 1);
    public final yze b = new yze(16384);
    public boolean c;

    @Override // defpackage.d75
    public final void d(long j, long j2) {
        this.c = false;
        this.a.a();
    }

    @Override // defpackage.d75
    public final void g(h75 h75Var) {
        this.a.l(h75Var, new pse(0, 1, 0, (byte) 0));
        h75Var.w();
        h75Var.K(new si5(-9223372036854775807L));
    }

    @Override // defpackage.d75
    public final boolean h(f75 f75Var) throws EOFException, InterruptedIOException {
        q74 q74Var;
        int i;
        yze yzeVar = new yze(10);
        int i2 = 0;
        while (true) {
            q74Var = (q74) f75Var;
            q74Var.r(yzeVar.a, 0, 10, false);
            yzeVar.H(0);
            if (yzeVar.x() != 4801587) {
                break;
            }
            yzeVar.I(3);
            int iU = yzeVar.u();
            i2 += iU + 10;
            q74Var.b(iU, false);
        }
        q74Var.Y = 0;
        q74Var.b(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            q74Var.r(yzeVar.a, 0, 7, false);
            yzeVar.H(0);
            int iA = yzeVar.A();
            if (iA == 44096 || iA == 44097) {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = yzeVar.a;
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
                q74Var.b(i - 7, false);
            } else {
                q74Var.Y = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    return false;
                }
                q74Var.b(i4, false);
                i3 = 0;
            }
        }
    }

    @Override // defpackage.d75
    public final int i(f75 f75Var, le4 le4Var) throws EOFException, InterruptedIOException {
        yze yzeVar = this.b;
        int i = ((q74) f75Var).read(yzeVar.a, 0, 16384);
        if (i == -1) {
            return -1;
        }
        yzeVar.H(0);
        yzeVar.G(i);
        boolean z = this.c;
        t3 t3Var = this.a;
        if (!z) {
            t3Var.h(4, 0L);
            this.c = true;
        }
        t3Var.g(yzeVar);
        return 0;
    }

    @Override // defpackage.d75
    public final void release() {
    }
}
