package defpackage;

/* loaded from: classes.dex */
public final class gx3 extends kw1 {
    public final float X;
    public final lhd o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gx3(lhd lhdVar, float f) {
        super(3, lhdVar, Float.valueOf(f));
        a24.p(lhdVar, "bitmapDescriptor must not be null");
        if (f <= 0.0f) {
            throw new IllegalArgumentException("refWidth must be positive");
        }
        this.o = lhdVar;
        this.X = f;
    }

    @Override // defpackage.kw1
    public final String toString() {
        StringBuilder sbM = hr1.m("[CustomCap: bitmapDescriptor=", String.valueOf(this.o), " refWidth=");
        sbM.append(this.X);
        sbM.append("]");
        return sbM.toString();
    }
}
