package defpackage;

/* loaded from: classes.dex */
public final class r90 implements yvf {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public r90(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public static r90 e(yvf yvfVar) {
        return new r90(yvfVar.c(), yvfVar.a(), yvfVar.b(), yvfVar.d());
    }

    @Override // defpackage.yvf
    public final float a() {
        return this.b;
    }

    @Override // defpackage.yvf
    public final float b() {
        return this.c;
    }

    @Override // defpackage.yvf
    public final float c() {
        return this.a;
    }

    @Override // defpackage.yvf
    public final float d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r90)) {
            return false;
        }
        r90 r90Var = (r90) obj;
        return Float.floatToIntBits(this.a) == Float.floatToIntBits(r90Var.a) && Float.floatToIntBits(this.b) == Float.floatToIntBits(r90Var.b) && Float.floatToIntBits(this.c) == Float.floatToIntBits(r90Var.c) && Float.floatToIntBits(this.d) == Float.floatToIntBits(r90Var.d);
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.d) ^ ((((((Float.floatToIntBits(this.a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.b)) * 1000003) ^ Float.floatToIntBits(this.c)) * 1000003);
    }

    public final String toString() {
        return "ImmutableZoomState{zoomRatio=" + this.a + ", maxZoomRatio=" + this.b + ", minZoomRatio=" + this.c + ", linearZoom=" + this.d + "}";
    }
}
