package defpackage;

import androidx.media3.extractor.flv.TagPayloadReader$UnsupportedFormatException;
import java.util.Collections;

/* loaded from: classes.dex */
public final class i60 extends u2 {
    public static final int[] Y = {5512, 11025, 22050, 44100};
    public int X;
    public boolean c;
    public boolean o;

    public final boolean Z1(ija ijaVar) {
        if (this.c) {
            ijaVar.H(1);
        } else {
            int iU = ijaVar.u();
            int i = (iU >> 4) & 15;
            this.X = i;
            bpe bpeVar = (bpe) this.b;
            if (i == 2) {
                int i2 = Y[(iU >> 2) & 3];
                uu5 uu5Var = new uu5();
                uu5Var.m = c49.l("audio/mpeg");
                uu5Var.A = 1;
                uu5Var.B = i2;
                bpeVar.e(uu5Var.a());
                this.o = true;
            } else if (i == 7 || i == 8) {
                String str = i == 7 ? "audio/g711-alaw" : "audio/g711-mlaw";
                uu5 uu5Var2 = new uu5();
                uu5Var2.m = c49.l(str);
                uu5Var2.A = 1;
                uu5Var2.B = 8000;
                bpeVar.e(uu5Var2.a());
                this.o = true;
            } else if (i != 10) {
                throw new TagPayloadReader$UnsupportedFormatException("Audio format not supported: " + this.X);
            }
            this.c = true;
        }
        return true;
    }

    public final boolean a2(long j, ija ijaVar) {
        int i = this.X;
        bpe bpeVar = (bpe) this.b;
        if (i == 2) {
            int iA = ijaVar.a();
            bpeVar.b(ijaVar, iA, 0);
            ((bpe) this.b).a(j, 1, iA, 0, null);
            return true;
        }
        int iU = ijaVar.u();
        if (iU != 0 || this.o) {
            if (this.X == 10 && iU != 1) {
                return false;
            }
            int iA2 = ijaVar.a();
            bpeVar.b(ijaVar, iA2, 0);
            ((bpe) this.b).a(j, 1, iA2, 0, null);
            return true;
        }
        int iA3 = ijaVar.a();
        byte[] bArr = new byte[iA3];
        ijaVar.e(0, bArr, iA3);
        e eVarD = lp.D(new wx1(bArr, iA3, 2, (byte) 0), false);
        uu5 uu5Var = new uu5();
        uu5Var.m = c49.l("audio/mp4a-latm");
        uu5Var.i = eVarD.c;
        uu5Var.A = eVarD.b;
        uu5Var.B = eVarD.a;
        uu5Var.p = Collections.singletonList(bArr);
        bpeVar.e(new xu5(uu5Var));
        this.o = true;
        return false;
    }
}
