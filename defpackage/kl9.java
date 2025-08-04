package defpackage;

import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes2.dex */
public final class kl9 extends lbe {
    public String c;
    public long o;

    public kl9(ws8 ws8Var) {
        super(ws8Var);
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        if (str.equals(ApiProtocol.PARAM_CHAT_ID)) {
            this.o = jjd.J(ws8Var, 0L);
        } else if (str.equals("text")) {
            this.c = jjd.M(ws8Var);
        } else {
            ws8Var.z();
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        StringBuilder sbJ = m4b.j("{chatId='", this.o, ", text='", this.c);
        sbJ.append("'}");
        return sbJ.toString();
    }
}
