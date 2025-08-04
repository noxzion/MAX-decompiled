package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final class mr9 {
    public static final /* synthetic */ int e = 0;
    public final pae a;
    public final t97 b;
    public final t97 c;
    public final t97 d;

    public mr9(t97 t97Var, t97 t97Var2, t97 t97Var3, pae paeVar) {
        this.a = paeVar;
        this.b = t97Var;
        this.c = t97Var2;
        this.d = t97Var3;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(defpackage.mr9 r4, java.util.List r5, kotlin.coroutines.Continuation r6) {
        /*
            r4.getClass()
            boolean r0 = r6 instanceof defpackage.er9
            if (r0 == 0) goto L16
            r0 = r6
            er9 r0 = (defpackage.er9) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.Y = r1
            goto L1b
        L16:
            er9 r0 = new er9
            r0.<init>(r4, r6)
        L1b:
            java.lang.Object r6 = r0.o
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            defpackage.wx3.H(r6)     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2c
            goto L4a
        L2a:
            r4 = move-exception
            goto L4c
        L2c:
            r4 = move-exception
            goto L57
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            defpackage.wx3.H(r6)
            t97 r4 = r4.b     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2c
            java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2c
            na5 r4 = (defpackage.na5) r4     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2c
            r0.Y = r3     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2c
            java.lang.Object r6 = r4.b(r5, r0)     // Catch: java.lang.Throwable -> L2a java.util.concurrent.CancellationException -> L2c
            if (r6 != r1) goto L4a
            goto L56
        L4a:
            r1 = r6
            goto L56
        L4c:
            java.lang.String r5 = "mr9"
            java.lang.String r6 = "getAnalyticsEntries: failed"
            defpackage.udd.o(r5, r6, r4)
            hw4 r4 = defpackage.hw4.a
            r1 = r4
        L56:
            return r1
        L57:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr9.a(mr9, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(defpackage.mr9 r7, long r8, long r10, kotlin.coroutines.Continuation r12) {
        /*
            r7.getClass()
            boolean r0 = r12 instanceof defpackage.fr9
            if (r0 == 0) goto L17
            r0 = r12
            fr9 r0 = (defpackage.fr9) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L17
            int r1 = r1 - r2
            r0.w0 = r1
        L15:
            r6 = r0
            goto L1d
        L17:
            fr9 r0 = new fr9
            r0.<init>(r7, r12)
            goto L15
        L1d:
            java.lang.Object r12 = r6.Y
            pu3 r0 = defpackage.pu3.a
            int r1 = r6.w0
            r2 = 1
            if (r1 == 0) goto L3c
            if (r1 != r2) goto L34
            long r10 = r6.X
            long r8 = r6.o
            defpackage.wx3.H(r12)     // Catch: java.lang.Throwable -> L30 java.util.concurrent.CancellationException -> L32
            goto L57
        L30:
            r7 = move-exception
            goto L59
        L32:
            r7 = move-exception
            goto L6f
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            defpackage.wx3.H(r12)
            t97 r7 = r7.d     // Catch: java.lang.Throwable -> L30 java.util.concurrent.CancellationException -> L32
            java.lang.Object r7 = r7.getValue()     // Catch: java.lang.Throwable -> L30 java.util.concurrent.CancellationException -> L32
            r1 = r7
            ur9 r1 = (defpackage.ur9) r1     // Catch: java.lang.Throwable -> L30 java.util.concurrent.CancellationException -> L32
            r6.o = r8     // Catch: java.lang.Throwable -> L30 java.util.concurrent.CancellationException -> L32
            r6.X = r10     // Catch: java.lang.Throwable -> L30 java.util.concurrent.CancellationException -> L32
            r6.w0 = r2     // Catch: java.lang.Throwable -> L30 java.util.concurrent.CancellationException -> L32
            r2 = r8
            r4 = r10
            java.lang.Object r12 = r1.b(r2, r4, r6)     // Catch: java.lang.Throwable -> L30 java.util.concurrent.CancellationException -> L32
            if (r12 != r0) goto L57
            goto L6e
        L57:
            r0 = r12
            goto L6e
        L59:
            java.lang.String r12 = "getProcessedMessage: failed for chatServerId="
            java.lang.String r0 = ", messageId="
            java.lang.StringBuilder r8 = defpackage.hr1.k(r8, r12, r0)
            java.lang.String r9 = " "
            java.lang.String r8 = defpackage.wn6.k(r8, r10, r9)
            java.lang.String r9 = "mr9"
            defpackage.udd.o(r9, r8, r7)
            r7 = 0
            r0 = r7
        L6e:
            return r0
        L6f:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr9.b(mr9, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object c(mr9 mr9Var, List list, List list2, boolean z, Continuation continuation) {
        Object objH;
        Object next;
        mr9Var.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            oa5 oa5Var = (oa5) it.next();
            Iterator it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                qr9 qr9Var = (qr9) next;
                if (qr9Var.a == oa5Var.b && qr9Var.b == oa5Var.c) {
                    break;
                }
            }
            qr9 qr9Var2 = (qr9) next;
            if (qr9Var2 != null) {
                boolean z2 = qr9Var2 instanceof pr9;
                long j = qr9Var2.a;
                long j2 = qr9Var2.b;
                if (z2) {
                    StringBuilder sbK = hr1.k(j2, "onMessagesProcessed: show, messageId=", ", chatId=");
                    sbK.append(j);
                    udd.q("mr9", sbK.toString());
                    boolean z3 = ((pr9) qr9Var2).d;
                    nr9 nr9VarE = mr9Var.e();
                    nr9VarE.getClass();
                    String str = oa5Var.k;
                    try {
                        if (str.length() != 0) {
                            yr yrVar = new yr(0);
                            nr9.a(yrVar, oa5Var);
                            yrVar.put("p_op", "show");
                            nr9VarE.b().b(str, yrVar);
                        }
                    } catch (Exception e2) {
                        udd.s(nr9.d, "onNotificationShow: failed", e2);
                        ((r4a) nr9VarE.c()).c(new HandledException("failed to log notification show", e2), true);
                    }
                    arrayList.add(oa5.a(oa5Var));
                } else {
                    if (!(qr9Var2 instanceof or9)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    StringBuilder sbK2 = hr1.k(j2, "onMessagesProcessed: drop, messageId=", ", chatId=");
                    sbK2.append(j);
                    sbK2.append(", reason=");
                    ep4 ep4Var = ((or9) qr9Var2).d;
                    sbK2.append(ep4Var);
                    udd.q("mr9", sbK2.toString());
                    nr9 nr9VarE2 = mr9Var.e();
                    nr9VarE2.getClass();
                    String str2 = oa5Var.k;
                    try {
                        if (str2.length() != 0) {
                            HashMap map = new HashMap();
                            nr9.a(map, oa5Var);
                            map.put("p_op", "drop");
                            map.put("p_dr", ep4Var.a);
                            nr9VarE2.b().b(str2, map);
                        }
                    } catch (Exception e3) {
                        udd.s(nr9.d, "onNotificationShow: failed", e3);
                        ((r4a) nr9VarE2.c()).c(new HandledException("failed to log notification drop", e3), true);
                    }
                    arrayList.add(oa5.a(oa5Var));
                }
            }
        }
        boolean z4 = !arrayList.isEmpty();
        jue jueVar = jue.a;
        return (z4 && (objH = mr9Var.h(arrayList, continuation)) == pu3.a) ? objH : jueVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object d(defpackage.mr9 r4, java.util.ArrayList r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof defpackage.lr9
            if (r0 == 0) goto L13
            r0 = r6
            lr9 r0 = (defpackage.lr9) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            lr9 r0 = new lr9
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.o
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            defpackage.wx3.H(r6)     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            goto L59
        L27:
            r4 = move-exception
            goto L52
        L29:
            r4 = move-exception
            goto L5c
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            defpackage.wx3.H(r6)
            t97 r4 = r4.d     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            ur9 r4 = (defpackage.ur9) r4     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            r0.Y = r3     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            r4.getClass()     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            tr9 r6 = new tr9     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            r2 = 0
            r6.<init>(r4, r5, r2)     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            aec r4 = r4.a     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            java.lang.Object r4 = defpackage.r1g.h(r4, r6, r0)     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            if (r4 != r1) goto L59
            goto L5b
        L52:
            java.lang.String r5 = "mr9"
            java.lang.String r6 = "storeMessagesProcessed: failed "
            defpackage.udd.o(r5, r6, r4)
        L59:
            jue r1 = defpackage.jue.a
        L5b:
            return r1
        L5c:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr9.d(mr9, java.util.ArrayList, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final nr9 e() {
        return (nr9) this.c.getValue();
    }

    public final Object f(cb5 cb5Var, oa5 oa5Var, fjb fjbVar) throws Throwable {
        Object objU = xs7.U(((n3a) this.a).b(), new gr9(oa5Var, this, cb5Var, null), fjbVar);
        return objU == pu3.a ? objU : jue.a;
    }

    public final Object g(long j, long j2, Continuation continuation) throws Throwable {
        Object objU = xs7.U(((n3a) this.a).b(), new ir9(this, j, j2, null), continuation);
        return objU == pu3.a ? objU : jue.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(java.util.List r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.jr9
            if (r0 == 0) goto L13
            r0 = r6
            jr9 r0 = (defpackage.jr9) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Y = r1
            goto L18
        L13:
            jr9 r0 = new jr9
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.o
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Y
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            defpackage.wx3.H(r6)     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            goto L5a
        L27:
            r4 = move-exception
            goto L53
        L29:
            r4 = move-exception
            goto L5d
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            defpackage.wx3.H(r6)
            t97 r4 = r4.b     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            na5 r4 = (defpackage.na5) r4     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            r0.Y = r3     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            r4.getClass()     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            uh r6 = new uh     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            r2 = 8
            r6.<init>(r4, r2, r5)     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            aec r4 = r4.a     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            java.lang.Object r4 = defpackage.r1g.h(r4, r6, r0)     // Catch: java.lang.Throwable -> L27 java.util.concurrent.CancellationException -> L29
            if (r4 != r1) goto L5a
            return r1
        L53:
            java.lang.String r5 = "mr9"
            java.lang.String r6 = "putAnalyticsEntries: failed"
            defpackage.udd.o(r5, r6, r4)
        L5a:
            jue r4 = defpackage.jue.a
            return r4
        L5d:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mr9.h(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
