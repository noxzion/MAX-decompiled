package defpackage;

/* loaded from: classes.dex */
public final class r79 implements bpe {
    public xu5 a;
    public final byte[] b = new byte[16000];

    @Override // defpackage.bpe
    public final void a(long j, int i, int i2, int i3, zoe zoeVar) {
    }

    @Override // defpackage.bpe
    public final void b(ija ijaVar, int i, int i2) {
        while (i > 0) {
            byte[] bArr = this.b;
            int iMin = Math.min(i, bArr.length);
            ijaVar.e(0, bArr, iMin);
            i -= iMin;
        }
    }

    @Override // defpackage.bpe
    public final int c(jz3 jz3Var, int i, boolean z) {
        int i2 = i;
        while (i2 > 0) {
            byte[] bArr = this.b;
            boolean z2 = false;
            int i3 = jz3Var.read(bArr, 0, Math.min(i2, bArr.length));
            if (i3 != -1) {
                z2 = true;
            }
            oyb.k(z2);
            i2 -= i3;
        }
        return i;
    }

    @Override // defpackage.bpe
    public final void e(xu5 xu5Var) {
        this.a = xu5Var;
    }
}
