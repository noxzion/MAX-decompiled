package defpackage;

/* loaded from: classes2.dex */
public final class o1f {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public o1f(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o1f)) {
            return false;
        }
        o1f o1fVar = (o1f) obj;
        return this.a == o1fVar.a && this.b == o1fVar.b && this.c == o1fVar.c && this.d == o1fVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + c3d.d(this.c, c3d.d(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VfxEmptyBlockColors(haloBubble1=");
        sb.append(this.a);
        sb.append(", haloBubble2=");
        sb.append(this.b);
        sb.append(", haloBubble3=");
        sb.append(this.c);
        sb.append(", haloBubble4=");
        return wn6.j(sb, this.d, ")");
    }
}
