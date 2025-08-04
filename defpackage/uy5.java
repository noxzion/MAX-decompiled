package defpackage;

/* loaded from: classes.dex */
public final class uy5 {
    public static final uy5 d = new uy5(null, 7);
    public final v2f a;
    public final int b;
    public final int c;

    public /* synthetic */ uy5(v2f v2fVar, int i) {
        this((i & 1) != 0 ? null : v2fVar, 0, 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uy5)) {
            return false;
        }
        uy5 uy5Var = (uy5) obj;
        return hhd.f(this.a, uy5Var.a) && this.b == uy5Var.b && this.c == uy5Var.c;
    }

    public final int hashCode() {
        v2f v2fVar = this.a;
        return Integer.hashCode(this.c) + c3d.d(this.b, (v2fVar == null ? 0 : v2fVar.hashCode()) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExtractorData(videoContent=");
        sb.append(this.a);
        sb.append(", frameWidth=");
        sb.append(this.b);
        sb.append(", frameHeight=");
        return wn6.j(sb, this.c, ")");
    }

    public uy5(v2f v2fVar, int i, int i2) {
        this.a = v2fVar;
        this.b = i;
        this.c = i2;
    }
}
