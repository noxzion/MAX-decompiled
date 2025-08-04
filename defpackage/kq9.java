package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class kq9 implements pp7 {
    public static final /* synthetic */ int Z = 0;
    public final t97 X;
    public final ContextScope Y;
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 o;

    public kq9(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, pae paeVar, ku3 ku3Var) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.o = t97Var4;
        this.X = t97Var5;
        this.Y = n1g.a(((n3a) paeVar).b().limitedParallelism(1, "notifs-readmarks").plus(ku3Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(defpackage.kq9 r11, defpackage.i22 r12, long r13, kotlin.coroutines.Continuation r15) {
        /*
            r11.getClass()
            boolean r0 = r15 instanceof defpackage.fq9
            if (r0 == 0) goto L16
            r0 = r15
            fq9 r0 = (defpackage.fq9) r0
            int r1 = r0.y0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.y0 = r1
            goto L1b
        L16:
            fq9 r0 = new fq9
            r0.<init>(r11, r15)
        L1b:
            java.lang.Object r15 = r0.w0
            pu3 r8 = defpackage.pu3.a
            int r1 = r0.y0
            r9 = 2
            r10 = 1
            if (r1 == 0) goto L43
            if (r1 == r10) goto L37
            if (r1 != r9) goto L2f
            boolean r11 = r0.Z
            defpackage.wx3.H(r15)
            goto L88
        L2f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L37:
            long r13 = r0.Y
            i22 r12 = r0.X
            kq9 r11 = r0.o
            defpackage.wx3.H(r15)
        L40:
            r1 = r11
            r4 = r13
            goto L6d
        L43:
            defpackage.wx3.H(r15)
            t97 r15 = r11.c
            java.lang.Object r15 = r15.getValue()
            f03 r15 = (defpackage.f03) r15
            lqc r15 = (defpackage.lqc) r15
            long r5 = r15.s()
            r1 = -1
            int r15 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r15 == 0) goto L99
            r0.o = r11
            r0.X = r12
            r0.Y = r13
            r0.y0 = r10
            r1 = r11
            r2 = r12
            r3 = r13
            r7 = r0
            java.lang.Object r15 = r1.d(r2, r3, r5, r7)
            if (r15 != r8) goto L40
            goto L98
        L6d:
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r11 = r15.booleanValue()
            o62 r12 = r12.b
            long r2 = r12.a
            r12 = 0
            r0.o = r12
            r0.X = r12
            r0.Z = r11
            r0.y0 = r9
            r6 = r0
            java.lang.Object r15 = r1.c(r2, r4, r6)
            if (r15 != r8) goto L88
            goto L98
        L88:
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r12 = r15.booleanValue()
            if (r12 != 0) goto L94
            if (r11 == 0) goto L93
            goto L94
        L93:
            r10 = 0
        L94:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r10)
        L98:
            return r8
        L99:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "logged out"
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kq9.b(kq9, i22, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.pp7
    public final void a() {
        lp.e(this.Y.getCoroutineContext(), new CancellationException("logout"));
    }

    public final Object c(long j, long j2, Continuation continuation) {
        dq9 dq9Var = (dq9) this.a.getValue();
        jp9 jp9Var = new jp9(j, j2);
        dq9Var.getClass();
        return a24.m0(dq9Var.a, new ek1(dq9Var, jp9Var), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(defpackage.i22 r20, final long r21, final long r23, kotlin.coroutines.Continuation r25) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r8 = r21
            r2 = r25
            boolean r3 = r2 instanceof defpackage.gq9
            if (r3 == 0) goto L1c
            r3 = r2
            gq9 r3 = (defpackage.gq9) r3
            int r4 = r3.w0
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L1c
            int r4 = r4 - r5
            r3.w0 = r4
        L1a:
            r12 = r3
            goto L22
        L1c:
            gq9 r3 = new gq9
            r3.<init>(r0, r2)
            goto L1a
        L22:
            java.lang.Object r2 = r12.Y
            pu3 r13 = defpackage.pu3.a
            int r3 = r12.w0
            r14 = 1
            if (r3 == 0) goto L40
            if (r3 != r14) goto L38
            long r0 = r12.X
            i22 r3 = r12.o
            defpackage.wx3.H(r2)
            r17 = r0
            r1 = r3
            goto La1
        L38:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L40:
            defpackage.wx3.H(r2)
            long r10 = r20.m()
            int r2 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r2 < 0) goto L4e
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L4e:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "changeSelfReadMarkInChatsCache: chatId="
            r2.<init>(r3)
            long r3 = r1.a
            r2.append(r3)
            java.lang.String r3 = ", mark="
            r2.append(r3)
            r2.append(r8)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "kq9"
            defpackage.udd.q(r3, r2)
            t97 r0 = r0.b
            java.lang.Object r0 = r0.getValue()
            bv2 r0 = (defpackage.bv2) r0
            r12.o = r1
            r12.X = r10
            r12.w0 = r14
            av2 r2 = defpackage.bv2.m
            r3 = r0
            aw2 r3 = (defpackage.aw2) r3
            r3.getClass()
            lv2 r0 = new lv2
            r15 = -1
            r16 = 0
            long r4 = r1.a
            r2 = r0
            r6 = r23
            r8 = r21
            r17 = r10
            r10 = r15
            r11 = r16
            r2.<init>()
            java.lang.Object r0 = defpackage.udd.M(r0, r12)
            if (r0 != r13) goto L9c
            goto L9e
        L9c:
            jue r0 = defpackage.jue.a
        L9e:
            if (r0 != r13) goto La1
            return r13
        La1:
            long r0 = r1.m()
            int r0 = (r17 > r0 ? 1 : (r17 == r0 ? 0 : -1))
            if (r0 == 0) goto Laa
            goto Lab
        Laa:
            r14 = 0
        Lab:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r14)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kq9.d(i22, long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void e(long j, long j2) {
        StringBuilder sbK = hr1.k(j, "onSelfReadMarkChanged: chatId=", ", mark=");
        sbK.append(j2);
        udd.q("kq9", sbK.toString());
        xs7.E(this.Y, null, null, new iq9(this, j, j2, null), 3);
    }

    public final void f(long j, long j2) {
        StringBuilder sbK = hr1.k(j, "onSelfReadMarkChangedByServerId: chatServerId=", ", mark=");
        sbK.append(j2);
        udd.q("kq9", sbK.toString());
        xs7.E(this.Y, null, null, new jq9(this, j, j2, null), 3);
    }
}
