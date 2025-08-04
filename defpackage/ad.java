package defpackage;

import androidx.media3.common.ParserException;
import java.nio.charset.Charset;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ad implements e75 {
    public static final int[] E0 = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] F0;
    public static final byte[] G0;
    public static final byte[] H0;
    public static final int I0;
    public i75 A0;
    public bpe B0;
    public vtc C0;
    public boolean D0;
    public int X;
    public int Y;
    public boolean Z;
    public final byte[] a;
    public final int b;
    public boolean c;
    public long o;
    public long w0;
    public int x0;
    public int y0;
    public long z0;

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        F0 = iArr;
        int i = oze.a;
        Charset charset = f22.c;
        G0 = "#!AMR\n".getBytes(charset);
        H0 = "#!AMR-WB\n".getBytes(charset);
        I0 = iArr[8];
    }

    public ad(int i) {
        this.b = (i & 2) != 0 ? i | 1 : i;
        this.a = new byte[1];
        this.x0 = -1;
    }

    @Override // defpackage.e75
    public final void S(i75 i75Var) {
        this.A0 = i75Var;
        this.B0 = i75Var.mo130B(0, 1);
        i75Var.w();
    }

    public final int a(r74 r74Var) throws ParserException {
        boolean z;
        r74Var.Y = 0;
        byte[] bArr = this.a;
        r74Var.r(bArr, 0, 1, false);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw ParserException.a(null, "Invalid padding bits for frame header " + ((int) b));
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (((z = this.c) && (i < 10 || i > 13)) || (!z && (i < 12 || i > 14)))) {
            return z ? F0[i] : E0[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.c ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw ParserException.a(null, sb.toString());
    }

    public final boolean b(r74 r74Var) {
        r74Var.Y = 0;
        byte[] bArr = G0;
        byte[] bArr2 = new byte[bArr.length];
        r74Var.r(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.c = false;
            r74Var.z(bArr.length);
            return true;
        }
        r74Var.Y = 0;
        byte[] bArr3 = H0;
        byte[] bArr4 = new byte[bArr3.length];
        r74Var.r(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.c = true;
        r74Var.z(bArr3.length);
        return true;
    }

    @Override // defpackage.e75
    public final void d(long j, long j2) {
        this.o = 0L;
        this.X = 0;
        this.Y = 0;
        if (j != 0) {
            vtc vtcVar = this.C0;
            if (vtcVar instanceof fe3) {
                this.z0 = (Math.max(0L, j - ((fe3) vtcVar).b) * 8000000) / r0.X;
                return;
            }
        }
        this.z0 = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fd  */
    @Override // defpackage.e75
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int g(defpackage.g75 r20, defpackage.le4 r21) throws androidx.media3.common.ParserException {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad.g(g75, le4):int");
    }

    @Override // defpackage.e75
    public final boolean n(g75 g75Var) {
        return b((r74) g75Var);
    }

    @Override // defpackage.e75
    public final void release() {
    }
}
