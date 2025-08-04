package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class b06 implements wy6 {
    public final /* synthetic */ AtomicBoolean a;

    public b06(AtomicBoolean atomicBoolean) {
        this.a = atomicBoolean;
    }

    @Override // defpackage.wy6
    public final Object a(w4 w4Var) {
        r7e r7eVarD = w4Var.d(g2b.class);
        AtomicBoolean atomicBoolean = this.a;
        return new hk7(new lge("Fresco Debug"), new vz0(0, atomicBoolean, AtomicBoolean.class, "get", "get()Z", 0, 26), new ph2(atomicBoolean, 3, r7eVarD), zhc.T, 16);
    }
}
