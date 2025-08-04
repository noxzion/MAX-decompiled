package defpackage;

/* loaded from: classes2.dex */
public final class h89 extends lbe {
    public vr8 c;

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        if (hhd.f(str, "reactionInfo")) {
            this.c = n1g.G(ws8Var);
        } else {
            ws8Var.z();
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return String.valueOf(this.c);
    }
}
