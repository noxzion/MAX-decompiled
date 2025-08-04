package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.FrameLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ql2 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ FrameLayout Y;
    public /* synthetic */ pda Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ql2(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        FrameLayout frameLayout = (FrameLayout) obj;
        pda pdaVar = (pda) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.X) {
            case 0:
                ql2 ql2Var = new ql2(3, continuation, 0);
                ql2Var.Y = frameLayout;
                ql2Var.Z = pdaVar;
                jue jueVar = jue.a;
                ql2Var.o(jueVar);
                return jueVar;
            case 1:
                ql2 ql2Var2 = new ql2(3, continuation, 1);
                ql2Var2.Y = frameLayout;
                ql2Var2.Z = pdaVar;
                jue jueVar2 = jue.a;
                ql2Var2.o(jueVar2);
                return jueVar2;
            case 2:
                ql2 ql2Var3 = new ql2(3, continuation, 2);
                ql2Var3.Y = frameLayout;
                ql2Var3.Z = pdaVar;
                jue jueVar3 = jue.a;
                ql2Var3.o(jueVar3);
                return jueVar3;
            case 3:
                ql2 ql2Var4 = new ql2(3, continuation, 3);
                ql2Var4.Y = frameLayout;
                ql2Var4.Z = pdaVar;
                jue jueVar4 = jue.a;
                ql2Var4.o(jueVar4);
                return jueVar4;
            case 4:
                ql2 ql2Var5 = new ql2(3, continuation, 4);
                ql2Var5.Y = frameLayout;
                ql2Var5.Z = pdaVar;
                jue jueVar5 = jue.a;
                ql2Var5.o(jueVar5);
                return jueVar5;
            case 5:
                ql2 ql2Var6 = new ql2(3, continuation, 5);
                ql2Var6.Y = frameLayout;
                ql2Var6.Z = pdaVar;
                jue jueVar6 = jue.a;
                ql2Var6.o(jueVar6);
                return jueVar6;
            default:
                ql2 ql2Var7 = new ql2(3, continuation, 6);
                ql2Var7.Y = frameLayout;
                ql2Var7.Z = pdaVar;
                jue jueVar7 = jue.a;
                ql2Var7.o(jueVar7);
                return jueVar7;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                wx3.H(obj);
                this.Y.setBackgroundColor(this.Z.a().k().a.a);
                break;
            case 1:
                wx3.H(obj);
                this.Y.setBackgroundColor(this.Z.a().d().a.a);
                break;
            case 2:
                wx3.H(obj);
                FrameLayout frameLayout = this.Y;
                pda pdaVar = this.Z;
                km4.y0.n(frameLayout.getContext()).getClass();
                km4.c(frameLayout, pdaVar);
                break;
            case 3:
                wx3.H(obj);
                FrameLayout frameLayout2 = this.Y;
                pda pdaVar2 = this.Z;
                Drawable background = frameLayout2.getBackground();
                GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
                if (gradientDrawable != null) {
                    gradientDrawable.setColors(pdaVar2.d().d.a);
                }
                break;
            case 4:
                wx3.H(obj);
                this.Y.setBackgroundColor(this.Z.b().i);
                break;
            case 5:
                wx3.H(obj);
                this.Y.setBackgroundColor(this.Z.b().h);
                break;
            default:
                wx3.H(obj);
                FrameLayout frameLayout3 = this.Y;
                pda pdaVar3 = this.Z;
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(dh4.c().getDisplayMetrics().density * 16.0f);
                gradientDrawable2.setTint(pdaVar3.b().f);
                frameLayout3.setBackground(gradientDrawable2);
                frameLayout3.setForeground(new RippleDrawable(ColorStateList.valueOf(pdaVar3.c().a.f), null, dud.O0));
                break;
        }
        return jue.a;
    }
}
