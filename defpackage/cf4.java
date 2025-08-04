package defpackage;

/* loaded from: classes.dex */
public final class cf4 extends bm3 {
    @Override // defpackage.bm3
    public final void G(Object obj, float f) {
        df4 df4Var = (df4) obj;
        df4Var.D0.b = f / 10000.0f;
        df4Var.invalidateSelf();
    }

    @Override // defpackage.bm3
    public final float o(Object obj) {
        return ((df4) obj).D0.b * 10000.0f;
    }
}
