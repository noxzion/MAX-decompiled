package defpackage;

/* loaded from: classes2.dex */
public final class et extends lbe {
    public boolean c;
    public long o;

    public et(ws8 ws8Var) {
        super(ws8Var);
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        if (str.equals("success")) {
            this.c = jjd.E(ws8Var);
        } else if (str.equals("updateTime")) {
            this.o = jjd.J(ws8Var, 0L);
        } else {
            ws8Var.z();
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return "Response{success=" + this.c + ", updateTime=" + this.o + "}";
    }
}
