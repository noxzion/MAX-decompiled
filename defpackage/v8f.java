package defpackage;

import androidx.media3.extractor.flv.TagPayloadReader$UnsupportedFormatException;

/* loaded from: classes.dex */
public final class v8f extends u2 {
    public int X;
    public boolean Y;
    public boolean Z;
    public final ija c;
    public final ija o;
    public int w0;

    public v8f(bpe bpeVar) {
        super(11, bpeVar);
        this.c = new ija(pfa.b);
        this.o = new ija(4);
    }

    public final boolean Z1(ija ijaVar) throws TagPayloadReader$UnsupportedFormatException {
        int iU = ijaVar.u();
        int i = (iU >> 4) & 15;
        int i2 = iU & 15;
        if (i2 != 7) {
            throw new TagPayloadReader$UnsupportedFormatException(wn6.h(i2, "Video format not supported: "));
        }
        this.w0 = i;
        return i != 5;
    }

    public final boolean a2(long j, ija ijaVar) {
        int iU = ijaVar.u();
        byte[] bArr = ijaVar.a;
        int i = ijaVar.b;
        int i2 = i + 1;
        ijaVar.b = i2;
        int i3 = ((bArr[i] & 255) << 24) >> 8;
        ijaVar.b = i + 2;
        int i4 = ((bArr[i2] & 255) << 8) | i3;
        ijaVar.b = i + 3;
        long j2 = (((bArr[r5] & 255) | i4) * 1000) + j;
        bpe bpeVar = (bpe) this.b;
        if (iU == 0 && !this.Y) {
            byte[] bArr2 = new byte[ijaVar.a()];
            ija ijaVar2 = new ija(bArr2);
            ijaVar.e(0, bArr2, ijaVar.a());
            uc0 uc0VarA = uc0.a(ijaVar2);
            this.X = uc0VarA.b;
            uu5 uu5Var = new uu5();
            uu5Var.m = c49.l("video/avc");
            uu5Var.i = uc0VarA.l;
            uu5Var.s = uc0VarA.c;
            uu5Var.t = uc0VarA.d;
            uu5Var.w = uc0VarA.k;
            uu5Var.p = uc0VarA.a;
            bpeVar.e(uu5Var.a());
            this.Y = true;
            return false;
        }
        if (iU != 1 || !this.Y) {
            return false;
        }
        int i5 = this.w0 == 1 ? 1 : 0;
        if (!this.Z && i5 == 0) {
            return false;
        }
        ija ijaVar3 = this.o;
        byte[] bArr3 = ijaVar3.a;
        bArr3[0] = 0;
        bArr3[1] = 0;
        bArr3[2] = 0;
        int i6 = 4 - this.X;
        int i7 = 0;
        while (ijaVar.a() > 0) {
            ijaVar.e(i6, ijaVar3.a, this.X);
            ijaVar3.G(0);
            int iY = ijaVar3.y();
            ija ijaVar4 = this.c;
            ijaVar4.G(0);
            bpeVar.b(ijaVar4, 4, 0);
            bpeVar.b(ijaVar, iY, 0);
            i7 = i7 + 4 + iY;
        }
        ((bpe) this.b).a(j2, i5, i7, 0, null);
        this.Z = true;
        return true;
    }
}
