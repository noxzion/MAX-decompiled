package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.widget.ImageView;
import kotlin.coroutines.Continuation;
import one.me.sdk.richvector.EnhancedVectorDrawable;
import one.me.sdk.richvector.VectorPath;

/* loaded from: classes2.dex */
public final class ac2 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ ImageView Y;
    public /* synthetic */ pda Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ac2(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ImageView imageView = (ImageView) obj;
        pda pdaVar = (pda) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.X) {
            case 0:
                ac2 ac2Var = new ac2(3, continuation, 0);
                ac2Var.Y = imageView;
                ac2Var.Z = pdaVar;
                jue jueVar = jue.a;
                ac2Var.o(jueVar);
                return jueVar;
            case 1:
                ac2 ac2Var2 = new ac2(3, continuation, 1);
                ac2Var2.Y = imageView;
                ac2Var2.Z = pdaVar;
                jue jueVar2 = jue.a;
                ac2Var2.o(jueVar2);
                return jueVar2;
            case 2:
                ac2 ac2Var3 = new ac2(3, continuation, 2);
                ac2Var3.Y = imageView;
                ac2Var3.Z = pdaVar;
                jue jueVar3 = jue.a;
                ac2Var3.o(jueVar3);
                return jueVar3;
            case 3:
                ac2 ac2Var4 = new ac2(3, continuation, 3);
                ac2Var4.Y = imageView;
                ac2Var4.Z = pdaVar;
                jue jueVar4 = jue.a;
                ac2Var4.o(jueVar4);
                return jueVar4;
            case 4:
                ac2 ac2Var5 = new ac2(3, continuation, 4);
                ac2Var5.Y = imageView;
                ac2Var5.Z = pdaVar;
                jue jueVar5 = jue.a;
                ac2Var5.o(jueVar5);
                return jueVar5;
            case 5:
                ac2 ac2Var6 = new ac2(3, continuation, 5);
                ac2Var6.Y = imageView;
                ac2Var6.Z = pdaVar;
                jue jueVar6 = jue.a;
                ac2Var6.o(jueVar6);
                return jueVar6;
            case 6:
                ac2 ac2Var7 = new ac2(3, continuation, 6);
                ac2Var7.Y = imageView;
                ac2Var7.Z = pdaVar;
                jue jueVar7 = jue.a;
                ac2Var7.o(jueVar7);
                return jueVar7;
            case 7:
                ac2 ac2Var8 = new ac2(3, continuation, 7);
                ac2Var8.Y = imageView;
                ac2Var8.Z = pdaVar;
                jue jueVar8 = jue.a;
                ac2Var8.o(jueVar8);
                return jueVar8;
            case 8:
                ac2 ac2Var9 = new ac2(3, continuation, 8);
                ac2Var9.Y = imageView;
                ac2Var9.Z = pdaVar;
                jue jueVar9 = jue.a;
                ac2Var9.o(jueVar9);
                return jueVar9;
            case 9:
                ac2 ac2Var10 = new ac2(3, continuation, 9);
                ac2Var10.Y = imageView;
                ac2Var10.Z = pdaVar;
                jue jueVar10 = jue.a;
                ac2Var10.o(jueVar10);
                return jueVar10;
            default:
                ac2 ac2Var11 = new ac2(3, continuation, 10);
                ac2Var11.Y = imageView;
                ac2Var11.Z = pdaVar;
                jue jueVar11 = jue.a;
                ac2Var11.o(jueVar11);
                return jueVar11;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                wx3.H(obj);
                this.Y.setImageTintList(ColorStateList.valueOf(this.Z.getIcon().i));
                break;
            case 1:
                wx3.H(obj);
                this.Y.setImageTintList(ColorStateList.valueOf(this.Z.a().d().c.c));
                break;
            case 2:
                wx3.H(obj);
                ImageView imageView = this.Y;
                this.Z.getIcon();
                imageView.setImageTintList(ColorStateList.valueOf(-1));
                break;
            case 3:
                wx3.H(obj);
                ImageView imageView2 = this.Y;
                this.Z.getIcon();
                imageView2.setImageTintList(ColorStateList.valueOf(-1));
                break;
            case 4:
                wx3.H(obj);
                ImageView imageView3 = this.Y;
                pda pdaVar = this.Z;
                Drawable drawable = imageView3.getDrawable();
                EnhancedVectorDrawable enhancedVectorDrawable = drawable instanceof EnhancedVectorDrawable ? (EnhancedVectorDrawable) drawable : null;
                if (enhancedVectorDrawable != null) {
                    r0e r0eVarH = pdaVar.h();
                    VectorPath vectorPathFindPath = enhancedVectorDrawable.findPath("stroke");
                    if (vectorPathFindPath != null) {
                        vectorPathFindPath.setStrokeColor(r0eVarH.j);
                        enhancedVectorDrawable.invalidatePath();
                    }
                }
                break;
            case 5:
                wx3.H(obj);
                ImageView imageView4 = this.Y;
                pda pdaVar2 = this.Z;
                Drawable background = imageView4.getBackground();
                GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
                if (gradientDrawable != null) {
                    gradientDrawable.setColor(pdaVar2.b().i);
                }
                Drawable drawable2 = imageView4.getDrawable();
                pdaVar2.getIcon();
                js.D(drawable2, -16745729);
                break;
            case 6:
                wx3.H(obj);
                ImageView imageView5 = this.Y;
                pda pdaVar3 = this.Z;
                Drawable drawable3 = imageView5.getDrawable();
                pdaVar3.getIcon();
                js.D(drawable3, -16745729);
                break;
            case 7:
                wx3.H(obj);
                ImageView imageView6 = this.Y;
                pda pdaVar4 = this.Z;
                Drawable drawable4 = imageView6.getDrawable();
                pdaVar4.getIcon();
                js.D(drawable4, -16745729);
                break;
            case 8:
                wx3.H(obj);
                js.D(this.Y.getDrawable(), this.Z.e().a);
                break;
            case 9:
                wx3.H(obj);
                ImageView imageView7 = this.Y;
                pda pdaVar5 = this.Z;
                int i = pdaVar5.c().a.c;
                ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                shapeDrawable.getPaint().setColor(pdaVar5.b().a.g);
                imageView7.setBackground(new RippleDrawable(ColorStateList.valueOf(i), shapeDrawable, null));
                imageView7.setImageTintList(ColorStateList.valueOf(-1));
                break;
            default:
                wx3.H(obj);
                ImageView imageView8 = this.Y;
                pda pdaVar6 = this.Z;
                imageView8.setImageTintList(ColorStateList.valueOf(pdaVar6.getIcon().h));
                Drawable background2 = imageView8.getBackground();
                if (background2 != null) {
                    background2.setTint(pdaVar6.b().a.g);
                }
                break;
        }
        return jue.a;
    }
}
