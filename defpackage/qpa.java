package defpackage;

/* loaded from: classes2.dex */
public final class qpa extends lbe {
    public String c;

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        if (str.equals("url")) {
            this.c = ws8Var.z0();
        } else {
            ws8Var.z();
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return wn6.i("{url='", this.c, "'}");
    }
}
