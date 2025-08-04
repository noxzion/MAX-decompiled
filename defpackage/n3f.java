package defpackage;

/* loaded from: classes2.dex */
public final class n3f {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public n3f(int i, int i2, int i3, int i4, int i5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n3f)) {
            return false;
        }
        n3f n3fVar = (n3f) obj;
        return this.a == n3fVar.a && this.b == n3fVar.b && this.c == n3fVar.c && this.d == n3fVar.d && this.e == n3fVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + am7.a(this.d, am7.a(this.c, am7.a(this.b, Integer.hashCode(this.a) * 31)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoDimension(landscapeWidth=");
        sb.append(this.a);
        sb.append(", landscapeHeight=");
        sb.append(this.b);
        sb.append(", portraitWidth=");
        sb.append(this.c);
        sb.append(", portraitHeight=");
        sb.append(this.d);
        sb.append(", fps=");
        return wn6.j(sb, this.e, ")");
    }
}
