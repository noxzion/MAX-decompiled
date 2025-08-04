package defpackage;

import java.io.EOFException;

/* loaded from: classes.dex */
public final class w1e implements bpe {
    public final bpe a;
    public final s1e b;
    public u1e h;
    public xu5 i;
    public final m54 c = new m54();
    public int e = 0;
    public int f = 0;
    public byte[] g = oze.f;
    public final ija d = new ija();

    public w1e(bpe bpeVar, s1e s1eVar) {
        this.a = bpeVar;
        this.b = s1eVar;
    }

    @Override // defpackage.bpe
    public final void a(long j, int i, int i2, int i3, zoe zoeVar) {
        if (this.h == null) {
            this.a.a(j, i, i2, i3, zoeVar);
            return;
        }
        oyb.c("DRM on subtitles is not supported", zoeVar == null);
        int i4 = (this.f - i3) - i2;
        this.h.Q(this.g, i4, i2, t1e.c, new b44(this, j, i, 6));
        int i5 = i4 + i2;
        this.e = i5;
        if (i5 == this.f) {
            this.e = 0;
            this.f = 0;
        }
    }

    @Override // defpackage.bpe
    public final void b(ija ijaVar, int i, int i2) {
        if (this.h == null) {
            this.a.b(ijaVar, i, i2);
            return;
        }
        f(i);
        ijaVar.e(this.f, this.g, i);
        this.f += i;
    }

    @Override // defpackage.bpe
    public final int c(jz3 jz3Var, int i, boolean z) throws EOFException {
        if (this.h == null) {
            return this.a.c(jz3Var, i, z);
        }
        f(i);
        int i2 = jz3Var.read(this.g, this.f, i);
        if (i2 != -1) {
            this.f += i2;
            return i2;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // defpackage.bpe
    public final void e(xu5 xu5Var) {
        xu5Var.n.getClass();
        String str = xu5Var.n;
        oyb.d(c49.g(str) == 3);
        boolean zEquals = xu5Var.equals(this.i);
        s1e s1eVar = this.b;
        if (!zEquals) {
            this.i = xu5Var;
            this.h = s1eVar.b(xu5Var) ? s1eVar.d(xu5Var) : null;
        }
        u1e u1eVar = this.h;
        bpe bpeVar = this.a;
        if (u1eVar == null) {
            bpeVar.e(xu5Var);
            return;
        }
        uu5 uu5VarA = xu5Var.a();
        uu5VarA.m = c49.l("application/x-media3-cues");
        uu5VarA.i = str;
        uu5VarA.r = Long.MAX_VALUE;
        uu5VarA.G = s1eVar.e(xu5Var);
        bpeVar.e(new xu5(uu5VarA));
    }

    public final void f(int i) {
        int length = this.g.length;
        int i2 = this.f;
        if (length - i2 >= i) {
            return;
        }
        int i3 = i2 - this.e;
        int iMax = Math.max(i3 * 2, i + i3);
        byte[] bArr = this.g;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.e, bArr2, 0, i3);
        this.e = 0;
        this.f = i3;
        this.g = bArr2;
    }
}
