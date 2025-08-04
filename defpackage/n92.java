package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class n92 extends lbe {
    public uj3 X;
    public List c;
    public j22 o;

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        switch (str) {
            case "chat":
                this.o = j22.a(ws8Var);
                break;
            case "user":
                this.X = uj3.e(ws8Var);
                break;
            case "chats":
                this.c = zy.b(ws8Var);
                break;
            default:
                ws8Var.z();
                break;
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        cqc.Y.getClass();
        return "{chats=" + Integer.valueOf(ete.p(this.c)) + ", chat=" + this.o + ", contact=" + this.X + "}";
    }
}
