package defpackage;

import java.util.function.BiConsumer;
import one.me.android.OneMeApplication;

/* loaded from: classes2.dex */
public final /* synthetic */ class h03 implements BiConsumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h03(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        Object obj3 = this.b;
        switch (this.a) {
            case 0:
                ((i03) obj3).l((String) obj, (String) obj2);
                break;
            case 1:
                Long l = (Long) obj;
                tf3 tf3Var = (tf3) obj2;
                di3 di3Var = (di3) obj3;
                if (tf3Var == null) {
                    di3Var.getClass();
                    break;
                } else {
                    ydc ydcVar = ((hz3) ((a04) di3Var.f.get())).d;
                    l.getClass();
                    ydcVar.x().c(tf3Var.a.c, ((l16) ((r7e) ydcVar.o).getValue()).a);
                    break;
                }
            default:
                int i = OneMeApplication.w0;
                ((i26) obj3).invoke(obj, obj2);
                break;
        }
    }
}
