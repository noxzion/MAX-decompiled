package defpackage;

/* loaded from: classes2.dex */
public final class f3f {
    public final qjb a;
    public final float b;
    public final float c;
    public final boolean d;

    public f3f(l10 l10Var) {
        this.a = l10Var.a;
        this.b = l10Var.b;
        this.c = l10Var.c;
        this.d = l10Var.d;
    }

    public final l10 a() {
        l10 l10Var = new l10(1);
        l10Var.a = this.a;
        l10Var.b = this.b;
        l10Var.c = this.c;
        l10Var.d = this.d;
        return l10Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f3f.class != obj.getClass()) {
            return false;
        }
        f3f f3fVar = (f3f) obj;
        return Float.compare(f3fVar.b, this.b) == 0 && Float.compare(f3fVar.c, this.c) == 0 && this.d == f3fVar.d && this.a == f3fVar.a;
    }

    public final int hashCode() {
        qjb qjbVar = this.a;
        int iHashCode = (qjbVar != null ? qjbVar.hashCode() : 0) * 31;
        float f = this.b;
        int iFloatToIntBits = (iHashCode + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31;
        float f2 = this.c;
        return ((iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31) + (this.d ? 1 : 0);
    }

    public final String toString() {
        return "VideoConvertOptions{quality=" + this.a + ", startTrimPosition=" + this.b + ", endTrimPosition=" + this.c + ", mute=" + this.d + '}';
    }
}
