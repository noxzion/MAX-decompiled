package defpackage;

import android.content.Context;
import android.view.MenuItem;
import androidx.fragment.app.a;

/* loaded from: classes.dex */
public final class pxa extends b97 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pxa(Object obj, int i, Object obj2) {
        super(0);
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        zaf zafVarN;
        switch (this.a) {
            case 0:
                return Boolean.valueOf(super/*android.app.Fragment*/.onOptionsItemSelected((MenuItem) this.c));
            case 1:
                return Boolean.valueOf(super/*android.app.Fragment*/.shouldShowRequestPermissionRationale((String) this.c));
            case 2:
                cbf cbfVar = (cbf) ((t97) this.c).getValue();
                le6 le6Var = cbfVar instanceof le6 ? (le6) cbfVar : null;
                return (le6Var == null || (zafVarN = le6Var.n()) == null) ? ((a) this.b).n() : zafVarN;
            case 3:
                return ((hnc) this.b).c((Class) this.c);
            default:
                return new dp4(ng5.N(ng5.N(((Context) this.b).getCacheDir(), "tracer-lite-".concat((String) this.c)), "drops.json"));
        }
    }
}
