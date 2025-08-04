package defpackage;

/* loaded from: classes2.dex */
public final class atd extends lbe {
    public psd c;

    public atd(ws8 ws8Var) {
        super(ws8Var);
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        if (str.equals("sticker")) {
            this.c = psd.a(ws8Var);
        } else {
            ws8Var.z();
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return wn6.i("{sticker = ", this.c.toString(), "}");
    }
}
