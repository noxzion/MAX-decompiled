package defpackage;

import java.util.Iterator;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class pjf implements q57 {
    public final r57 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final bs e;
    public final us0 f;
    public jff g;

    public pjf(r57 r57Var, t97 t97Var, t97 t97Var2, t97 t97Var3) {
        this.a = r57Var;
        this.b = t97Var;
        this.c = t97Var2;
        this.d = t97Var3;
        pz4 pz4Var = fjf.o;
        bs bsVar = new bs(0);
        pz4Var.getClass();
        u1 u1Var = new u1(0, pz4Var);
        while (u1Var.hasNext()) {
            ((fjf) u1Var.next()).getClass();
            bsVar.add("WebAppDownloadFile");
        }
        this.e = bsVar;
        this.f = xs7.a(0, 0, 7);
    }

    public static final o57 e(pjf pjfVar, Throwable th) {
        pjfVar.getClass();
        ejf ejfVar = th instanceof ejf ? (ejf) th : null;
        if (ejfVar instanceof cjf) {
            return new m57(new p57("download_failed", 1));
        }
        if (ejfVar instanceof djf) {
            return new m57(new p57("invalid_params", 2));
        }
        if (ejfVar instanceof bjf) {
            return new m57(new p57("denied_download_request", 3));
        }
        if (ejfVar == null) {
            return n57.d;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object f(defpackage.pjf r9, defpackage.sjf r10, kotlin.coroutines.Continuation r11) {
        /*
            r9.getClass()
            boolean r0 = r11 instanceof defpackage.hjf
            if (r0 == 0) goto L16
            r0 = r11
            hjf r0 = (defpackage.hjf) r0
            int r1 = r0.x0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.x0 = r1
            goto L1b
        L16:
            hjf r0 = new hjf
            r0.<init>(r9, r11)
        L1b:
            java.lang.Object r11 = r0.Z
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.x0
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L57
            if (r2 == r6) goto L4d
            if (r2 == r5) goto L45
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            defpackage.wx3.H(r11)
            goto Lb4
        L35:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3d:
            sjf r9 = r0.X
            pjf r10 = r0.o
            defpackage.wx3.H(r11)
            goto La0
        L45:
            sjf r9 = r0.X
            pjf r10 = r0.o
            defpackage.wx3.H(r11)
            goto L8c
        L4d:
            zif r9 = r0.Y
            sjf r10 = r0.X
            pjf r2 = r0.o
            defpackage.wx3.H(r11)
            goto L76
        L57:
            defpackage.wx3.H(r11)
            zif r11 = new zif
            java.lang.String r2 = r10.b
            java.lang.String r8 = r10.c
            r11.<init>(r2, r8)
            r0.o = r9
            r0.X = r10
            r0.Y = r11
            r0.x0 = r6
            us0 r2 = r9.f
            java.lang.Object r2 = r2.o(r11, r0)
            if (r2 != r1) goto L74
            goto Lb6
        L74:
            r2 = r9
            r9 = r11
        L76:
            jjf r11 = new jjf
            r11.<init>(r2, r10, r7)
            r0.o = r2
            r0.X = r10
            r0.Y = r7
            r0.x0 = r5
            java.lang.Object r11 = r9.e(r11, r0)
            if (r11 != r1) goto L8a
            goto Lb6
        L8a:
            r9 = r10
            r10 = r2
        L8c:
            e57 r11 = (defpackage.e57) r11
            kjf r2 = new kjf
            r2.<init>(r10, r9, r7)
            r0.o = r10
            r0.X = r9
            r0.x0 = r4
            java.lang.Object r11 = r11.c(r2, r0)
            if (r11 != r1) goto La0
            goto Lb6
        La0:
            e57 r11 = (defpackage.e57) r11
            ljf r2 = new ljf
            r2.<init>(r10, r9, r7)
            r0.o = r7
            r0.X = r7
            r0.x0 = r3
            java.lang.Object r9 = r11.d(r2, r0)
            if (r9 != r1) goto Lb4
            goto Lb6
        Lb4:
            jue r1 = defpackage.jue.a
        Lb6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pjf.f(pjf, sjf, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.q57
    public final Object a(String str, String str2, Continuation continuation) {
        Object next;
        fjf.a.getClass();
        Iterator it = fjf.o.iterator();
        while (true) {
            u1 u1Var = (u1) it;
            if (!u1Var.hasNext()) {
                next = null;
                break;
            }
            next = u1Var.next();
            ((fjf) next).getClass();
            if ("WebAppDownloadFile".equals(str)) {
                break;
            }
        }
        fjf fjfVar = (fjf) next;
        jue jueVar = jue.a;
        if (fjfVar == null) {
            udd.s(pjf.class.getName(), "Unknown method with name = " + str + " in JsDelegate: " + this, null);
            return jueVar;
        }
        vqc vqcVar = (vqc) ((xzc) this.d.getValue());
        vqcVar.getClass();
        if (!vqcVar.m(PmsKey.f50jsdownloaddelegate, false)) {
            return jueVar;
        }
        if (gjf.$EnumSwitchMapping$0[fjfVar.ordinal()] != 1) {
            throw new NoWhenBranchMatchedException();
        }
        Object objG = g(str2, continuation);
        return objG == pu3.a ? objG : jueVar;
    }

    @Override // defpackage.q57
    public final us0 b() {
        return this.f;
    }

    @Override // defpackage.q57
    public final Set c() {
        return this.e;
    }

    @Override // defpackage.q57
    public final void d(jff jffVar) {
        this.g = jffVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.mjf
            if (r0 == 0) goto L13
            r0 = r9
            mjf r0 = (defpackage.mjf) r0
            int r1 = r0.x0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x0 = r1
            goto L18
        L13:
            mjf r0 = new mjf
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.Z
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.x0
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L49
            if (r2 == r5) goto L3f
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            defpackage.wx3.H(r9)
            goto La1
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            sjf r7 = r0.X
            pjf r8 = r0.o
            defpackage.wx3.H(r9)
            goto L8d
        L3f:
            ajf r7 = r0.Y
            sjf r8 = r0.X
            pjf r2 = r0.o
            defpackage.wx3.H(r9)
            goto L77
        L49:
            defpackage.wx3.H(r9)
            r57 r9 = defpackage.r57.d
            r9.getClass()
            rjf r2 = defpackage.sjf.Companion
            l77 r2 = r2.serializer()
            java.lang.Object r8 = r9.a(r2, r8)
            sjf r8 = (defpackage.sjf) r8
            ajf r9 = new ajf
            java.lang.String r2 = r8.c
            r9.<init>(r2)
            r0.o = r7
            r0.X = r8
            r0.Y = r9
            r0.x0 = r5
            us0 r2 = r7.f
            java.lang.Object r2 = r2.o(r9, r0)
            if (r2 != r1) goto L75
            return r1
        L75:
            r2 = r7
            r7 = r9
        L77:
            njf r9 = new njf
            r9.<init>(r2, r8, r6)
            r0.o = r2
            r0.X = r8
            r0.Y = r6
            r0.x0 = r4
            java.lang.Object r9 = r7.c(r9, r0)
            if (r9 != r1) goto L8b
            return r1
        L8b:
            r7 = r8
            r8 = r2
        L8d:
            e57 r9 = (defpackage.e57) r9
            ojf r2 = new ojf
            r2.<init>(r8, r7, r6)
            r0.o = r6
            r0.X = r6
            r0.x0 = r3
            java.lang.Object r7 = r9.d(r2, r0)
            if (r7 != r1) goto La1
            return r1
        La1:
            jue r7 = defpackage.jue.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pjf.g(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
