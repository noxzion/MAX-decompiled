package defpackage;

import android.os.SystemClock;
import java.math.BigInteger;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import ru.ok.android.externcalls.analytics.events.EventItemValueKt;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;

/* loaded from: classes2.dex */
public final class sh5 implements xrd {
    public final d4b a;
    public final boolean b;
    public final s16 c;
    public final k40 d;
    public final k40 e;
    public final re4 f;

    public sh5(w41 w41Var, d4b d4bVar, fje fjeVar, boolean z, mw0 mw0Var, bx0 bx0Var, xwb xwbVar) {
        this.a = d4bVar;
        this.b = z;
        this.c = mw0Var;
        this.d = new k40(fjeVar, w41Var, xwbVar, "incomingP2PFirstDataStat", "direct_incoming");
        this.e = new k40(fjeVar, w41Var, xwbVar, "outgoingP2PFirstDataStat", "direct_outgoing");
        re4 re4Var = new re4();
        re4Var.a = z;
        re4Var.c = fjeVar;
        re4Var.d = bx0Var;
        re4Var.e = w41Var;
        re4Var.f = xwbVar;
        re4Var.g = "";
        this.f = re4Var;
    }

    public static boolean b(b0d b0dVar) {
        List list = (List) b0dVar.b;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                BigInteger bigInteger = ((ynd) it.next()).j;
                if (bigInteger != null && bigInteger.compareTo(BigInteger.ZERO) > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.xrd
    public final void a(zwb zwbVar) {
        re4 re4Var = this.f;
        if (re4Var.b) {
            return;
        }
        k40 k40Var = this.d;
        if (k40Var.b) {
            return;
        }
        k40 k40Var2 = this.e;
        if (k40Var2.b) {
            return;
        }
        s16 s16Var = this.c;
        Object objInvoke = s16Var.invoke();
        ane aneVar = ane.c;
        List list = zwbVar.c;
        boolean z = true;
        if (objInvoke == aneVar) {
            iw1 iw1VarC = zwbVar.c();
            if (iw1VarC == null || !b(gwf.O(gwf.P(list, iw1VarC))) || re4Var.b) {
                return;
            }
            if (((Number) ((s16) re4Var.d).invoke()).intValue() == 0) {
                re4Var.b = true;
                return;
            }
            Long l = (Long) re4Var.h;
            if (l == null) {
                ((xwb) re4Var.f).log("ServerTopologyFirstDataStat", "Data is received but accept event wasn't triggered");
                return;
            }
            ((fje) ((eje) re4Var.c)).getClass();
            ((x41) ((w41) re4Var.e)).c("first_media_received", EventItemValueKt.toEventItemValue(SystemClock.elapsedRealtime() - l.longValue()), new EventItemsMap(Collections.singletonMap("call_type", EventItemValueKt.toEventItemValue((String) re4Var.g))));
            re4Var.b = true;
            return;
        }
        iw1 iw1VarC2 = zwbVar.c();
        if (iw1VarC2 == null) {
            return;
        }
        b0d b0dVarO = gwf.O(gwf.P(list, iw1VarC2));
        boolean zB = b(b0dVarO);
        List list2 = (List) b0dVarO.c;
        if (list2.isEmpty()) {
            z = false;
        } else {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                BigInteger bigInteger = ((cod) it.next()).j;
                if (bigInteger != null && bigInteger.compareTo(BigInteger.ZERO) > 0) {
                    break;
                }
            }
            z = false;
        }
        if ((zB || z) && s16Var.invoke() != aneVar) {
            if (this.b) {
                k40Var2.f();
            } else {
                k40Var.f();
            }
        }
    }

    public final void c() {
        this.e.e();
        re4 re4Var = this.f;
        if (!re4Var.b && re4Var.a) {
            ((fje) ((eje) re4Var.c)).getClass();
            re4Var.h = Long.valueOf(SystemClock.elapsedRealtime());
            re4Var.g = "server_change_topology";
        }
    }

    public final void d() {
        re4 re4Var = this.f;
        if (re4Var.b) {
            return;
        }
        ((fje) ((eje) re4Var.c)).getClass();
        re4Var.h = Long.valueOf(SystemClock.elapsedRealtime());
        re4Var.g = "server_join_server";
    }
}
