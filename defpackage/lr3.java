package defpackage;

import android.content.Intent;

/* loaded from: classes.dex */
public final /* synthetic */ class lr3 implements tgc {
    public final /* synthetic */ int a;
    public final /* synthetic */ rr3 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Cloneable d;

    public /* synthetic */ lr3(rr3 rr3Var, Cloneable cloneable, int i, int i2) {
        this.a = i2;
        this.b = rr3Var;
        this.d = cloneable;
        this.c = i;
    }

    @Override // defpackage.tgc
    public final void a() {
        switch (this.a) {
            case 0:
                rr3 rr3Var = this.b;
                rr3Var.router.U(rr3Var.instanceId, (Intent) this.d, this.c);
                break;
            default:
                rr3 rr3Var2 = this.b;
                rr3Var2.router.M(rr3Var2.instanceId, (String[]) this.d, this.c);
                break;
        }
    }
}
