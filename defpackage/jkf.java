package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* loaded from: classes2.dex */
public final class jkf implements q57 {
    public final t97 a;
    public final Set b;
    public final us0 c;
    public jff d;

    public jkf(t97 t97Var) {
        this.a = t97Var;
        pz4 pz4Var = hkf.Y;
        ArrayList arrayList = new ArrayList(q23.H(pz4Var, 10));
        u1 u1Var = new u1(0, pz4Var);
        while (u1Var.hasNext()) {
            arrayList.add(((hkf) u1Var.next()).a);
        }
        this.b = o23.w0(arrayList);
        this.c = xs7.a(0, 0, 7);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @Override // defpackage.q57
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(java.lang.String r19, java.lang.String r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jkf.a(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.q57
    public final us0 b() {
        return this.c;
    }

    @Override // defpackage.q57
    public final Set c() {
        return this.b;
    }

    @Override // defpackage.q57
    public final void d(jff jffVar) {
        this.d = jffVar;
    }
}
