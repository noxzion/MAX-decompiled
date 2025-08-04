package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* loaded from: classes.dex */
public final class r3 implements d75 {
    public final t3 a = new t3(null, 0);
    public final yze b = new yze(2786);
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
        int iM;
        yze yzeVar = new yze(10);
        int i = 0;
        while (true) {
            q74Var = (q74) f75Var;
            q74Var.r(yzeVar.a, 0, 10, false);
            yzeVar.H(0);
            if (yzeVar.x() != 4801587) {
                break;
            }
            yzeVar.I(3);
            int iU = yzeVar.u();
            i += iU + 10;
            q74Var.b(iU, false);
        }
        q74Var.Y = 0;
        q74Var.b(i, false);
        int i2 = 0;
        int i3 = i;
        while (true) {
            q74Var.r(yzeVar.a, 0, 6, false);
            yzeVar.H(0);
            if (yzeVar.A() != 2935) {
                q74Var.Y = 0;
                i3++;
                if (i3 - i >= 8192) {
                    return false;
                }
                q74Var.b(i3, false);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                byte[] bArr = yzeVar.a;
                if (bArr.length < 6) {
                    iM = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    iM = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) * 2;
                } else {
                    byte b = bArr[4];
                    iM = gp0.m((b & 192) >> 6, b & 63);
                }
                if (iM == -1) {
                    return false;
                }
                q74Var.b(iM - 6, false);
            }
        }
    }

    @Override // defpackage.d75
    public final int i(f75 f75Var, le4 le4Var) throws EOFException, InterruptedIOException {
        yze yzeVar = this.b;
        int i = ((q74) f75Var).read(yzeVar.a, 0, 2786);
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
