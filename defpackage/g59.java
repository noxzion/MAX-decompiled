package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.contacts.MissedContactsException;
import ru.ok.tamtam.errors.TamErrorException;

/* loaded from: classes2.dex */
public final class g59 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ wia Y;
    public final /* synthetic */ r59 Z;
    public final /* synthetic */ long[] w0;
    public final /* synthetic */ zb9 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g59(wia wiaVar, r59 r59Var, long[] jArr, zb9 zb9Var, Continuation continuation) {
        super(2, continuation);
        this.Y = wiaVar;
        this.Z = r59Var;
        this.w0 = jArr;
        this.x0 = zb9Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((g59) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        g59 g59Var = new g59(this.Y, this.Z, this.w0, this.x0, continuation);
        g59Var.X = obj;
        return g59Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        zj3 zj3Var;
        wx3.H(obj);
        ou3 ou3Var = (ou3) this.X;
        jue jueVar = jue.a;
        zb9 zb9Var = this.x0;
        wia wiaVar = this.Y;
        int i = 0;
        long[] jArr = this.w0;
        r59 r59Var = this.Z;
        if (wiaVar != null) {
            boolean zI = r59Var.i();
            bs bsVar = r59Var.x0;
            if (zI && n1g.A(ou3Var)) {
                wj3 wj3Var = (wj3) wiaVar.a;
                tm3 tm3Var = (tm3) wiaVar.b;
                try {
                    zj3Var = (zj3) r59Var.c.getValue();
                } catch (Throwable th) {
                    try {
                        dn7 dn7Var = r59Var.y0;
                        ArrayList arrayList = new ArrayList();
                        int length = jArr.length;
                        while (i < length) {
                            long j = jArr[i];
                            if (((Boolean) dn7Var.invoke(new Long(j))).booleanValue()) {
                                arrayList.add(new Long(j));
                            }
                            i++;
                        }
                        if (arrayList.isEmpty()) {
                            udd.q("MissedContactsController", "request was failed but another parallel request fill contacts!");
                            bsVar.removeAll(cs.h0(jArr));
                            return jueVar;
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            long jLongValue = ((Number) it.next()).longValue();
                            r59Var.h().b(jLongValue);
                            zb9Var.a(jLongValue);
                        }
                        MissedContactsException missedContactsException = new MissedContactsException(th, arrayList);
                        ((pv3) ((f0a) r59Var.X.getValue()).a.c(pv3.class)).a("ONEME-6334", missedContactsException);
                        udd.s("MissedContactsController", "requestContacts fail! " + o23.c0(arrayList, null, null, null, null, 63), missedContactsException);
                        Throwable cause = th.getCause();
                        TamErrorException tamErrorException = cause instanceof TamErrorException ? (TamErrorException) cause : null;
                        if (tamErrorException == null) {
                            tamErrorException = th;
                        }
                        if (lce.c(tamErrorException)) {
                            throw tamErrorException;
                        }
                        if ((tamErrorException instanceof TamErrorException) && "not.found".equals(tamErrorException.a.b)) {
                            udd.s("MissedContactsController", "requestContacts: exception, not found", null);
                        } else {
                            if (th instanceof CancellationException) {
                                throw th;
                            }
                            r59Var.a.g(this.b, th);
                        }
                    } catch (Throwable th2) {
                        bsVar.removeAll(cs.h0(jArr));
                        throw th2;
                    }
                }
                if (wj3Var == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                zj3Var.a(wj3Var, jArr, 0L);
                if (tm3Var != null) {
                    ((q2b) r59Var.o.getValue()).h(0L, fu7.n(tm3Var.c));
                }
                bsVar.removeAll(cs.h0(jArr));
                return jueVar;
            }
        }
        r59Var.x0.removeAll(cs.h0(jArr));
        int i2 = zb9Var.d;
        int length2 = jArr.length;
        while (i < length2) {
            long j2 = jArr[i];
            zb9Var.b[zb9Var.e(j2)] = j2;
            i++;
        }
        return jueVar;
    }
}
