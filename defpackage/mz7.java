package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.drawee.view.SimpleDraweeView;

/* loaded from: classes2.dex */
public final class mz7 extends f6c {
    public final tg X;
    public final r10 Y;
    public final wk7 Z;
    public final nz7 o;
    public final bl7 w0;
    public final hbc x0;
    public boolean y0;

    public mz7(Context context, nz7 nz7Var, tg tgVar, r10 r10Var, wk7 wk7Var, bl7 bl7Var) throws Resources.NotFoundException {
        this.o = nz7Var;
        this.X = tgVar;
        this.Y = r10Var;
        this.Z = wk7Var;
        this.w0 = bl7Var;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(mmb.compose_view_item_height);
        this.x0 = dimensionPixelSize <= 0 ? null : new hbc(0.0f, dimensionPixelSize, dimensionPixelSize, 12);
    }

    @Override // defpackage.f6c
    public final int j() {
        return this.Z.f.b();
    }

    @Override // defpackage.f6c
    public final long k(int i) {
        tk7 tk7Var;
        rwc rwcVarI = this.Z.f.i(i);
        if (rwcVarI == null || (tk7Var = rwcVarI.a) == null) {
            return 0L;
        }
        return tk7Var.b;
    }

    @Override // defpackage.f6c
    public final void r(b7c b7cVar, int i) {
        oz7 oz7Var = (oz7) b7cVar;
        rwc rwcVarI = this.Z.f.i(i);
        if (rwcVarI != null) {
            boolean z = rwcVarI.e;
            boolean z2 = z != oz7Var.T0;
            oz7Var.T0 = z;
            oz7Var.P0 = rwcVarI;
            udd.q("oz7", "Dispose");
            SimpleDraweeView simpleDraweeView = oz7Var.Q0;
            simpleDraweeView.animate().cancel();
            cl7 cl7Var = oz7Var.U0;
            if (cl7Var != null) {
                cl7Var.a();
            }
            BitmapDrawable bitmapDrawableB = null;
            oz7Var.U0 = null;
            bl7 bl7Var = oz7Var.O0;
            tk7 tk7Var = rwcVarI.a;
            cl7 cl7VarA = bl7Var.a(oz7Var, tk7Var);
            cl7VarA.c();
            oz7Var.U0 = cl7VarA;
            if (oz7Var.M0) {
                tg tgVar = oz7Var.J0;
                boolean z3 = z2 && tgVar.h();
                rwc rwcVar = oz7Var.P0;
                if (rwcVar != null) {
                    simpleDraweeView.animate().cancel();
                    View view = oz7Var.S0;
                    if (z3) {
                        if (rwcVar.e) {
                            simpleDraweeView.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.5f).setDuration(100L).setInterpolator(tgVar.a.p());
                            view.animate().scaleX(0.8f).scaleY(0.8f).setDuration(100L).setInterpolator(tgVar.a.p());
                        } else {
                            simpleDraweeView.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(100L).setInterpolator(tgVar.a.p());
                            view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100L).setInterpolator(tgVar.a.p());
                        }
                    } else if (rwcVar.e) {
                        simpleDraweeView.setScaleX(0.8f);
                        simpleDraweeView.setScaleY(0.8f);
                        simpleDraweeView.setAlpha(0.5f);
                        view.setScaleX(0.8f);
                        view.setScaleY(0.8f);
                    } else {
                        simpleDraweeView.setScaleX(1.0f);
                        simpleDraweeView.setScaleY(1.0f);
                        simpleDraweeView.setAlpha(1.0f);
                        view.setScaleX(1.0f);
                        view.setScaleY(1.0f);
                    }
                }
            }
            if ((tk7Var instanceof mz) && !kpa.b(rwcVarI.c, tk7Var)) {
                bitmapDrawableB = oz7Var.L0.b(((mz) tk7Var).y0, false);
            }
            ((y66) simpleDraweeView.getHierarchy()).i(bitmapDrawableB, 1);
        }
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        return new oz7(LayoutInflater.from(viewGroup.getContext()).inflate(zrb.row_media_bar_selected, viewGroup, false), this.X, this.o, this.Y, this.y0, this.x0, this.w0);
    }

    @Override // defpackage.f6c
    public final void x(b7c b7cVar) {
        ((oz7) b7cVar).Q0.animate().cancel();
    }
}
