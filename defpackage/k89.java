package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes2.dex */
public final class k89 extends lbe {
    public final long c;
    public final Set o;

    public k89(long j, LinkedHashSet linkedHashSet) {
        this.c = j;
        this.o = linkedHashSet;
    }

    public static final k89 c(ws8 ws8Var) {
        int iK;
        if (!ws8Var.m() || (iK = jjd.K(ws8Var)) == 0) {
            return null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        long J = 0;
        for (int i = 0; i < iK; i++) {
            String strM = jjd.M(ws8Var);
            if (strM != null) {
                if (strM.equals(ApiProtocol.PARAM_CHAT_ID)) {
                    J = jjd.J(ws8Var, 0L);
                } else if (strM.equals("messageIds")) {
                    int iD = jjd.D(ws8Var);
                    for (int i2 = 0; i2 < iD; i2++) {
                        linkedHashSet.add(Long.valueOf(ws8Var.w0()));
                    }
                } else {
                    ws8Var.z();
                }
            }
        }
        return new k89(J, linkedHashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k89)) {
            return false;
        }
        k89 k89Var = (k89) obj;
        return this.c == k89Var.c && hhd.f(this.o, k89Var.o);
    }

    public final int hashCode() {
        return this.o.hashCode() + (Long.hashCode(this.c) * 31);
    }

    @Override // defpackage.eae
    public final String toString() {
        return "Response(chatId=" + this.c + ", messageIds=" + this.o + ")";
    }
}
