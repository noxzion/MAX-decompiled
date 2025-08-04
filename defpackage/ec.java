package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* loaded from: classes.dex */
public final class ec implements d75 {
    public final yze d;
    public final wx1 e;
    public h75 f;
    public long g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final int a = 0;
    public final gc b = new gc(null, true);
    public final yze c = new yze(2048);
    public int i = -1;
    public long h = -1;

    public ec() {
        yze yzeVar = new yze(10);
        this.d = yzeVar;
        byte[] bArr = yzeVar.a;
        this.e = new wx1(bArr, bArr.length, 1, (byte) 0);
    }

    public final int a(q74 q74Var) throws EOFException, InterruptedIOException {
        int i = 0;
        while (true) {
            yze yzeVar = this.d;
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
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override // defpackage.d75
    public final void d(long j, long j2) {
        this.k = false;
        this.b.a();
        this.g = j2;
    }

    @Override // defpackage.d75
    public final void g(h75 h75Var) {
        this.f = h75Var;
        this.b.l(h75Var, new pse(0, 1, 0, (byte) 0));
        h75Var.w();
    }

    @Override // defpackage.d75
    public final boolean h(f75 f75Var) throws EOFException, InterruptedIOException {
        q74 q74Var = (q74) f75Var;
        int iA = a(q74Var);
        int i = iA;
        int i2 = 0;
        int i3 = 0;
        do {
            yze yzeVar = this.d;
            q74Var.r(yzeVar.a, 0, 2, false);
            yzeVar.H(0);
            if ((yzeVar.A() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                q74Var.r(yzeVar.a, 0, 4, false);
                wx1 wx1Var = this.e;
                wx1Var.q(14);
                int i4 = wx1Var.i(13);
                if (i4 <= 6) {
                    i++;
                    q74Var.Y = 0;
                    q74Var.b(i, false);
                } else {
                    q74Var.b(i4 - 6, false);
                    i3 += i4;
                }
            } else {
                i++;
                q74Var.Y = 0;
                q74Var.b(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - iA < 8192);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    @Override // defpackage.d75
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int i(defpackage.f75 r19, defpackage.le4 r20) throws com.google.android.exoplayer2.ParserException, java.io.EOFException, java.io.InterruptedIOException {
        /*
            Method dump skipped, instructions count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ec.i(f75, le4):int");
    }

    @Override // defpackage.d75
    public final void release() {
    }
}
