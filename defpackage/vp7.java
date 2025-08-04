package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class vp7 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ List Y;
    public /* synthetic */ List Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vp7(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        List list = (List) obj;
        List list2 = (List) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.X) {
            case 0:
                vp7 vp7Var = new vp7(3, continuation, 0);
                vp7Var.Y = list;
                vp7Var.Z = list2;
                return vp7Var.o(jue.a);
            case 1:
                vp7 vp7Var2 = new vp7(3, continuation, 1);
                vp7Var2.Y = list;
                vp7Var2.Z = list2;
                return vp7Var2.o(jue.a);
            case 2:
                vp7 vp7Var3 = new vp7(3, continuation, 2);
                vp7Var3.Y = list;
                vp7Var3.Z = list2;
                return vp7Var3.o(jue.a);
            default:
                vp7 vp7Var4 = new vp7(3, continuation, 3);
                vp7Var4.Y = list;
                vp7Var4.Z = list2;
                return vp7Var4.o(jue.a);
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                wx3.H(obj);
                List list = this.Y;
                list.addAll(this.Z);
                return list;
            case 1:
                wx3.H(obj);
                List list2 = this.Y;
                list2.addAll(this.Z);
                return list2;
            case 2:
                wx3.H(obj);
                List list3 = this.Y;
                return list3.isEmpty() ? this.Z : list3;
            default:
                wx3.H(obj);
                return o23.i0(this.Y, this.Z);
        }
    }
}
