package defpackage;

import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public final /* synthetic */ class hke implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ cle b;
    public final /* synthetic */ mu0 c;

    public /* synthetic */ hke(cle cleVar, mu0 mu0Var, int i) {
        this.a = i;
        this.b = cleVar;
        this.c = mu0Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                cle cleVar = this.b;
                ByteBuffer byteBufferE = cleVar.i.e();
                mu0 mu0Var = this.c;
                return cleVar.a.unwrap(byteBufferE, (ByteBuffer[]) mu0Var.e, mu0Var.b, mu0Var.c);
            default:
                cle cleVar2 = this.b;
                ByteBuffer byteBufferE2 = cleVar2.j.e();
                mu0 mu0Var2 = this.c;
                return cleVar2.a.wrap((ByteBuffer[]) mu0Var2.e, mu0Var2.b, mu0Var2.c, byteBufferE2);
        }
    }
}
