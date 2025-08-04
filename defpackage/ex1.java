package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ex1 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ AppCompatImageView Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ex1(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AppCompatImageView appCompatImageView = (AppCompatImageView) obj;
        Continuation continuation = (Continuation) obj3;
        switch (this.X) {
            case 0:
                ex1 ex1Var = new ex1(3, continuation, 0);
                ex1Var.Y = appCompatImageView;
                jue jueVar = jue.a;
                ex1Var.o(jueVar);
                return jueVar;
            case 1:
                ex1 ex1Var2 = new ex1(3, continuation, 1);
                ex1Var2.Y = appCompatImageView;
                jue jueVar2 = jue.a;
                ex1Var2.o(jueVar2);
                return jueVar2;
            case 2:
                ex1 ex1Var3 = new ex1(3, continuation, 2);
                ex1Var3.Y = appCompatImageView;
                jue jueVar3 = jue.a;
                ex1Var3.o(jueVar3);
                return jueVar3;
            default:
                ex1 ex1Var4 = new ex1(3, continuation, 3);
                ex1Var4.Y = appCompatImageView;
                jue jueVar4 = jue.a;
                ex1Var4.o(jueVar4);
                return jueVar4;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                wx3.H(obj);
                AppCompatImageView appCompatImageView = this.Y;
                s59 s59Var = km4.y0;
                int i = s59Var.r(appCompatImageView).c().a.f;
                ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                shapeDrawable.getPaint().setColor(-1);
                appCompatImageView.setBackgroundDrawable(new RippleDrawable(ColorStateList.valueOf(i), null, shapeDrawable));
                appCompatImageView.setImageResource(phc.o0);
                appCompatImageView.setImageTintList(ColorStateList.valueOf(s59Var.r(appCompatImageView).getIcon().i));
                break;
            case 1:
                wx3.H(obj);
                AppCompatImageView appCompatImageView2 = this.Y;
                appCompatImageView2.setImageTintList(ColorStateList.valueOf(km4.y0.r(appCompatImageView2).getIcon().h));
                appCompatImageView2.setImageResource(l9a.y);
                break;
            case 2:
                wx3.H(obj);
                AppCompatImageView appCompatImageView3 = this.Y;
                s59 s59Var2 = km4.y0;
                appCompatImageView3.setImageTintList(ColorStateList.valueOf(s59Var2.r(appCompatImageView3).getIcon().h));
                appCompatImageView3.setImageResource(l9a.a);
                int i2 = s59Var2.r(appCompatImageView3).c().a.f;
                ShapeDrawable shapeDrawable2 = new ShapeDrawable(new OvalShape());
                shapeDrawable2.getPaint().setColor(-1);
                appCompatImageView3.setBackgroundDrawable(new RippleDrawable(ColorStateList.valueOf(i2), null, shapeDrawable2));
                break;
            default:
                wx3.H(obj);
                AppCompatImageView appCompatImageView4 = this.Y;
                s59 s59Var3 = km4.y0;
                appCompatImageView4.setImageTintList(ColorStateList.valueOf(s59Var3.r(appCompatImageView4).getIcon().h));
                appCompatImageView4.setImageResource(w5a.i);
                int i3 = s59Var3.r(appCompatImageView4).c().a.f;
                ShapeDrawable shapeDrawable3 = new ShapeDrawable(new OvalShape());
                shapeDrawable3.getPaint().setColor(-1);
                appCompatImageView4.setBackgroundDrawable(new RippleDrawable(ColorStateList.valueOf(i3), null, shapeDrawable3));
                break;
        }
        return jue.a;
    }
}
