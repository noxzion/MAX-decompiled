package defpackage;

/* loaded from: classes2.dex */
public final class x7f {
    public final int a;
    public final int b;
    public final int c;

    public x7f(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x7f)) {
            return false;
        }
        x7f x7fVar = (x7f) obj;
        return this.a == x7fVar.a && this.b == x7fVar.b && this.c == x7fVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + am7.a(this.b, Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoQualityUpdate(maxBitrate=");
        sb.append(this.a);
        sb.append(", maxDimension=");
        sb.append(this.b);
        sb.append(", source=");
        return wn6.j(sb, this.c, ")");
    }
}
