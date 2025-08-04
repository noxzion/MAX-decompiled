package defpackage;

/* loaded from: classes2.dex */
public final class la3 extends lbe {
    public String c;
    public gze o;

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        if (str.equals("hash")) {
            this.c = ws8Var.z0();
        } else if (str.equals("user")) {
            this.o = ez3.U(ws8Var);
        } else {
            ws8Var.z();
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return "{hash='" + this.c + "', userSettings=" + this.o + "}";
    }
}
