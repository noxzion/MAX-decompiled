package defpackage;

import android.os.Build;

/* loaded from: classes.dex */
public final class dk0 extends oe3 {
    public final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dk0(cf3 cf3Var, int i) {
        super(cf3Var);
        this.f = i;
    }

    @Override // defpackage.oe3
    public final boolean a(ztf ztfVar) {
        switch (this.f) {
            case 0:
                return ztfVar.j.b;
            case 1:
                return ztfVar.j.d;
            case 2:
                return ztfVar.j.a == 2;
            case 3:
                int i = ztfVar.j.a;
                return i == 3 || (Build.VERSION.SDK_INT >= 30 && i == 6);
            default:
                return ztfVar.j.e;
        }
    }

    @Override // defpackage.oe3
    public final boolean b(Object obj) {
        switch (this.f) {
            case 2:
                uh9 uh9Var = (uh9) obj;
                if (!uh9Var.a || !uh9Var.b) {
                }
                break;
            case 3:
                uh9 uh9Var2 = (uh9) obj;
                if (!uh9Var2.a || uh9Var2.c) {
                }
                break;
        }
        return !((Boolean) obj).booleanValue();
    }
}
