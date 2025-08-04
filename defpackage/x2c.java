package defpackage;

/* loaded from: classes2.dex */
public final class x2c extends lbe {
    public String c;
    public boolean o;

    public x2c(ws8 ws8Var) {
        super(ws8Var);
        this.o = true;
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        if (str.equals("tls")) {
            this.o = ws8Var.u0();
        } else if (str.equals("redirectHost")) {
            this.c = jjd.M(ws8Var);
        } else {
            ws8Var.z();
        }
    }

    public final String c() {
        int iIndexOf;
        if (r1g.p(this.c) || (iIndexOf = this.c.indexOf(":")) <= 0) {
            return null;
        }
        String str = this.c;
        return str.substring(iIndexOf + 1, str.length());
    }

    @Override // defpackage.eae
    public final String toString() {
        return "{redirectHost='" + this.c + "', tls=" + this.o + "}";
    }
}
