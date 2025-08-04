package defpackage;

import android.net.Uri;
import java.util.Map;

/* loaded from: classes.dex */
public final class ko6 implements oz3 {
    public int X;
    public final oz3 a;
    public final int b;
    public final rgb c;
    public final byte[] o;

    public ko6(oz3 oz3Var, int i, rgb rgbVar) {
        swb.e(i > 0);
        this.a = oz3Var;
        this.b = i;
        this.c = rgbVar;
        this.o = new byte[1];
        this.X = i;
    }

    @Override // defpackage.oz3
    public final long N(xz3 xz3Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.oz3
    public final void O(bqe bqeVar) {
        bqeVar.getClass();
        this.a.O(bqeVar);
    }

    @Override // defpackage.oz3
    public final Map a() {
        return this.a.a();
    }

    @Override // defpackage.oz3
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.oz3
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // defpackage.iz3
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.X;
        oz3 oz3Var = this.a;
        if (i3 == 0) {
            byte[] bArr2 = this.o;
            int i4 = 0;
            if (oz3Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & 255) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    while (i6 > 0) {
                        int i7 = oz3Var.read(bArr3, i4, i6);
                        if (i7 != -1) {
                            i4 += i7;
                            i6 -= i7;
                        }
                    }
                    while (i5 > 0 && bArr3[i5 - 1] == 0) {
                        i5--;
                    }
                    if (i5 > 0) {
                        yze yzeVar = new yze(i5, bArr3);
                        rgb rgbVar = this.c;
                        long jMax = !rgbVar.C0 ? rgbVar.y0 : Math.max(rgbVar.D0.h(), rgbVar.y0);
                        int iC = yzeVar.c();
                        vjc vjcVar = rgbVar.B0;
                        vjcVar.getClass();
                        vjcVar.c(iC, yzeVar);
                        vjcVar.b(jMax, 1, iC, 0, null);
                        rgbVar.C0 = true;
                    }
                }
                this.X = this.b;
            }
            return -1;
        }
        int i8 = oz3Var.read(bArr, i, Math.min(this.X, i2));
        if (i8 != -1) {
            this.X -= i8;
        }
        return i8;
    }
}
