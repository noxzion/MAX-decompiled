package defpackage;

/* loaded from: classes.dex */
public final class sj2 {
    public final i22 a;
    public final xm8 b;
    public final xm8 c;
    public final dcf d;
    public final sw8 e;
    public final jo2 f;

    public sj2(i22 i22Var, xm8 xm8Var, xm8 xm8Var2, dcf dcfVar, sw8 sw8Var, jo2 jo2Var) {
        this.a = i22Var;
        this.b = xm8Var;
        this.c = xm8Var2;
        this.d = dcfVar;
        this.e = sw8Var;
        this.f = jo2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sj2)) {
            return false;
        }
        sj2 sj2Var = (sj2) obj;
        return hhd.f(this.a, sj2Var.a) && hhd.f(this.b, sj2Var.b) && hhd.f(this.c, sj2Var.c) && this.d == sj2Var.d && hhd.f(this.e, sj2Var.e) && hhd.f(this.f, sj2Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ChatPreviewStubModel(chat=" + this.a + ", incomingMessage=" + this.b + ", outgoingMessage=" + this.c + ", messageViewStatus=" + this.d + ", messageTextLayoutRepository=" + this.e + ", chatTheme=" + this.f + ")";
    }
}
