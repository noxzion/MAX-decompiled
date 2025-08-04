package defpackage;

import java.util.List;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes2.dex */
public final class rm9 extends lbe {
    public vr8 X;
    public long c;
    public long o;

    public rm9(ws8 ws8Var) {
        super(ws8Var);
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1716357513) {
            if (iHashCode != -1440013438) {
                if (iHashCode == -1361631597 && str.equals(ApiProtocol.PARAM_CHAT_ID)) {
                    this.c = jjd.J(ws8Var, 0L);
                    return;
                }
            } else if (str.equals("messageId")) {
                this.o = jjd.J(ws8Var, 0L);
                return;
            }
        } else if (str.equals("reactionInfo")) {
            this.X = n1g.G(ws8Var);
            return;
        }
        ws8Var.z();
    }

    @Override // defpackage.eae
    public final String toString() {
        List list;
        long j = this.c;
        long j2 = this.o;
        vr8 vr8Var = this.X;
        Integer numValueOf = (vr8Var == null || (list = vr8Var.a) == null) ? null : Integer.valueOf(list.size());
        StringBuilder sbK = hr1.k(j, "{chatId=", ", messageId=");
        sbK.append(j2);
        sbK.append(", reactionInfo = ");
        sbK.append(numValueOf);
        sbK.append(" }");
        return sbK.toString();
    }
}
