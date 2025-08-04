package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* loaded from: classes.dex */
public final class fc implements e75 {
    public boolean A0;
    public final wx1 X;
    public i75 Y;
    public long Z;
    public final int a;
    public final hc b;
    public final ija c;
    public final ija o;
    public long w0;
    public int x0;
    public boolean y0;
    public boolean z0;

    public fc(int i) {
        this.a = (i & 2) != 0 ? i | 1 : i;
        this.b = new hc(true, null, 0);
        this.c = new ija(2048);
        this.x0 = -1;
        this.w0 = -1L;
        ija ijaVar = new ija(10);
        this.o = ijaVar;
        byte[] bArr = ijaVar.a;
        this.X = new wx1(bArr, bArr.length, 2, (byte) 0);
    }

    @Override // defpackage.e75
    public final void S(i75 i75Var) {
        this.Y = i75Var;
        this.b.k(i75Var, new pse(0, 1, 1, (byte) 0));
        i75Var.w();
    }

    public final int a(r74 r74Var) throws EOFException, InterruptedIOException {
        int i = 0;
        while (true) {
            ija ijaVar = this.o;
            r74Var.r(ijaVar.a, 0, 10, false);
            ijaVar.G(0);
            if (ijaVar.x() != 4801587) {
                break;
            }
            ijaVar.H(3);
            int iT = ijaVar.t();
            i += iT + 10;
            r74Var.b(iT, false);
        }
        r74Var.Y = 0;
        r74Var.b(i, false);
        if (this.w0 == -1) {
            this.w0 = i;
        }
        return i;
    }

    @Override // defpackage.e75
    public final void d(long j, long j2) {
        this.z0 = false;
        this.b.a();
        this.Z = j2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    @Override // defpackage.e75
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int g(defpackage.g75 r19, defpackage.le4 r20) throws androidx.media3.common.ParserException, java.io.EOFException, java.io.InterruptedIOException {
        /*
            Method dump skipped, instructions count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fc.g(g75, le4):int");
    }

    @Override // defpackage.e75
    public final boolean n(g75 g75Var) throws EOFException, InterruptedIOException {
        r74 r74Var = (r74) g75Var;
        int iA = a(r74Var);
        int i = iA;
        int i2 = 0;
        int i3 = 0;
        do {
            ija ijaVar = this.o;
            r74Var.r(ijaVar.a, 0, 2, false);
            ijaVar.G(0);
            if ((ijaVar.A() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                r74 r74Var2 = (r74) g75Var;
                r74Var2.r(ijaVar.a, 0, 4, false);
                wx1 wx1Var = this.X;
                wx1Var.q(14);
                int i4 = wx1Var.i(13);
                if (i4 <= 6) {
                    i++;
                    r74Var2.Y = 0;
                    r74Var2.b(i, false);
                } else {
                    r74Var2.b(i4 - 6, false);
                    i3 += i4;
                }
            } else {
                i++;
                r74 r74Var3 = (r74) g75Var;
                r74Var3.Y = 0;
                r74Var3.b(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - iA < 8192);
        return false;
    }

    @Override // defpackage.e75
    public final void release() {
    }
}
