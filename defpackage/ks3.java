package defpackage;

/* loaded from: classes.dex */
public final class ks3 {
    public final boolean a;
    public final int b;
    public final int c;
    public final float d;
    public final float e;
    public final int f;

    public ks3(boolean z, int i, int i2, float f, float f2, int i3) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = f;
        this.e = f2;
        this.f = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ks3)) {
            return false;
        }
        ks3 ks3Var = (ks3) obj;
        return this.a == ks3Var.a && this.b == ks3Var.b && this.c == ks3Var.c && Float.compare(this.d, ks3Var.d) == 0 && Float.compare(this.e, ks3Var.e) == 0 && this.f == ks3Var.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + th2.e(th2.e(c3d.d(this.c, c3d.d(this.b, Boolean.hashCode(this.a) * 31, 31), 31), this.d, 31), this.e, 31);
    }

    public final String toString() {
        return "AnimationState(isVisible=" + this.a + ", totalHeight=" + this.b + ", directionY=" + this.c + ", offsetY=" + this.d + ", startY=" + this.e + ", inset=" + this.f + ")";
    }
}
