package defpackage;

import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class rud extends lbe {
    public ArrayList c;
    public long o;

    public rud(ws8 ws8Var) {
        super(ws8Var);
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        if (str.equals("marker")) {
            this.o = ws8Var.w0();
            return;
        }
        if (!str.equals("stickers")) {
            ws8Var.z();
            return;
        }
        int iD = jjd.D(ws8Var);
        this.c = new ArrayList(iD);
        for (int i = 0; i < iD; i++) {
            this.c.add(Long.valueOf(ws8Var.w0()));
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return "{stickerIds=" + this.c + ", marker=" + this.o + "}";
    }
}
