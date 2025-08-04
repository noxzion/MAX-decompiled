package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final /* synthetic */ class qf4 implements vzc {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ qf4(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.vzc
    public final void a() {
        switch (this.a) {
            case 0:
                rf4 rf4Var = (rf4) this.b;
                rf4Var.getClass();
                if (((rf4) ((WeakReference) this.c).get()) != null) {
                    rf4Var.e.b();
                    break;
                }
                break;
            default:
                r1g.e((Context) this.b, (g2b) this.c);
                break;
        }
    }
}
