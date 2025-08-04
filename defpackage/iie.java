package defpackage;

import java.lang.Thread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class iie implements zqd {
    public final /* synthetic */ kie a;

    public iie(kie kieVar) {
        this.a = kieVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0059 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0069 -> B:13:0x002d). Please report as a decompilation issue!!! */
    @Override // defpackage.pj5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(defpackage.rj5 r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.hie
            if (r0 == 0) goto L13
            r0 = r10
            hie r0 = (defpackage.hie) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w0 = r1
            goto L18
        L13:
            hie r0 = new hie
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.Y
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.w0
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            rj5 r8 = r0.X
            iie r9 = r0.o
            defpackage.wx3.H(r10)
        L2d:
            r7 = r9
            r9 = r8
            r8 = r7
            goto L44
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L39:
            rj5 r8 = r0.X
            iie r9 = r0.o
            defpackage.wx3.H(r10)
            goto L5d
        L41:
            defpackage.wx3.H(r10)
        L44:
            hu3 r10 = r0.b
            defpackage.lp.m(r10)
            java.util.List r10 = r8.getValue()
            r0.o = r8
            r0.X = r9
            r0.w0 = r4
            java.lang.Object r10 = r9.a(r10, r0)
            if (r10 != r1) goto L5a
            return r1
        L5a:
            r7 = r9
            r9 = r8
            r8 = r7
        L5d:
            r0.o = r9
            r0.X = r8
            r0.w0 = r3
            r5 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r10 = defpackage.ek8.q(r5, r0)
            if (r10 != r1) goto L2d
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iie.c(rj5, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.zqd
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final List getValue() {
        int iIntValue;
        kie kieVar = this.a;
        kieVar.getClass();
        ArrayList arrayListC = p23.C(new z14(kieVar.a, new hge(mtb.oneme_settings_dump_threads), phc.s, null, w14.f, 8));
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        Map mapN = z3d.n(allStackTraces);
        Iterator it = gie.a.iterator();
        while (true) {
            u1 u1Var = (u1) it;
            iIntValue = 0;
            if (!u1Var.hasNext()) {
                break;
            }
            Thread.State state = (Thread.State) u1Var.next();
            long jLongValue = ((Long) kieVar.e.computeIfAbsent(state, new di(19, new u1c(21)))).longValue();
            int i = mtb.oneme_settings_thread_state_count;
            String strName = state.name();
            Integer num = (Integer) mapN.get(state);
            if (num != null) {
                iIntValue = num.intValue();
            }
            arrayListC.add(new z14(jLongValue, new jge(i, cs.g0(new Object[]{strName, Integer.valueOf(iIntValue)})), phc.b1, null, null, 24));
        }
        int i2 = mtb.oneme_settings_thread_state_count;
        Iterator it2 = mapN.values().iterator();
        int iIntValue2 = 0;
        while (it2.hasNext()) {
            iIntValue2 += ((Number) it2.next()).intValue();
        }
        arrayListC.add(new z14(kieVar.b, new jge(i2, cs.g0(new Object[]{"Total", Integer.valueOf(iIntValue2)})), phc.b1, null, null, 24));
        if (!allStackTraces.isEmpty()) {
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it3 = allStackTraces.entrySet().iterator();
            int i3 = 0;
            while (it3.hasNext()) {
                if (p0e.Q(it3.next().getKey().getName(), "tracer-", false)) {
                    i3++;
                }
            }
            iIntValue = i3;
        }
        arrayListC.add(new z14(kieVar.c, new jge(mtb.oneme_settings_thread_tracer, cs.g0(new Object[]{Integer.valueOf(iIntValue)})), phc.U0, null, null, 24));
        arrayListC.add(new z14(kieVar.d, new jge(mtb.oneme_settings_thread_viewer_state, cs.g0(new Object[]{Integer.valueOf(iIntValue)})), phc.U1, null, null, 24));
        return arrayListC;
    }
}
