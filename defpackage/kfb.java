package defpackage;

import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final /* synthetic */ class kfb implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ fgb b;

    public /* synthetic */ kfb(fgb fgbVar, int i) {
        this.a = i;
        this.b = fgbVar;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        jba jbaVar = (jba) obj;
        switch (this.a) {
            case 0:
                int iOrdinal = jbaVar.ordinal();
                fgb fgbVar = this.b;
                if (iOrdinal == 0 || iOrdinal == 1) {
                    xs7.D(fgbVar.a, ((n3a) fgbVar.u()).b().plus(sk9.a), ru3.c, new dgb(fgbVar, null));
                    fgbVar.s();
                } else if (iOrdinal == 2) {
                    fgbVar.W0 = false;
                } else if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fgbVar.W0 = false;
                } else {
                    fgbVar.A();
                }
                return jue.a;
            case 1:
                int iOrdinal2 = jbaVar.ordinal();
                fgb fgbVar2 = this.b;
                if (iOrdinal2 == 0 || iOrdinal2 == 1) {
                    xs7.D(fgbVar2.a, ((n3a) fgbVar2.u()).b().plus(sk9.a), ru3.c, new dgb(fgbVar2, null));
                } else if (iOrdinal2 == 2) {
                    fgbVar2.W0 = false;
                } else if (iOrdinal2 != 3) {
                    if (iOrdinal2 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fgbVar2.W0 = false;
                } else {
                    fgbVar2.getClass();
                    taf.o(fgbVar2.E0, new web(new hge(l8a.F2), new kfb(fgbVar2, 1)));
                }
                return jue.a;
            default:
                if (jbaVar == jba.X) {
                    fgb fgbVar3 = this.b;
                    xs7.E(fgbVar3.a, ((n3a) fgbVar3.u()).b(), null, new egb(fgbVar3, null), 2);
                }
                return jue.a;
        }
    }
}
