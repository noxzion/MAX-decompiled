package defpackage;

import java.util.HashMap;
import java.util.Random;

/* loaded from: classes.dex */
public final class y94 {
    public static final d93 h = new d93(2);
    public static final Random i = new Random();
    public d88 d;
    public String f;
    public final tje a = new tje();
    public final qje b = new qje();
    public final HashMap c = new HashMap();
    public vje e = vje.a;
    public long g = -1;

    public final void a(x94 x94Var) {
        long j = x94Var.c;
        if (j != -1) {
            this.g = j;
        }
        this.f = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0097 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.x94 b(int r16, defpackage.se8 r17) {
        /*
            r15 = this;
            r0 = r15
            r1 = r16
            r2 = r17
            java.util.HashMap r3 = r0.c
            java.util.Collection r4 = r3.values()
            java.util.Iterator r4 = r4.iterator()
            r5 = 0
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L15:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto L9b
            java.lang.Object r8 = r4.next()
            x94 r8 = (defpackage.x94) r8
            long r9 = r8.c
            r11 = -1
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 != 0) goto L51
            int r9 = r8.b
            if (r1 != r9) goto L51
            if (r2 == 0) goto L51
            y94 r9 = r8.g
            java.util.HashMap r10 = r9.c
            java.lang.String r13 = r9.f
            java.lang.Object r10 = r10.get(r13)
            x94 r10 = (defpackage.x94) r10
            if (r10 == 0) goto L44
            long r13 = r10.c
            int r10 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r10 == 0) goto L44
            goto L49
        L44:
            long r9 = r9.g
            r13 = 1
            long r13 = r13 + r9
        L49:
            long r9 = r2.d
            int r13 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r13 < 0) goto L51
            r8.c = r9
        L51:
            se8 r9 = r8.d
            if (r2 != 0) goto L5a
            int r10 = r8.b
            if (r1 != r10) goto L15
            goto L7d
        L5a:
            long r13 = r2.d
            if (r9 != 0) goto L6b
            boolean r10 = r17.b()
            if (r10 != 0) goto L15
            long r11 = r8.c
            int r10 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r10 != 0) goto L15
            goto L7d
        L6b:
            long r10 = r9.d
            int r10 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r10 != 0) goto L15
            int r10 = r2.b
            int r11 = r9.b
            if (r10 != r11) goto L15
            int r10 = r2.c
            int r11 = r9.c
            if (r10 != r11) goto L15
        L7d:
            long r10 = r8.c
            r12 = -1
            int r12 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r12 == 0) goto L97
            int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r12 >= 0) goto L8a
            goto L97
        L8a:
            if (r12 != 0) goto L15
            int r10 = defpackage.oze.a
            se8 r10 = r5.d
            if (r10 == 0) goto L15
            if (r9 == 0) goto L15
            r5 = r8
            goto L15
        L97:
            r5 = r8
            r6 = r10
            goto L15
        L9b:
            if (r5 != 0) goto Lad
            d93 r4 = defpackage.y94.h
            java.lang.Object r4 = r4.get()
            java.lang.String r4 = (java.lang.String) r4
            x94 r5 = new x94
            r5.<init>(r15, r4, r1, r2)
            r3.put(r4, r5)
        Lad:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y94.b(int, se8):x94");
    }

    public final synchronized String c(vje vjeVar, se8 se8Var) {
        return b(vjeVar.h(se8Var.a, this.b).c, se8Var).a;
    }

    public final void d(gd gdVar) {
        se8 se8Var;
        boolean zQ = gdVar.b.q();
        HashMap map = this.c;
        if (zQ) {
            String str = this.f;
            if (str != null) {
                x94 x94Var = (x94) map.get(str);
                x94Var.getClass();
                a(x94Var);
                return;
            }
            return;
        }
        x94 x94Var2 = (x94) map.get(this.f);
        int i2 = gdVar.c;
        se8 se8Var2 = gdVar.d;
        this.f = b(i2, se8Var2).a;
        e(gdVar);
        if (se8Var2 == null || !se8Var2.b()) {
            return;
        }
        long j = se8Var2.d;
        if (x94Var2 != null && x94Var2.c == j && (se8Var = x94Var2.d) != null && se8Var.b == se8Var2.b && se8Var.c == se8Var2.c) {
            return;
        }
        b(i2, new se8(j, se8Var2.a));
        this.d.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0010, B:9:0x0014, B:11:0x0024, B:20:0x0036, B:22:0x0042, B:24:0x0048, B:14:0x002b, B:30:0x0053, B:32:0x005f, B:33:0x0063, B:35:0x0068, B:37:0x006e, B:39:0x0085, B:40:0x00b3, B:42:0x00b7, B:43:0x00be, B:45:0x00c8, B:47:0x00cc, B:49:0x00d9, B:52:0x00e0), top: B:57:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void e(defpackage.gd r10) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y94.e(gd):void");
    }
}
