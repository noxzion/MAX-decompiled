package defpackage;

import android.graphics.Bitmap;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class av4 extends l5e implements i26 {
    public Bitmap X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ int w0;
    public final /* synthetic */ bv4 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av4(int i, bv4 bv4Var, Continuation continuation) {
        super(2, continuation);
        this.w0 = i;
        this.x0 = bv4Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((av4) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        av4 av4Var = new av4(this.w0, this.x0, continuation);
        av4Var.Z = obj;
        return av4Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        ou3 ou3Var;
        Bitmap bitmap;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        if (i == 0) {
            wx3.H(obj);
            ou3Var = (ou3) this.Z;
            String name = ou3Var.getClass().getName();
            int i2 = this.w0;
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, name, wn6.h(i2, "start extracting sprite by index: "), null);
            }
            Bitmap bitmapA = xy6.A(this.x0.b, this.w0);
            bv4 bv4Var = this.x0;
            Bitmap[] bitmapArr = (Bitmap[]) bv4Var.a.a;
            int i3 = this.w0;
            bitmapArr[i3] = bitmapA;
            hcd hcdVar = bv4Var.d;
            Integer num = new Integer(i3);
            this.Z = ou3Var;
            this.X = bitmapA;
            this.Y = 1;
            if (hcdVar.a(num, this) == pu3Var) {
                return pu3Var;
            }
            bitmap = bitmapA;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bitmap = this.X;
            ou3Var = (ou3) this.Z;
            wx3.H(obj);
        }
        String name2 = ou3Var.getClass().getName();
        int i4 = this.w0;
        fn6 fn6Var2 = udd.e;
        if (fn6Var2 != null && fn6Var2.c()) {
            fn6Var2.d(tn7.X, name2, "finish extracting sprite by index: " + i4 + " , sprite exist: " + (bitmap != null), null);
        }
        return jue.a;
    }
}
