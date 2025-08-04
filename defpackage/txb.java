package defpackage;

/* loaded from: classes.dex */
public final class txb {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;

    public txb(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i > 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof txb)) {
            return false;
        }
        txb txbVar = (txb) obj;
        return this.a == txbVar.a && this.b == txbVar.b && this.c == txbVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + c3d.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RateCallParams(threshold=");
        sb.append(this.a);
        sb.append(", sdkThreshold=");
        sb.append(this.b);
        sb.append(", minimumCallDuration=");
        return wn6.j(sb, this.c, ")");
    }
}
