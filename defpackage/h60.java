package defpackage;

import com.google.android.exoplayer2.extractor.flv.TagPayloadReader$UnsupportedFormatException;
import java.util.Collections;

/* loaded from: classes.dex */
public final class h60 extends u2 {
    public static final int[] Y = {5512, 11025, 22050, 44100};
    public int X;
    public boolean c;
    public boolean o;

    public final boolean Z1(yze yzeVar) {
        if (this.c) {
            yzeVar.I(1);
        } else {
            int iV = yzeVar.v();
            int i = (iV >> 4) & 15;
            this.X = i;
            ape apeVar = (ape) this.b;
            if (i == 2) {
                int i2 = Y[(iV >> 2) & 3];
                tu5 tu5Var = new tu5();
                tu5Var.k = "audio/mpeg";
                tu5Var.x = 1;
                tu5Var.y = i2;
                apeVar.d(tu5Var.a());
                this.o = true;
            } else if (i == 7 || i == 8) {
                String str = i == 7 ? "audio/g711-alaw" : "audio/g711-mlaw";
                tu5 tu5Var2 = new tu5();
                tu5Var2.k = str;
                tu5Var2.x = 1;
                tu5Var2.y = 8000;
                apeVar.d(tu5Var2.a());
                this.o = true;
            } else if (i != 10) {
                throw new TagPayloadReader$UnsupportedFormatException(m4b.h(39, this.X, "Audio format not supported: "));
            }
            this.c = true;
        }
        return true;
    }

    public final boolean a2(long j, yze yzeVar) {
        int i = this.X;
        ape apeVar = (ape) this.b;
        if (i == 2) {
            int iC = yzeVar.c();
            apeVar.c(iC, yzeVar);
            ((ape) this.b).b(j, 1, iC, 0, null);
            return true;
        }
        int iV = yzeVar.v();
        if (iV != 0 || this.o) {
            if (this.X == 10 && iV != 1) {
                return false;
            }
            int iC2 = yzeVar.c();
            apeVar.c(iC2, yzeVar);
            ((ape) this.b).b(j, 1, iC2, 0, null);
            return true;
        }
        int iC3 = yzeVar.c();
        byte[] bArr = new byte[iC3];
        yzeVar.g(0, bArr, iC3);
        e eVarX = d8.x(new wx1(bArr, iC3, 1, (byte) 0), false);
        tu5 tu5Var = new tu5();
        tu5Var.k = "audio/mp4a-latm";
        tu5Var.h = eVarX.c;
        tu5Var.x = eVarX.b;
        tu5Var.y = eVarX.a;
        tu5Var.m = Collections.singletonList(bArr);
        apeVar.d(new vu5(tu5Var));
        this.o = true;
        return false;
    }
}
