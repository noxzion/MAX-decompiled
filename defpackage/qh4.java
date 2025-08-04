package defpackage;

import java.io.EOFException;

/* loaded from: classes.dex */
public final class qh4 implements bpe {
    public final byte[] a = new byte[4096];

    @Override // defpackage.bpe
    public final void a(long j, int i, int i2, int i3, zoe zoeVar) {
    }

    @Override // defpackage.bpe
    public final void b(ija ijaVar, int i, int i2) {
        ijaVar.H(i);
    }

    @Override // defpackage.bpe
    public final int c(jz3 jz3Var, int i, boolean z) throws EOFException {
        byte[] bArr = this.a;
        int i2 = jz3Var.read(bArr, 0, Math.min(bArr.length, i));
        if (i2 != -1) {
            return i2;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // defpackage.bpe
    public final void e(xu5 xu5Var) {
    }
}
