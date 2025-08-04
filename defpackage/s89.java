package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class s89 extends lbe {
    public tr8 X;
    public Long Y;
    public ArrayList c;
    public vr8 o;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.lbe
    public final void b(ws8 ws8Var, String str) {
        int iD;
        if (str != null) {
            Long lValueOf = null;
            tr8 tr8VarM = null;
            switch (str.hashCode()) {
                case -1716357513:
                    if (str.equals("reactionInfo")) {
                        this.o = n1g.G(ws8Var);
                        return;
                    }
                    break;
                case -1370485892:
                    if (str.equals("yourReaction")) {
                        try {
                            tr8VarM = hwf.m(ws8Var);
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
                        }
                        this.X = tr8VarM;
                        return;
                    }
                    break;
                case -1122997398:
                    if (str.equals("reactions")) {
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
                        if (iD == 0) {
                            return;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < iD; i++) {
                            arrayList.add(hwf.m(ws8Var));
                        }
                        this.c = arrayList;
                        return;
                    }
                    break;
                case -1081306054:
                    if (str.equals("marker")) {
                        try {
                            lValueOf = Long.valueOf(jjd.J(ws8Var, 0L));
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
                        }
                        this.Y = lValueOf;
                        return;
                    }
                    break;
            }
        }
        ws8Var.z();
    }

    @Override // defpackage.eae
    public final String toString() {
        ArrayList arrayList = this.c;
        return "MsgGetDetailedReactionsCmd, reactions = " + (arrayList != null ? o23.c0(arrayList, null, null, null, new xz6(28), 31) : null) + " + " + this.o + " + " + this.X + " + " + this.Y;
    }
}
