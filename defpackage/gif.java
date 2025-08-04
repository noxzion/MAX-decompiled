package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class gif implements q57 {
    public static final List i = Collections.singletonList("unknown");
    public final r57 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final Set f;
    public final us0 g;
    public jff h;

    public gif(r57 r57Var, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        this.a = r57Var;
        this.b = t97Var;
        this.c = t97Var2;
        this.d = t97Var3;
        this.e = t97Var4;
        pz4 pz4Var = phf.y0;
        ArrayList arrayList = new ArrayList(q23.H(pz4Var, 10));
        u1 u1Var = new u1(0, pz4Var);
        while (u1Var.hasNext()) {
            arrayList.add(((phf) u1Var.next()).a);
        }
        this.f = o23.w0(arrayList);
        this.g = xs7.a(0, 0, 7);
    }

    public static final void e(gif gifVar, String str) {
        jff jffVar = gifVar.h;
        if (jffVar != null) {
            tif.a((tif) gifVar.b.getValue(), str, jffVar.a, jffVar.b, true, 0, null, null, 240);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.o57 f(java.lang.Throwable r7) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gif.f(java.lang.Throwable):o57");
    }

    @Override // defpackage.q57
    public final Object a(String str, String str2, Continuation continuation) {
        Object objJ;
        boolean zContains = this.f.contains(str);
        jue jueVar = jue.a;
        if (!zContains) {
            udd.s(gif.class.getName(), "Unknown method with name = " + str + " in JsDelegate: " + this, null);
            return jueVar;
        }
        kb5 kb5Var = (kb5) ((jb5) this.e.getValue());
        kb5Var.getClass();
        if (!kb5Var.m(PmsKey.f122webappbiometryenabled, false)) {
            udd.T(gif.class.getName(), "Processing is disable", new Object[0]);
            return jueVar;
        }
        phf phfVar = phf.o;
        boolean zF = hhd.f(str, "WebAppBiometryGetInfo");
        pu3 pu3Var = pu3.a;
        if (zF) {
            Object objI = i(str2, continuation);
            return objI == pu3Var ? objI : jueVar;
        }
        if (hhd.f(str, "WebAppBiometryRequestAccess")) {
            Object objK = k(str2, continuation);
            return objK == pu3Var ? objK : jueVar;
        }
        if (hhd.f(str, "WebAppBiometryUpdateToken")) {
            Object objL = l(str2, continuation);
            return objL == pu3Var ? objL : jueVar;
        }
        if (!hhd.f(str, "WebAppBiometryRequestAuth")) {
            return (hhd.f(str, "WebAppBiometryOpenSettings") && (objJ = j(str2, continuation)) == pu3Var) ? objJ : jueVar;
        }
        Object objH = h(str2, continuation);
        return objH == pu3Var ? objH : jueVar;
    }

    @Override // defpackage.q57
    public final us0 b() {
        return this.g;
    }

    @Override // defpackage.q57
    public final Set c() {
        return this.f;
    }

    @Override // defpackage.q57
    public final void d(jff jffVar) {
        this.h = jffVar;
    }

    public final m53 g() {
        return (m53) this.c.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(java.lang.String r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof defpackage.rhf
            if (r0 == 0) goto L13
            r0 = r11
            rhf r0 = (defpackage.rhf) r0
            int r1 = r0.y0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y0 = r1
            goto L18
        L13:
            rhf r0 = new rhf
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.w0
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.y0
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L4d
            if (r2 == r5) goto L41
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            defpackage.wx3.H(r11)
            goto Lb2
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            phf r9 = r0.Y
            qff r10 = r0.X
            gif r2 = r0.o
            defpackage.wx3.H(r11)
            goto L9c
        L41:
            em0 r9 = r0.Z
            phf r10 = r0.Y
            qff r2 = r0.X
            gif r5 = r0.o
            defpackage.wx3.H(r11)
            goto L83
        L4d:
            defpackage.wx3.H(r11)
            r57 r11 = defpackage.r57.d
            r11.getClass()
            pff r2 = defpackage.qff.Companion
            l77 r2 = r2.serializer()
            java.lang.Object r10 = r11.a(r2, r10)
            qff r10 = (defpackage.qff) r10
            phf r11 = defpackage.phf.Z
            em0 r2 = new em0
            java.lang.String r7 = r10.a
            java.lang.String r8 = r10.c
            r2.<init>(r7, r8)
            r0.o = r9
            r0.X = r10
            r0.Y = r11
            r0.Z = r2
            r0.y0 = r5
            us0 r5 = r9.g
            java.lang.Object r5 = r5.o(r2, r0)
            if (r5 != r1) goto L7f
            return r1
        L7f:
            r5 = r9
            r9 = r2
            r2 = r10
            r10 = r11
        L83:
            shf r11 = new shf
            r11.<init>(r2, r10, r5, r6)
            r0.o = r5
            r0.X = r2
            r0.Y = r10
            r0.Z = r6
            r0.y0 = r4
            java.lang.Object r11 = r9.c(r11, r0)
            if (r11 != r1) goto L99
            return r1
        L99:
            r9 = r10
            r10 = r2
            r2 = r5
        L9c:
            e57 r11 = (defpackage.e57) r11
            thf r4 = new thf
            r4.<init>(r10, r9, r2, r6)
            r0.o = r6
            r0.X = r6
            r0.Y = r6
            r0.y0 = r3
            java.lang.Object r9 = r11.d(r4, r0)
            if (r9 != r1) goto Lb2
            return r1
        Lb2:
            jue r9 = defpackage.jue.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gif.h(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00af A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i(java.lang.String r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.uhf
            if (r0 == 0) goto L13
            r0 = r10
            uhf r0 = (defpackage.uhf) r0
            int r1 = r0.y0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y0 = r1
            goto L18
        L13:
            uhf r0 = new uhf
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.w0
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.y0
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L4d
            if (r2 == r5) goto L41
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            defpackage.wx3.H(r10)
            goto Lb0
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            phf r8 = r0.Y
            lhf r9 = r0.X
            gif r2 = r0.o
            defpackage.wx3.H(r10)
            goto L9a
        L41:
            fm0 r8 = r0.Z
            phf r9 = r0.Y
            lhf r2 = r0.X
            gif r5 = r0.o
            defpackage.wx3.H(r10)
            goto L81
        L4d:
            defpackage.wx3.H(r10)
            r57 r10 = defpackage.r57.d
            r10.getClass()
            khf r2 = defpackage.lhf.Companion
            l77 r2 = r2.serializer()
            java.lang.Object r9 = r10.a(r2, r9)
            lhf r9 = (defpackage.lhf) r9
            phf r10 = defpackage.phf.o
            fm0 r2 = new fm0
            java.lang.String r7 = r9.a
            r2.<init>(r7)
            r0.o = r8
            r0.X = r9
            r0.Y = r10
            r0.Z = r2
            r0.y0 = r5
            us0 r5 = r8.g
            java.lang.Object r5 = r5.o(r2, r0)
            if (r5 != r1) goto L7d
            return r1
        L7d:
            r5 = r8
            r8 = r2
            r2 = r9
            r9 = r10
        L81:
            vhf r10 = new vhf
            r10.<init>(r2, r9, r5, r6)
            r0.o = r5
            r0.X = r2
            r0.Y = r9
            r0.Z = r6
            r0.y0 = r4
            java.lang.Object r10 = r8.c(r10, r0)
            if (r10 != r1) goto L97
            return r1
        L97:
            r8 = r9
            r9 = r2
            r2 = r5
        L9a:
            e57 r10 = (defpackage.e57) r10
            whf r4 = new whf
            r4.<init>(r9, r8, r2, r6)
            r0.o = r6
            r0.X = r6
            r0.Y = r6
            r0.y0 = r3
            java.lang.Object r8 = r10.d(r4, r0)
            if (r8 != r1) goto Lb0
            return r1
        Lb0:
            jue r8 = defpackage.jue.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gif.i(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00af A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j(java.lang.String r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.xhf
            if (r0 == 0) goto L13
            r0 = r10
            xhf r0 = (defpackage.xhf) r0
            int r1 = r0.y0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y0 = r1
            goto L18
        L13:
            xhf r0 = new xhf
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.w0
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.y0
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L4d
            if (r2 == r5) goto L41
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            defpackage.wx3.H(r10)
            goto Lb0
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            phf r8 = r0.Y
            jif r9 = r0.X
            gif r2 = r0.o
            defpackage.wx3.H(r10)
            goto L9a
        L41:
            gm0 r8 = r0.Z
            phf r9 = r0.Y
            jif r2 = r0.X
            gif r5 = r0.o
            defpackage.wx3.H(r10)
            goto L81
        L4d:
            defpackage.wx3.H(r10)
            r57 r10 = defpackage.r57.d
            r10.getClass()
            iif r2 = defpackage.jif.Companion
            l77 r2 = r2.serializer()
            java.lang.Object r9 = r10.a(r2, r9)
            jif r9 = (defpackage.jif) r9
            phf r10 = defpackage.phf.w0
            gm0 r2 = new gm0
            java.lang.String r7 = r9.a
            r2.<init>(r7)
            r0.o = r8
            r0.X = r9
            r0.Y = r10
            r0.Z = r2
            r0.y0 = r5
            us0 r5 = r8.g
            java.lang.Object r5 = r5.o(r2, r0)
            if (r5 != r1) goto L7d
            return r1
        L7d:
            r5 = r8
            r8 = r2
            r2 = r9
            r9 = r10
        L81:
            yhf r10 = new yhf
            r10.<init>(r9, r5, r2, r6)
            r0.o = r5
            r0.X = r2
            r0.Y = r9
            r0.Z = r6
            r0.y0 = r4
            java.lang.Object r10 = r8.c(r10, r0)
            if (r10 != r1) goto L97
            return r1
        L97:
            r8 = r9
            r9 = r2
            r2 = r5
        L9a:
            e57 r10 = (defpackage.e57) r10
            zhf r4 = new zhf
            r4.<init>(r8, r2, r9, r6)
            r0.o = r6
            r0.X = r6
            r0.Y = r6
            r0.y0 = r3
            java.lang.Object r8 = r10.d(r4, r0)
            if (r8 != r1) goto Lb0
            return r1
        Lb0:
            jue r8 = defpackage.jue.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gif.j(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object k(java.lang.String r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof defpackage.aif
            if (r0 == 0) goto L13
            r0 = r11
            aif r0 = (defpackage.aif) r0
            int r1 = r0.y0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y0 = r1
            goto L18
        L13:
            aif r0 = new aif
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.w0
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.y0
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L4d
            if (r2 == r5) goto L41
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            defpackage.wx3.H(r11)
            goto Lb2
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            phf r9 = r0.Y
            nff r10 = r0.X
            gif r2 = r0.o
            defpackage.wx3.H(r11)
            goto L9c
        L41:
            dm0 r9 = r0.Z
            phf r10 = r0.Y
            nff r2 = r0.X
            gif r5 = r0.o
            defpackage.wx3.H(r11)
            goto L83
        L4d:
            defpackage.wx3.H(r11)
            r57 r11 = defpackage.r57.d
            r11.getClass()
            mff r2 = defpackage.nff.Companion
            l77 r2 = r2.serializer()
            java.lang.Object r10 = r11.a(r2, r10)
            nff r10 = (defpackage.nff) r10
            phf r11 = defpackage.phf.X
            dm0 r2 = new dm0
            java.lang.String r7 = r10.a
            java.lang.String r8 = r10.c
            r2.<init>(r7, r8)
            r0.o = r9
            r0.X = r10
            r0.Y = r11
            r0.Z = r2
            r0.y0 = r5
            us0 r5 = r9.g
            java.lang.Object r5 = r5.o(r2, r0)
            if (r5 != r1) goto L7f
            return r1
        L7f:
            r5 = r9
            r9 = r2
            r2 = r10
            r10 = r11
        L83:
            bif r11 = new bif
            r11.<init>(r2, r10, r5, r6)
            r0.o = r5
            r0.X = r2
            r0.Y = r10
            r0.Z = r6
            r0.y0 = r4
            java.lang.Object r11 = r9.c(r11, r0)
            if (r11 != r1) goto L99
            return r1
        L99:
            r9 = r10
            r10 = r2
            r2 = r5
        L9c:
            e57 r11 = (defpackage.e57) r11
            cif r4 = new cif
            r4.<init>(r10, r9, r2, r6)
            r0.o = r6
            r0.X = r6
            r0.Y = r6
            r0.y0 = r3
            java.lang.Object r9 = r11.d(r4, r0)
            if (r9 != r1) goto Lb2
            return r1
        Lb2:
            jue r9 = defpackage.jue.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gif.k(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ea A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object l(java.lang.String r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gif.l(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
