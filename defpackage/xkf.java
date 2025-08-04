package defpackage;

import java.util.ArrayList;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class xkf implements q57 {
    public final r57 a;
    public final t97 b;
    public final t97 c;
    public final Set d;
    public final us0 e;
    public jff f;

    public xkf(r57 r57Var, t97 t97Var, t97 t97Var2) {
        this.a = r57Var;
        this.b = t97Var;
        this.c = t97Var2;
        pz4 pz4Var = tkf.o;
        ArrayList arrayList = new ArrayList(q23.H(pz4Var, 10));
        u1 u1Var = new u1(0, pz4Var);
        while (u1Var.hasNext()) {
            ((tkf) u1Var.next()).getClass();
            arrayList.add("WebAppRequestPhone");
        }
        this.d = o23.w0(arrayList);
        this.e = xs7.a(0, 0, 7);
    }

    @Override // defpackage.q57
    public final Object a(String str, String str2, Continuation continuation) {
        Object objE;
        boolean zContains = this.d.contains(str);
        jue jueVar = jue.a;
        if (zContains) {
            tkf tkfVar = tkf.b;
            return (hhd.f(str, "WebAppRequestPhone") && (objE = e(str2, continuation)) == pu3.a) ? objE : jueVar;
        }
        udd.s(xkf.class.getName(), "Unknown method with name = " + str + " in JsDelegate: " + this, null);
        return jueVar;
    }

    @Override // defpackage.q57
    public final us0 b() {
        return this.e;
    }

    @Override // defpackage.q57
    public final Set c() {
        return this.d;
    }

    @Override // defpackage.q57
    public final void d(jff jffVar) {
        ((m53) this.c.getValue()).c = jffVar;
        this.f = jffVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.ukf
            if (r0 == 0) goto L13
            r0 = r9
            ukf r0 = (defpackage.ukf) r0
            int r1 = r0.x0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x0 = r1
            goto L18
        L13:
            ukf r0 = new ukf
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
            alf r7 = r0.X
            xkf r8 = r0.o
            defpackage.wx3.H(r9)
            goto L8d
        L3f:
            vac r7 = r0.Y
            alf r8 = r0.X
            xkf r2 = r0.o
            defpackage.wx3.H(r9)
            goto L75
        L49:
            defpackage.wx3.H(r9)
            r57 r9 = defpackage.r57.d
            r9.getClass()
            zkf r2 = defpackage.alf.Companion
            l77 r2 = r2.serializer()
            java.lang.Object r8 = r9.a(r2, r8)
            alf r8 = (defpackage.alf) r8
            vac r9 = new vac
            r9.<init>()
            r0.o = r7
            r0.X = r8
            r0.Y = r9
            r0.x0 = r5
            us0 r2 = r7.e
            java.lang.Object r2 = r2.o(r9, r0)
            if (r2 != r1) goto L73
            return r1
        L73:
            r2 = r7
            r7 = r9
        L75:
            tkf r9 = defpackage.tkf.b
            vkf r9 = new vkf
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
            wkf r2 = new wkf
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xkf.e(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
