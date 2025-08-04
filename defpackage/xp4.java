package defpackage;

import java.io.EOFException;

/* loaded from: classes.dex */
public final class xp4 implements ape {
    public final byte[] a = new byte[4096];

    @Override // defpackage.ape
    public final int a(iz3 iz3Var, int i, boolean z) throws EOFException {
        byte[] bArr = this.a;
        int i2 = iz3Var.read(bArr, 0, Math.min(bArr.length, i));
        if (i2 != -1) {
            return i2;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // defpackage.ape
    public final void b(long j, int i, int i2, int i3, yoe yoeVar) {
    }

    @Override // defpackage.ape
    public final void c(int i, yze yzeVar) {
        yzeVar.I(i);
    }

    @Override // defpackage.ape
    public final void d(vu5 vu5Var) {
    }
}
