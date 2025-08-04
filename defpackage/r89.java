package defpackage;

import java.util.Collections;
import java.util.List;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes2.dex */
public final class r89 extends lbe {
    public long c;
    public List o;

    public r89(ws8 ws8Var) {
        super(ws8Var);
        if (this.o == null) {
            this.o = Collections.emptyList();
        }
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        str.getClass();
        if (str.equals(ApiProtocol.PARAM_CHAT_ID)) {
            this.c = ws8Var.w0();
        } else if (str.equals("messages")) {
            this.o = zy.e(ws8Var);
        } else {
            ws8Var.z();
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        return "{chatId=" + this.c + ", messages=" + ete.p(this.o) + "}";
    }
}
