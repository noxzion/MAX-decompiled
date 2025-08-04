package defpackage;

import java.util.ArrayList;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class kof implements q57 {
    public final r57 a;
    public final t97 b;
    public final t97 c;
    public final Set d;
    public final us0 e;
    public jff f;

    public kof(r57 r57Var, t97 t97Var, t97 t97Var2) {
        this.a = r57Var;
        this.b = t97Var;
        this.c = t97Var2;
        pz4 pz4Var = aof.z0;
        ArrayList arrayList = new ArrayList(q23.H(pz4Var, 10));
        u1 u1Var = new u1(0, pz4Var);
        while (u1Var.hasNext()) {
            arrayList.add(((aof) u1Var.next()).a);
        }
        this.d = o23.w0(arrayList);
        this.e = xs7.a(0, 0, 7);
    }

    public static final void e(kof kofVar, String str) {
        jff jffVar = kofVar.f;
        if (jffVar != null) {
            tif.a((tif) kofVar.b.getValue(), str, jffVar.a, jffVar.b, true, 0, null, null, 240);
        }
    }

    public static o57 f(Throwable th) {
        tnf tnfVar = th instanceof tnf ? (tnf) th : null;
        if (tnfVar instanceof snf) {
            return new m57(new p57("too_many_keys", ((snf) tnfVar).a ? 3 : 1));
        }
        if (tnfVar instanceof pnf) {
            return new m57(new p57("not_found", ((pnf) tnfVar).a ? 6 : 4));
        }
        if (tnfVar instanceof onf) {
            return new m57(new p57("not_found", 1));
        }
        if (tnfVar == null) {
            return n57.d;
        }
        if (tnfVar instanceof qnf) {
            return new m57(new p57("too_large_key", ((qnf) tnfVar).a ? 5 : 3));
        }
        if (tnfVar instanceof rnf) {
            return new m57(new p57("too_large_value", ((rnf) tnfVar).a ? 4 : 2));
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // defpackage.q57
    public final Object a(String str, String str2, Continuation continuation) {
        Object objH;
        boolean zContains = this.d.contains(str);
        jue jueVar = jue.a;
        if (!zContains) {
            udd.s(kof.class.getName(), "Unknown method with name = " + str + " in JsDelegate: " + this, null);
            return jueVar;
        }
        aof aofVar = aof.o;
        boolean zF = hhd.f(str, "WebAppSecureStorageSaveKey");
        pu3 pu3Var = pu3.a;
        if (zF) {
            Object objJ = j(str2, true, continuation);
            return objJ == pu3Var ? objJ : jueVar;
        }
        if (hhd.f(str, "WebAppSecureStorageGetKey")) {
            Object objI = i(str2, true, continuation);
            return objI == pu3Var ? objI : jueVar;
        }
        if (hhd.f(str, "WebAppSecureStorageClear")) {
            Object objH2 = h(str2, true, continuation);
            return objH2 == pu3Var ? objH2 : jueVar;
        }
        if (hhd.f(str, "WebAppDeviceStorageSaveKey")) {
            Object objJ2 = j(str2, false, continuation);
            return objJ2 == pu3Var ? objJ2 : jueVar;
        }
        if (!hhd.f(str, "WebAppDeviceStorageGetKey")) {
            return (hhd.f(str, "WebAppDeviceStorageClear") && (objH = h(str2, false, continuation)) == pu3Var) ? objH : jueVar;
        }
        Object objI2 = i(str2, false, continuation);
        return objI2 == pu3Var ? objI2 : jueVar;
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
        this.f = jffVar;
    }

    public final m53 g() {
        return (m53) this.c.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(java.lang.String r10, boolean r11, kotlin.coroutines.Continuation r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof defpackage.bof
            if (r0 == 0) goto L13
            r0 = r12
            bof r0 = (defpackage.bof) r0
            int r1 = r0.y0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y0 = r1
            goto L18
        L13:
            bof r0 = new bof
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.w0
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
            defpackage.wx3.H(r12)
            goto Lb6
        L2f:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L37:
            aof r9 = r0.Y
            nnf r10 = r0.X
            kof r11 = r0.o
            defpackage.wx3.H(r12)
            goto La0
        L41:
            wyd r9 = r0.Z
            aof r10 = r0.Y
            nnf r11 = r0.X
            kof r2 = r0.o
            defpackage.wx3.H(r12)
            goto L87
        L4d:
            defpackage.wx3.H(r12)
            r57 r12 = defpackage.r57.d
            r12.getClass()
            mnf r2 = defpackage.nnf.Companion
            l77 r2 = r2.serializer()
            java.lang.Object r10 = r12.a(r2, r10)
            nnf r10 = (defpackage.nnf) r10
            if (r11 == 0) goto L66
            aof r12 = defpackage.aof.Y
            goto L68
        L66:
            aof r12 = defpackage.aof.x0
        L68:
            wyd r2 = new wyd
            java.lang.String r7 = r10.a
            r2.<init>(r7, r11)
            r0.o = r9
            r0.X = r10
            r0.Y = r12
            r0.Z = r2
            r0.y0 = r5
            us0 r11 = r9.e
            java.lang.Object r11 = r11.o(r2, r0)
            if (r11 != r1) goto L82
            return r1
        L82:
            r11 = r10
            r10 = r12
            r8 = r2
            r2 = r9
            r9 = r8
        L87:
            cof r12 = new cof
            r12.<init>(r11, r10, r2, r6)
            r0.o = r2
            r0.X = r11
            r0.Y = r10
            r0.Z = r6
            r0.y0 = r4
            java.lang.Object r12 = r9.c(r12, r0)
            if (r12 != r1) goto L9d
            return r1
        L9d:
            r9 = r10
            r10 = r11
            r11 = r2
        La0:
            e57 r12 = (defpackage.e57) r12
            dof r2 = new dof
            r2.<init>(r10, r9, r11, r6)
            r0.o = r6
            r0.X = r6
            r0.Y = r6
            r0.y0 = r3
            java.lang.Object r9 = r12.d(r2, r0)
            if (r9 != r1) goto Lb6
            return r1
        Lb6:
            jue r9 = defpackage.jue.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kof.h(java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object i(java.lang.String r11, boolean r12, kotlin.coroutines.Continuation r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof defpackage.eof
            if (r0 == 0) goto L13
            r0 = r13
            eof r0 = (defpackage.eof) r0
            int r1 = r0.y0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y0 = r1
            goto L18
        L13:
            eof r0 = new eof
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.w0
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
            defpackage.wx3.H(r13)
            goto Lb8
        L2f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L37:
            aof r10 = r0.Y
            wnf r11 = r0.X
            kof r12 = r0.o
            defpackage.wx3.H(r13)
            goto La2
        L41:
            xyd r10 = r0.Z
            aof r11 = r0.Y
            wnf r12 = r0.X
            kof r2 = r0.o
            defpackage.wx3.H(r13)
            goto L89
        L4d:
            defpackage.wx3.H(r13)
            r57 r13 = defpackage.r57.d
            r13.getClass()
            vnf r2 = defpackage.wnf.Companion
            l77 r2 = r2.serializer()
            java.lang.Object r11 = r13.a(r2, r11)
            wnf r11 = (defpackage.wnf) r11
            if (r12 == 0) goto L66
            aof r13 = defpackage.aof.X
            goto L68
        L66:
            aof r13 = defpackage.aof.w0
        L68:
            xyd r2 = new xyd
            java.lang.String r7 = r11.a
            java.lang.String r8 = r11.c
            r2.<init>(r7, r8, r12)
            r0.o = r10
            r0.X = r11
            r0.Y = r13
            r0.Z = r2
            r0.y0 = r5
            us0 r12 = r10.e
            java.lang.Object r12 = r12.o(r2, r0)
            if (r12 != r1) goto L84
            return r1
        L84:
            r12 = r11
            r11 = r13
            r9 = r2
            r2 = r10
            r10 = r9
        L89:
            fof r13 = new fof
            r13.<init>(r12, r11, r2, r6)
            r0.o = r2
            r0.X = r12
            r0.Y = r11
            r0.Z = r6
            r0.y0 = r4
            java.lang.Object r13 = r10.c(r13, r0)
            if (r13 != r1) goto L9f
            return r1
        L9f:
            r10 = r11
            r11 = r12
            r12 = r2
        La2:
            e57 r13 = (defpackage.e57) r13
            gof r2 = new gof
            r2.<init>(r11, r10, r12, r6)
            r0.o = r6
            r0.X = r6
            r0.Y = r6
            r0.y0 = r3
            java.lang.Object r10 = r13.d(r2, r0)
            if (r10 != r1) goto Lb8
            return r1
        Lb8:
            jue r10 = defpackage.jue.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kof.i(java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00fc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object j(java.lang.String r17, boolean r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kof.j(java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
