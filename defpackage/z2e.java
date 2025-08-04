package defpackage;

import android.view.View;

/* loaded from: classes2.dex */
public final /* synthetic */ class z2e implements i26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ e3e b;

    public /* synthetic */ z2e(e3e e3eVar, int i) {
        this.a = i;
        this.b = e3eVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        View view = (View) obj;
        x2e x2eVar = (x2e) obj2;
        switch (this.a) {
            case 0:
                i26 i26Var = this.b.V0;
                if (i26Var != null) {
                    i26Var.invoke(view, x2eVar);
                }
                break;
            default:
                i26 i26Var2 = this.b.V0;
                if (i26Var2 != null) {
                    i26Var2.invoke(view, x2eVar);
                }
                break;
        }
        return jue.a;
    }
}
