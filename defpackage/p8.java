package defpackage;

import android.view.View;

/* loaded from: classes2.dex */
public final /* synthetic */ class p8 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ pda b;

    public /* synthetic */ p8(int i, pda pdaVar) {
        this.a = i;
        this.b = pdaVar;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        boolean z;
        switch (this.a) {
            case 0:
                View view = (View) obj;
                if (view instanceof mhe) {
                    h2g.c(view, this.b);
                    z = false;
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                h2g.c((View) obj, this.b);
                return jue.a;
            case 2:
                return Integer.valueOf(this.b.getIcon().g);
            default:
                return Integer.valueOf(this.b.b().j);
        }
    }
}
