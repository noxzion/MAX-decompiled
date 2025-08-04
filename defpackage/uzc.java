package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public abstract class uzc {
    public static final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    public static final long[] b(ws8 ws8Var) {
        int iD;
        CopyOnWriteArraySet copyOnWriteArraySet = a;
        try {
            try {
                iD = jjd.D(ws8Var);
            } catch (Throwable th) {
                udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th);
                Iterator it = copyOnWriteArraySet.iterator();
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
                iD = 0;
            }
            if (iD == 0) {
                return null;
            }
            long[] jArr = new long[iD];
            for (int i = 0; i < iD; i++) {
                jArr[i] = jjd.J(ws8Var, 0L);
            }
            return jArr;
        } catch (Throwable th2) {
            udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th2);
            Iterator it2 = copyOnWriteArraySet.iterator();
            while (it2.hasNext()) {
                ((ny9) it2.next()).getClass();
                ny9.a(th2);
            }
            int iT2 = hr1.t(m4b.a);
            if (iT2 == 0) {
                return null;
            }
            if (iT2 != 1) {
                throw new NoWhenBranchMatchedException();
            }
            throw th2;
        }
    }
}
