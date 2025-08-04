package defpackage;

import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class n89 extends lbe {
    public final j22 c;

    public n89(j22 j22Var) {
        this.c = j22Var;
    }

    public static final n89 c(ws8 ws8Var) {
        int iK;
        String strM;
        if (!ws8Var.m()) {
            return null;
        }
        try {
            iK = jjd.K(ws8Var);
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
            iK = 0;
        }
        if (iK == 0) {
            return null;
        }
        j22 j22VarA = null;
        for (int i = 0; i < iK; i++) {
            try {
                strM = jjd.M(ws8Var);
            } catch (Throwable th2) {
                udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th2);
                Iterator it2 = uzc.a.iterator();
                while (it2.hasNext()) {
                    ((ny9) it2.next()).getClass();
                    ny9.a(th2);
                }
                int iT2 = hr1.t(m4b.a);
                if (iT2 != 0) {
                    if (iT2 != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    throw th2;
                }
                strM = null;
            }
            if (strM != null) {
                if (strM.equals("chat")) {
                    j22VarA = j22.a(ws8Var);
                } else {
                    try {
                        ws8Var.z();
                    } catch (Throwable th3) {
                        udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th3);
                        Iterator it3 = uzc.a.iterator();
                        while (it3.hasNext()) {
                            ((ny9) it3.next()).getClass();
                            ny9.a(th3);
                        }
                        int iT3 = hr1.t(m4b.a);
                        if (iT3 != 0) {
                            if (iT3 != 1) {
                                throw new NoWhenBranchMatchedException();
                            }
                            throw th3;
                        }
                    }
                }
            }
        }
        return new n89(j22VarA);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n89) && hhd.f(this.c, ((n89) obj).c);
    }

    public final int hashCode() {
        j22 j22Var = this.c;
        if (j22Var == null) {
            return 0;
        }
        return j22Var.hashCode();
    }

    @Override // defpackage.eae
    public final String toString() {
        return "Response(chat=" + this.c + ")";
    }
}
