package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class x8f extends lbe {
    public ArrayList c;

    public x8f(ws8 ws8Var) {
        super(ws8Var);
    }

    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        int iD;
        int i = 1;
        if (!hhd.f(str, "info")) {
            try {
                ws8Var.z();
                return;
            } catch (Throwable th) {
                udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th);
                Iterator it = uzc.a.iterator();
                while (it.hasNext()) {
                    ((ny9) it.next()).getClass();
                    ny9.a(th);
                }
                int iT = hr1.t(m4b.a);
                if (iT != 0) {
                    if (iT == 1) {
                        throw th;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
        }
        this.c = new ArrayList();
        try {
            iD = jjd.D(ws8Var);
        } catch (Throwable th2) {
            udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th2);
            Iterator it2 = uzc.a.iterator();
            while (it2.hasNext()) {
                ((ny9) it2.next()).getClass();
                ny9.a(th2);
            }
            int iT2 = hr1.t(m4b.a);
            if (iT2 != 0) {
                if (iT2 == 1) {
                    throw th2;
                }
                throw new NoWhenBranchMatchedException();
            }
            iD = 0;
        }
        for (int i2 = 0; i2 < iD; i2 += i) {
            try {
                ArrayList arrayList = this.c;
                if (arrayList != null) {
                    int iX0 = ws8Var.x0();
                    String strM = null;
                    String strM2 = null;
                    long J = 0;
                    for (int i3 = 0; i3 < iX0; i3++) {
                        String strZ0 = ws8Var.z0();
                        strZ0.getClass();
                        switch (strZ0) {
                            case "url":
                                strM = jjd.M(ws8Var);
                                break;
                            case "token":
                                strM2 = jjd.M(ws8Var);
                                break;
                            case "videoId":
                                J = jjd.J(ws8Var, 0L);
                                break;
                            default:
                                ws8Var.z();
                                break;
                        }
                    }
                    arrayList.add(new y8f(J, strM, strM2));
                    i = 1;
                }
            } catch (Throwable th3) {
                udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th3);
                Iterator it3 = uzc.a.iterator();
                while (it3.hasNext()) {
                    ((ny9) it3.next()).getClass();
                    ny9.a(th3);
                }
                int iT3 = hr1.t(m4b.a);
                if (iT3 != 0) {
                    if (iT3 == 1) {
                        throw th3;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
        }
    }

    @Override // defpackage.eae
    public final String toString() {
        ArrayList arrayList = this.c;
        return wn6.i("{videoUploadInfo=[", o23.c0(arrayList != null ? o23.s0(arrayList) : hw4.a, null, null, null, new u1c(28), 31), "]}");
    }
}
