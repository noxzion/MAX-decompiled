package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final /* synthetic */ class mzd implements a2d {
    public final /* synthetic */ nzd a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ pye d;
    public final /* synthetic */ va0 e;
    public final /* synthetic */ va0 f;

    public /* synthetic */ mzd(nzd nzdVar, String str, String str2, pye pyeVar, va0 va0Var, va0 va0Var2) {
        this.a = nzdVar;
        this.b = str;
        this.c = str2;
        this.d = pyeVar;
        this.e = va0Var;
        this.f = va0Var2;
    }

    @Override // defpackage.a2d
    public final void a(c2d c2dVar) {
        nzd nzdVar = this.a;
        if (nzdVar.c() == null) {
            return;
        }
        nzdVar.F();
        nzdVar.E(nzdVar.G(this.b, this.c, this.d, this.e, this.f));
        nzdVar.q();
        zcf zcfVar = nzdVar.q;
        zcfVar.getClass();
        gt0.i();
        Iterator it = zcfVar.a.iterator();
        while (it.hasNext()) {
            zcfVar.c((mye) it.next());
        }
    }
}
