package defpackage;

/* loaded from: classes2.dex */
public final class ra2 extends lbe {
    public long c;
    public int o;

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        if (str.equals("unread")) {
            this.o = ws8Var.v0();
        } else if (str.equals("mark")) {
            this.c = ws8Var.w0();
        } else {
            ws8Var.z();
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return "{mark=" + this.c + ", unread=" + this.o + "}";
    }
}
