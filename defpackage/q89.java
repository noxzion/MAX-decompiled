package defpackage;

import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class q89 extends lbe {
    public final ym8 c;

    public q89(ym8 ym8Var) {
        this.c = ym8Var;
    }

    public static final q89 c(ws8 ws8Var) {
        String strM;
        if (!ws8Var.m()) {
            return null;
        }
        int iX0 = ws8Var.x0();
        ym8 ym8VarH = null;
        for (int i = 0; i < iX0; i++) {
            try {
                strM = jjd.M(ws8Var);
            } catch (Throwable th) {
                udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th);
                Iterator it = uzc.a.iterator();
                while (it.hasNext()) {
                    ((ny9) it.next()).getClass();
                    ny9.a(th);
                }
                int iT = hr1.t(m4b.a);
                if (iT != 0) {
                    if (iT != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    throw th;
                }
                strM = null;
            }
            if (strM != null) {
                if (strM.equals("message")) {
                    ym8VarH = hhd.H(ws8Var);
                } else {
                    ws8Var.z();
                }
            }
        }
        return new q89(ym8VarH);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q89) && hhd.f(this.c, ((q89) obj).c);
    }

    public final int hashCode() {
        ym8 ym8Var = this.c;
        if (ym8Var == null) {
            return 0;
        }
        return ym8Var.hashCode();
    }

    @Override // defpackage.eae
    public final String toString() {
        return "Response(message=" + this.c + ")";
    }
}
