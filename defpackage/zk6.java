package defpackage;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zk6 extends rde {
    public final /* synthetic */ int e = 0;
    public final /* synthetic */ na1 f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk6(String str, na1 na1Var, l7c l7cVar) {
        super(str, true);
        this.f = na1Var;
        this.g = l7cVar;
    }

    @Override // defpackage.rde
    public final long a() {
        switch (this.e) {
            case 0:
                ((gl6) this.f.c).b.a((y5d) ((l7c) this.g).a);
                break;
            default:
                try {
                    ((gl6) this.f.c).b.b((nl6) this.g);
                    break;
                } catch (IOException e) {
                    kxa kxaVar = kxa.a;
                    kxa kxaVar2 = kxa.a;
                    String str = "Http2Connection.Listener failure for " + ((gl6) this.f.c).o;
                    kxaVar2.getClass();
                    kxa.i(4, str, e);
                    try {
                        ((nl6) this.g).c(2, e);
                        break;
                    } catch (IOException unused) {
                        break;
                    }
                }
        }
        return -1L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk6(String str, nl6 nl6Var, na1 na1Var) {
        super(str, true);
        this.g = nl6Var;
        this.f = na1Var;
    }
}
