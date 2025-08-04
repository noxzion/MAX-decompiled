package defpackage;

/* loaded from: classes2.dex */
public final class sm9 extends lbe {
    public long X;
    public long c;
    public m2b o;

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        switch (str) {
            case "presence":
                this.o = m2b.a(ws8Var);
                break;
            case "userId":
                this.c = ws8Var.w0();
                break;
            case "time":
                this.X = ws8Var.w0();
                break;
            default:
                ws8Var.z();
                break;
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return "{userId=" + this.c + ", presence=" + this.o + ", time=" + this.X + "}";
    }
}
