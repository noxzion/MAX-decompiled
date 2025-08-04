package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public final /* synthetic */ class j3e implements of3, h2e {
    public final /* synthetic */ k3e a;

    public /* synthetic */ j3e(k3e k3eVar) {
        this.a = k3eVar;
    }

    @Override // defpackage.h2e
    public List a() {
        k3e k3eVar = this.a;
        ArrayList arrayListI = k3eVar.n.i();
        ((kn3) k3eVar.m.getValue()).b(arrayListI);
        return arrayListI;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        l32 l32Var = (l32) obj;
        k3e k3eVar = this.a;
        k3eVar.getClass();
        ap0 ap0Var = new ap0(l32Var.c, l32Var.o);
        long j = k3eVar.n.a;
        zo0 zo0Var = k3eVar.d;
        zo0Var.getClass();
        tic.a(new y5(zo0Var, j, ap0Var), (qmc) tic.a.b, null, new ak0(3), null);
        List list = l32Var.c;
        HashMap map = l32Var.o;
        gvf gvfVar = k3eVar.f;
        gvfVar.getClass();
        List listEmptyList = list == null ? Collections.emptyList() : ek8.M(list, new j9(gvfVar, 3, map));
        synchronized (k3eVar) {
            k3eVar.p.clear();
            k3eVar.p.addAll(listEmptyList);
        }
    }
}
