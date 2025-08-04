package defpackage;

/* loaded from: classes.dex */
public final class iuc {
    public final long a;
    public final long b;
    public final int c;
    public final int d;

    public iuc(akd akdVar, int i, int i2) {
        this.a = oze.S(akdVar.a);
        this.b = oze.S(akdVar.b);
        int i3 = akdVar.c;
        this.c = i3;
        int i4 = i3;
        while (true) {
            if (i4 <= 0) {
                break;
            }
            if ((i4 & 1) == 1) {
                oyb.j("Invalid speed divisor: " + i3, (i4 >> 1) == 0);
            } else {
                i2++;
                i4 >>= 1;
            }
        }
        this.d = Math.min(i2, i);
    }
}
