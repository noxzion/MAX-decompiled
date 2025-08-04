package defpackage;

import java.util.Collections;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class hc5 {
    public final String a = hc5.class.getName();
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final t97 f;

    public hc5(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5) {
        this.b = t97Var;
        this.c = t97Var2;
        this.d = t97Var3;
        this.e = t97Var4;
        this.f = t97Var5;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(long r14, long r16, java.lang.String r18, java.lang.String r19, java.lang.String r20, int r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc5.a(long, long, java.lang.String, java.lang.String, java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object b(long j, long j2, long j3, String str, Continuation continuation) {
        jue jueVar = jue.a;
        pu3 pu3Var = pu3.a;
        String str2 = this.a;
        if (j3 != 0) {
            udd.q(str2, "File attach click. Start process cancel download");
            Object objA = ((nve) this.e.getValue()).a(j, j2, str, g10.b, continuation);
            return objA == pu3Var ? objA : jueVar;
        }
        udd.q(str2, "File attach click. Start process delete message");
        ap8 ap8Var = (ap8) this.f.getValue();
        ap8Var.getClass();
        Object objA2 = ap8Var.a(true, Collections.singletonList(new Long(j2)), continuation);
        if (objA2 != pu3Var) {
            objA2 = jueVar;
        }
        return objA2 == pu3Var ? objA2 : jueVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(long r17, long r19, long r21, java.lang.String r23, java.lang.String r24, kotlin.coroutines.Continuation r25) {
        /*
            r16 = this;
            r0 = r16
            r1 = r25
            boolean r2 = r1 instanceof defpackage.gc5
            if (r2 == 0) goto L18
            r2 = r1
            gc5 r2 = (defpackage.gc5) r2
            int r3 = r2.z0
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L18
            int r3 = r3 - r4
            r2.z0 = r3
        L16:
            r10 = r2
            goto L1e
        L18:
            gc5 r2 = new gc5
            r2.<init>(r0, r1)
            goto L16
        L1e:
            java.lang.Object r1 = r10.x0
            pu3 r2 = defpackage.pu3.a
            int r3 = r10.z0
            r4 = 1
            if (r3 == 0) goto L42
            if (r3 != r4) goto L3a
            long r2 = r10.w0
            long r4 = r10.Z
            java.lang.String r0 = r10.Y
            java.lang.String r6 = r10.X
            hc5 r7 = r10.o
            defpackage.wx3.H(r1)
            r11 = r0
            r14 = r2
            r12 = r4
            goto L7a
        L3a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L42:
            defpackage.wx3.H(r1)
            java.lang.String r1 = "File attach click. Start process download"
            java.lang.String r3 = r0.a
            defpackage.udd.q(r3, r1)
            t97 r1 = r0.e
            java.lang.Object r1 = r1.getValue()
            r3 = r1
            nve r3 = (defpackage.nve) r3
            g10 r9 = defpackage.g10.X
            r10.o = r0
            r1 = r23
            r10.X = r1
            r11 = r24
            r10.Y = r11
            r12 = r19
            r10.Z = r12
            r14 = r21
            r10.w0 = r14
            r10.z0 = r4
            r4 = r17
            r6 = r19
            r8 = r23
            java.lang.Object r3 = r3.a(r4, r6, r8, r9, r10)
            if (r3 != r2) goto L78
            return r2
        L78:
            r7 = r0
            r6 = r1
        L7a:
            t97 r0 = r7.b
            java.lang.Object r0 = r0.getValue()
            pk r0 = (defpackage.pk) r0
            gy9 r0 = (defpackage.gy9) r0
            r16 = r0
            r17 = r11
            r18 = r6
            r19 = r14
            r21 = r12
            r16.x(r17, r18, r19, r21)
            jue r0 = defpackage.jue.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hc5.c(long, long, long, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
