package defpackage;

import android.net.Uri;
import java.util.Map;

/* loaded from: classes.dex */
public final class lo6 implements qz3 {
    public int X;
    public final qz3 a;
    public final int b;
    public final sgb c;
    public final byte[] o;

    public lo6(qz3 qz3Var, int i, sgb sgbVar) {
        oyb.d(i > 0);
        this.a = qz3Var;
        this.b = i;
        this.c = sgbVar;
        this.o = new byte[1];
        this.X = i;
    }

    @Override // defpackage.qz3
    public final long G(yz3 yz3Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.qz3
    public final void H(cqe cqeVar) {
        cqeVar.getClass();
        this.a.H(cqeVar);
    }

    @Override // defpackage.qz3
    public final Map a() {
        return this.a.a();
    }

    @Override // defpackage.qz3
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.qz3
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // defpackage.jz3
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.X;
        qz3 qz3Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.o;
            if (qz3Var.read(bArr2, 0, 1) != -1) {
                int i4 = (bArr2[0] & 255) << 4;
                if (i4 != 0) {
                    byte[] bArr3 = new byte[i4];
                    int i5 = i4;
                    int i6 = 0;
                    while (i5 > 0) {
                        int i7 = qz3Var.read(bArr3, i6, i5);
                        if (i7 != -1) {
                            i6 += i7;
                            i5 -= i7;
                        }
                    }
                    while (i4 > 0 && bArr3[i4 - 1] == 0) {
                        i4--;
                    }
                    if (i4 > 0) {
                        ija ijaVar = new ija(i4, bArr3);
                        sgb sgbVar = this.c;
                        long jMax = !sgbVar.B0 ? sgbVar.y0 : Math.max(sgbVar.C0.j(true), sgbVar.y0);
                        int iA = ijaVar.a();
                        bpe bpeVar = sgbVar.A0;
                        bpeVar.getClass();
                        bpeVar.b(ijaVar, iA, 0);
                        bpeVar.a(jMax, 1, iA, 0, null);
                        sgbVar.B0 = true;
                    }
                }
                this.X = this.b;
            }
            return -1;
        }
        int i8 = qz3Var.read(bArr, i, Math.min(this.X, i2));
        if (i8 != -1) {
            this.X -= i8;
        }
        return i8;
    }
}
