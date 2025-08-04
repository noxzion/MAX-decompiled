package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class up7 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ kq7 b;

    public /* synthetic */ up7(kq7 kq7Var, int i) {
        this.a = i;
        this.b = kq7Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                kq7 kq7Var = this.b;
                kq7Var.w0.m(null, o23.s0((List) kq7Var.Z.take()));
                break;
            default:
                kq7 kq7Var2 = this.b;
                kq7Var2.Y.m(null, o23.s0((List) kq7Var2.X.take()));
                break;
        }
        return jue.a;
    }
}
