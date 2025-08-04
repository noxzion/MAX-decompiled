package defpackage;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader$UnsupportedFormatException;

/* loaded from: classes.dex */
public final class u8f extends u2 {
    public int X;
    public boolean Y;
    public boolean Z;
    public final yze c;
    public final yze o;
    public int w0;

    public u8f(ape apeVar) {
        super(10, apeVar);
        this.c = new yze(kjd.l);
        this.o = new yze(4);
    }

    public final boolean Z1(yze yzeVar) throws TagPayloadReader$UnsupportedFormatException {
        int iV = yzeVar.v();
        int i = (iV >> 4) & 15;
        int i2 = iV & 15;
        if (i2 != 7) {
            throw new TagPayloadReader$UnsupportedFormatException(m4b.h(39, i2, "Video format not supported: "));
        }
        this.w0 = i;
        return i != 5;
    }

    public final boolean a2(long j, yze yzeVar) throws ParserException {
        int iV = yzeVar.v();
        byte[] bArr = yzeVar.a;
        int i = yzeVar.b;
        int i2 = i + 1;
        yzeVar.b = i2;
        int i3 = ((bArr[i] & 255) << 24) >> 8;
        yzeVar.b = i + 2;
        int i4 = ((bArr[i2] & 255) << 8) | i3;
        yzeVar.b = i + 3;
        long j2 = (((bArr[r5] & 255) | i4) * 1000) + j;
        ape apeVar = (ape) this.b;
        if (iV == 0 && !this.Y) {
            byte[] bArr2 = new byte[yzeVar.c()];
            yze yzeVar2 = new yze(bArr2);
            yzeVar.g(0, bArr2, yzeVar.c());
            tc0 tc0VarA = tc0.a(yzeVar2);
            this.X = tc0VarA.b;
            tu5 tu5Var = new tu5();
            tu5Var.k = "video/avc";
            tu5Var.h = tc0VarA.f;
            tu5Var.p = tc0VarA.c;
            tu5Var.q = tc0VarA.d;
            tu5Var.t = tc0VarA.e;
            tu5Var.m = tc0VarA.a;
            apeVar.d(new vu5(tu5Var));
            this.Y = true;
            return false;
        }
        if (iV != 1 || !this.Y) {
            return false;
        }
        int i5 = this.w0 == 1 ? 1 : 0;
        if (!this.Z && i5 == 0) {
            return false;
        }
        yze yzeVar3 = this.o;
        byte[] bArr3 = yzeVar3.a;
        bArr3[0] = 0;
        bArr3[1] = 0;
        bArr3[2] = 0;
        int i6 = 4 - this.X;
        int i7 = 0;
        while (yzeVar.c() > 0) {
            yzeVar.g(i6, yzeVar3.a, this.X);
            yzeVar3.H(0);
            int iY = yzeVar3.y();
            yze yzeVar4 = this.c;
            yzeVar4.H(0);
            apeVar.c(4, yzeVar4);
            apeVar.c(iY, yzeVar);
            i7 = i7 + 4 + iY;
        }
        ((ape) this.b).b(j2, i5, i7, 0, null);
        this.Z = true;
        return true;
    }
}
