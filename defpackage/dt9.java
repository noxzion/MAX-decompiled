package defpackage;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class dt9 extends w2 {
    public final /* synthetic */ int b;
    public final TimeUnit c;
    public final qmc o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dt9(ajb ajbVar, TimeUnit timeUnit, qmc qmcVar, int i) {
        super(ajbVar);
        this.b = i;
        this.c = timeUnit;
        this.o = qmcVar;
    }

    @Override // defpackage.ms9
    public final void q(bw9 bw9Var) {
        switch (this.b) {
            case 0:
                this.a.a(new ct9(new zyc(bw9Var), this.c, this.o.a()));
                break;
            default:
                this.a.a(new tv9(bw9Var, this.c, this.o.a()));
                break;
        }
    }
}
