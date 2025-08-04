package defpackage;

import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class o2b implements pp7 {
    public final qod X;
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final ConcurrentHashMap o = new ConcurrentHashMap();

    public o2b(t97 t97Var, t97 t97Var2, r7e r7eVar, pae paeVar, g15 g15Var) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = r7eVar;
        this.X = xs7.E(n1g.a(((n3a) paeVar).a().limitedParallelism(1, "presences").plus(new qj(g15Var))), null, null, new n2b(this, null), 3);
    }

    @Override // defpackage.pp7
    public final void a() {
        this.X.cancel((CancellationException) null);
    }

    public final l2b b(long j) {
        mc9 mc9Var;
        l2b l2bVar;
        boolean zG = ((di3) this.b.getValue()).g(j);
        l2b l2bVar2 = l2b.c;
        return (!zG || (mc9Var = (mc9) this.o.get(Long.valueOf(j))) == null || (l2bVar = (l2b) mc9Var.getValue()) == null) ? l2bVar2 : l2bVar;
    }

    public final mc9 c(long j) {
        return (mc9) this.o.computeIfAbsent(Long.valueOf(j), new di(16, new qq9(19)));
    }

    public final yr d() {
        ConcurrentHashMap concurrentHashMap = this.o;
        yr yrVar = new yr(concurrentHashMap.size());
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            long jLongValue = ((Number) entry.getKey()).longValue();
            l2b l2bVar = (l2b) ((mc9) entry.getValue()).getValue();
            if (l2bVar != null) {
                yrVar.put(Long.valueOf(jLongValue), l2bVar);
            }
        }
        return yrVar;
    }

    public final boolean e(long j) {
        l2b l2bVar;
        if (!((di3) this.b.getValue()).g(j)) {
            return false;
        }
        mc9 mc9Var = (mc9) this.o.get(Long.valueOf(j));
        if (mc9Var == null || (l2bVar = (l2b) mc9Var.getValue()) == null) {
            l2bVar = l2b.c;
        }
        int i = l2bVar.a;
        return i == 40 || i == 10 || i == 20;
    }

    public final void f(long j, l2b l2bVar) {
        Object value;
        Object value2;
        l2b l2bVar2 = (l2b) c(j).getValue();
        if (l2bVar2 == null || l2bVar2.b <= l2bVar.b) {
            mc9 mc9VarC = c(j);
            do {
                value = mc9VarC.getValue();
            } while (!mc9VarC.b(value, l2bVar));
        } else {
            mc9 mc9VarC2 = c(j);
            do {
                value2 = mc9VarC2.getValue();
            } while (!mc9VarC2.b(value2, new l2b(l2bVar.a, l2bVar2.b)));
        }
        if (((di3) this.b.getValue()).e) {
            tf3 tf3VarI = ((di3) this.b.getValue()).i(j, false);
            if (tf3VarI == null) {
                udd.R("ContactController", null, "updatePresence failure! contact not found", Arrays.copyOf(new Object[0], 0));
            } else {
                tf3VarI.a.o = l2bVar;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(defpackage.zb9 r15) {
        /*
            r14 = this;
            uq7 r0 = new uq7
            int r1 = r15.d
            r0.<init>(r1)
            long[] r1 = r15.b
            long[] r15 = r15.a
            int r2 = r15.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L4e
            r3 = 0
            r4 = r3
        L12:
            r5 = r15[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L49
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L2c:
            if (r9 >= r7) goto L47
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L43
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            l2b r12 = r14.b(r10)
            r0.f(r10, r12)
        L43:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L2c
        L47:
            if (r7 != r8) goto L4e
        L49:
            if (r4 == r2) goto L4e
            int r4 = r4 + 1
            goto L12
        L4e:
            t97 r14 = r14.a
            java.lang.Object r14 = r14.getValue()
            a04 r14 = (defpackage.a04) r14
            hz3 r14 = (defpackage.hz3) r14
            ydc r14 = r14.d
            java.lang.Object r15 = r14.b
            bec r15 = (defpackage.bec) r15
            aec r15 = r15.m()
            ru.ok.tamtam.android.db.room.OneMeRoomDatabase r15 = (ru.ok.tamtam.android.db.room.OneMeRoomDatabase) r15
            sbc r1 = new sbc
            r2 = 1
            r1.<init>(r0, r2, r14)
            r15.q(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o2b.g(zb9):void");
    }
}
