package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ir5 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ TextView Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ir5(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        TextView textView = (TextView) obj;
        Continuation continuation = (Continuation) obj3;
        switch (this.X) {
            case 0:
                ir5 ir5Var = new ir5(3, continuation, 0);
                ir5Var.Y = textView;
                jue jueVar = jue.a;
                ir5Var.o(jueVar);
                return jueVar;
            case 1:
                ir5 ir5Var2 = new ir5(3, continuation, 1);
                ir5Var2.Y = textView;
                jue jueVar2 = jue.a;
                ir5Var2.o(jueVar2);
                return jueVar2;
            default:
                ir5 ir5Var3 = new ir5(3, continuation, 2);
                ir5Var3.Y = textView;
                jue jueVar3 = jue.a;
                ir5Var3.o(jueVar3);
                return jueVar3;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                wx3.H(obj);
                TextView textView = this.Y;
                s59 s59Var = km4.y0;
                textView.setTextColor(s59Var.r(textView).getText().e);
                textView.setBackground(new RippleDrawable(ColorStateList.valueOf(s59Var.r(textView).c().a.f), null, new ColorDrawable(-1)));
                break;
            case 1:
                wx3.H(obj);
                TextView textView2 = this.Y;
                textView2.setTextColor(km4.y0.r(textView2).getText().e);
                break;
            default:
                wx3.H(obj);
                TextView textView3 = this.Y;
                textView3.setTextColor(km4.y0.r(textView3).getText().f);
                break;
        }
        return jue.a;
    }
}
