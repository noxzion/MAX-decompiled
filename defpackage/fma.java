package defpackage;

/* loaded from: classes2.dex */
public final class fma {
    public final int a;
    public final int b;

    public fma(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fma)) {
            return false;
        }
        fma fmaVar = (fma) obj;
        return this.a == fmaVar.a && this.b == fmaVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Bitrate(dimension=");
        sb.append(this.a);
        sb.append(", bitrate=");
        return wn6.j(sb, this.b, ")");
    }
}
