package defpackage;

import android.content.res.Resources;
import android.view.View;

/* loaded from: classes.dex */
public final /* synthetic */ class sx0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ sx0(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.o = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        switch (this.a) {
            case 0:
                n7d n7dVar = (n7d) ((tx0) this.b).a;
                t97 t97Var = n7dVar.T0;
                boolean z = !(!t97Var.a() ? false : ((eda) t97Var.getValue()).isChecked());
                n7dVar.setEndView(new z6d(z, true));
                ((u5g) this.c).k(((vy0) ((pg7) this.o)).o, z);
                break;
            case 1:
                y75 y75Var = (y75) this.b;
                long j = y75Var.a;
                if (!y75Var.Z) {
                    ((u16) this.o).invoke(Long.valueOf(j));
                    break;
                } else {
                    ((u16) this.c).invoke(Long.valueOf(j));
                    break;
                }
            default:
                pea.d((pea) this.b, (u16) this.c, (kea) this.o);
                break;
        }
    }
}
