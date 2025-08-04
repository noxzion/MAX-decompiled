package defpackage;

import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class a99 extends lbe {
    public final vr8 c;
    public final String o;

    public a99(vr8 vr8Var, String str) {
        this.c = vr8Var;
        this.o = str;
    }

    public static final a99 c(ws8 ws8Var) {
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
        vr8 vr8VarG = null;
        String strM2 = null;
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
                if (strM.equals("reactionInfo")) {
                    vr8VarG = n1g.G(ws8Var);
                } else if (strM.equals("error")) {
                    try {
                        strM2 = jjd.M(ws8Var);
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
                        strM2 = null;
                    }
                } else {
                    try {
                        ws8Var.z();
                    } catch (Throwable th4) {
                        udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th4);
                        Iterator it4 = uzc.a.iterator();
                        while (it4.hasNext()) {
                            ((ny9) it4.next()).getClass();
                            ny9.a(th4);
                        }
                        int iT4 = hr1.t(m4b.a);
                        if (iT4 != 0) {
                            if (iT4 != 1) {
                                throw new NoWhenBranchMatchedException();
                            }
                            throw th4;
                        }
                    }
                }
            }
        }
        return new a99(vr8VarG, strM2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a99)) {
            return false;
        }
        a99 a99Var = (a99) obj;
        return hhd.f(this.c, a99Var.c) && hhd.f(this.o, a99Var.o);
    }

    public final int hashCode() {
        vr8 vr8Var = this.c;
        int iHashCode = (vr8Var == null ? 0 : vr8Var.hashCode()) * 31;
        String str = this.o;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // defpackage.eae
    public final String toString() {
        return "Response(reactionInfo=" + this.c + ", error=" + this.o + ")";
    }
}
