package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class xp7 implements rj5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ kq7 b;

    public /* synthetic */ xp7(kq7 kq7Var, int i) {
        this.a = i;
        this.b = kq7Var;
    }

    @Override // defpackage.rj5
    public final Object a(Object obj, Continuation continuation) {
        switch (this.a) {
            case 0:
                final List list = (List) obj;
                final kq7 kq7Var = this.b;
                final int i = 0;
                Object objM = udd.M(new s16() { // from class: wp7
                    @Override // defpackage.s16
                    public final Object invoke() throws InterruptedException {
                        switch (i) {
                            case 0:
                                kq7Var.X.put(list);
                                break;
                            default:
                                kq7Var.Z.put(list);
                                break;
                        }
                        return jue.a;
                    }
                }, continuation);
                if (objM != pu3.a) {
                    break;
                }
                break;
            default:
                final List list2 = (List) obj;
                final kq7 kq7Var2 = this.b;
                final int i2 = 1;
                Object objM2 = udd.M(new s16() { // from class: wp7
                    @Override // defpackage.s16
                    public final Object invoke() throws InterruptedException {
                        switch (i2) {
                            case 0:
                                kq7Var2.X.put(list2);
                                break;
                            default:
                                kq7Var2.Z.put(list2);
                                break;
                        }
                        return jue.a;
                    }
                }, continuation);
                if (objM2 != pu3.a) {
                    break;
                }
                break;
        }
        return jue.a;
    }
}
