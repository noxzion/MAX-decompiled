package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import one.me.messages.list.loader.MessageModel;

/* loaded from: classes2.dex */
public final class d3a {
    public final String a = d3a.class.getName();
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;

    public d3a(r7e r7eVar, r7e r7eVar2, t97 t97Var, t97 t97Var2) {
        this.b = r7eVar;
        this.c = r7eVar2;
        this.d = t97Var;
        this.e = t97Var2;
    }

    public static boolean d(wt7 wt7Var, MessageModel messageModel, o1b o1bVar) {
        if (messageModel.H0 == bp8.w0) {
            return true;
        }
        wy wyVar = messageModel.y0;
        if (wyVar.c || wyVar.b) {
            return true;
        }
        CharSequence charSequenceB = o1bVar.b(wt7Var.a);
        return (charSequenceB == null || charSequenceB.length() == 0) ^ true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(defpackage.xt7 r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.a3a
            if (r0 == 0) goto L13
            r0 = r6
            a3a r0 = (defpackage.a3a) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            a3a r0 = new a3a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            wt7 r4 = r0.o
            defpackage.wx3.H(r6)
            goto L65
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            defpackage.wx3.H(r6)
            wt7 r5 = (defpackage.wt7) r5
            one.me.messages.list.loader.MessageModel r6 = r5.b()
            er8 r6 = r6.K0
            er8 r2 = defpackage.er8.d
            boolean r6 = defpackage.hhd.f(r6, r2)
            if (r6 != 0) goto L4b
            one.me.messages.list.loader.MessageModel r4 = r5.b()
            er8 r4 = r4.K0
            return r4
        L4b:
            t97 r4 = r4.e
            java.lang.Object r4 = r4.getValue()
            ap3 r4 = (defpackage.ap3) r4
            one.me.messages.list.loader.MessageModel r6 = r5.b()
            r0.o = r5
            r0.Z = r3
            long r2 = r6.F0
            java.lang.Comparable r6 = r4.b(r2, r0)
            if (r6 != r1) goto L64
            return r1
        L64:
            r4 = r5
        L65:
            tf3 r6 = (defpackage.tf3) r6
            one.me.messages.list.loader.MessageModel r4 = r4.b()
            r5 = 0
            if (r6 == 0) goto L73
            java.lang.CharSequence r0 = r6.m()
            goto L74
        L73:
            r0 = r5
        L74:
            if (r6 == 0) goto L7c
            fj0 r5 = defpackage.fj0.b
            java.lang.String r5 = r6.p(r5)
        L7c:
            er8 r6 = new er8
            long r1 = r4.F0
            r6.<init>(r1, r0, r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d3a.a(xt7, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(defpackage.wt7 r7, int r8, int r9, int r10, kotlin.coroutines.Continuation r11) {
        /*
            r6 = this;
            boolean r0 = r11 instanceof defpackage.b3a
            if (r0 == 0) goto L13
            r0 = r11
            b3a r0 = (defpackage.b3a) r0
            int r1 = r0.x0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x0 = r1
            goto L18
        L13:
            b3a r0 = new b3a
            r0.<init>(r6, r11)
        L18:
            java.lang.Object r11 = r0.Z
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.x0
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            int r10 = r0.Y
            xt7 r7 = r0.X
            d3a r6 = r0.o
            defpackage.wx3.H(r11)
            goto L9c
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            defpackage.wx3.H(r11)
            i22 r11 = r7.a
            boolean r11 = r11.J()
            r2 = 0
            if (r11 == 0) goto L43
            goto Lc4
        L43:
            i22 r11 = r7.a
            boolean r4 = r11.G()
            if (r4 == 0) goto L67
            boolean r4 = defpackage.ht8.d(r9)
            if (r4 != 0) goto L67
            boolean r7 = r11.U()
            t97 r6 = r6.b
            java.lang.Object r6 = r6.getValue()
            wxc r6 = (defpackage.wxc) r6
            java.lang.String r8 = r11.p()
            r9 = 4
            android.text.Layout r2 = defpackage.wxc.b(r6, r8, r7, r9)
            goto Lc4
        L67:
            boolean r11 = defpackage.ir0.b(r8)
            if (r11 == 0) goto Lc4
            boolean r11 = defpackage.ir0.c(r8)
            if (r11 != 0) goto L79
            boolean r8 = defpackage.ir0.a(r8)
            if (r8 == 0) goto Lc4
        L79:
            boolean r8 = defpackage.ht8.d(r9)
            if (r8 != 0) goto Lc4
            t97 r8 = r6.e
            java.lang.Object r8 = r8.getValue()
            ap3 r8 = (defpackage.ap3) r8
            one.me.messages.list.loader.MessageModel r9 = r7.b()
            r0.o = r6
            r0.X = r7
            r0.Y = r10
            r0.x0 = r3
            long r4 = r9.F0
            java.lang.Comparable r11 = r8.b(r4, r0)
            if (r11 != r1) goto L9c
            return r1
        L9c:
            tf3 r11 = (defpackage.tf3) r11
            r8 = 0
            if (r11 == 0) goto La8
            boolean r9 = r11.u()
            if (r9 != r3) goto La8
            goto La9
        La8:
            r3 = r8
        La9:
            t97 r6 = r6.b
            java.lang.Object r6 = r6.getValue()
            wxc r6 = (defpackage.wxc) r6
            wt7 r7 = (defpackage.wt7) r7
            o1b r7 = r7.b
            w6a r8 = r7.a
            int r8 = r8.g()
            r7.c(r8)
            java.lang.CharSequence r7 = r7.h
            android.text.Layout r2 = r6.a(r10, r7, r3)
        Lc4:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d3a.b(wt7, int, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean c(wt7 wt7Var, MessageModel messageModel, MessageModel messageModel2) {
        if (messageModel2 == null || messageModel2.C0 != null) {
            return false;
        }
        long j = messageModel.c;
        long j2 = messageModel2.c;
        if ((j < 0 && j2 > 0) || (j > 0 && j2 < 0)) {
            return false;
        }
        ConcurrentHashMap concurrentHashMap = ((n1b) this.d.getValue()).c;
        long j3 = messageModel2.a;
        o1b o1bVar = (o1b) concurrentHashMap.get(Long.valueOf(j3));
        if (o1bVar == null) {
            udd.T(this.a, us8.j(j3, "PreProcessedData for message=MessageModel(", ") is null"), new Object[0]);
            return false;
        }
        o1b o1bVar2 = wt7Var.b;
        o1bVar2.d();
        l04 l04Var = o1bVar2.n;
        o1bVar.d();
        return ((xs7.C(l04Var, o1bVar.n) ^ true) || messageModel.F0 != messageModel2.F0 || d(wt7Var, messageModel, wt7Var.b) || d(wt7Var, messageModel2, o1bVar)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x036b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03b6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x019a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(final defpackage.wt7 r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 957
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d3a.e(wt7, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
