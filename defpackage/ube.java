package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final /* synthetic */ class ube implements Runnable {
    public final /* synthetic */ qce X;
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ it4 b;
    public final /* synthetic */ ol c;
    public final /* synthetic */ uae o;

    public /* synthetic */ ube(it4 it4Var, ol olVar, uae uaeVar, qce qceVar) {
        this.b = it4Var;
        this.c = olVar;
        this.o = uaeVar;
        this.X = qceVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                it4 it4Var = this.b;
                it4Var.getClass();
                qce qceVar = this.X;
                qceVar.b().a(new ube(it4Var, this.c, this.o, qceVar));
                break;
            default:
                it4 it4Var2 = this.b;
                it4Var2.getClass();
                ol olVar = this.c;
                ibe ibeVarS = olVar.s();
                uae uaeVar = this.o;
                ybe ybeVar = (ybe) it4Var2.c;
                if (ibeVarS != null) {
                    ybeVar.getClass();
                    if (jbe.a0.contains(uaeVar.b)) {
                        String name = ibeVarS.getClass().getName();
                        ConcurrentHashMap concurrentHashMap = ybeVar.a;
                        xbe xbeVar = (xbe) concurrentHashMap.get(name);
                        if (xbeVar == null) {
                            xbeVar = new xbe();
                            xbeVar.a = 0;
                        }
                        xbeVar.a++;
                        xbeVar.b = System.currentTimeMillis();
                        concurrentHashMap.put(name, xbeVar);
                    }
                }
                this.X.d(uaeVar);
                ybeVar.f(olVar, uaeVar);
                break;
        }
    }

    public /* synthetic */ ube(it4 it4Var, qce qceVar, ol olVar, uae uaeVar) {
        this.b = it4Var;
        this.X = qceVar;
        this.c = olVar;
        this.o = uaeVar;
    }
}
