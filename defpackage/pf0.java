package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.RectShape;
import android.text.TextPaint;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import kotlin.coroutines.Continuation;
import one.me.android.MainActivity;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;
import one.me.sdk.messagewrite.recordcontrols.RecordControlsWidget;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class pf0 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pf0(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.X) {
            case 0:
                pf0 pf0Var = new pf0((qf0) this.Y, (Continuation) obj3, 0);
                jue jueVar = jue.a;
                pf0Var.o(jueVar);
                return jueVar;
            case 1:
                pf0 pf0Var2 = new pf0(3, (Continuation) obj3, 1);
                pf0Var2.Y = (ku0) obj;
                jue jueVar2 = jue.a;
                pf0Var2.o(jueVar2);
                return jueVar2;
            case 2:
                pf0 pf0Var3 = new pf0(3, (Continuation) obj3, 2);
                pf0Var3.Y = (AppCompatTextView) obj;
                jue jueVar3 = jue.a;
                pf0Var3.o(jueVar3);
                return jueVar3;
            case 3:
                pf0 pf0Var4 = new pf0(3, (Continuation) obj3, 3);
                pf0Var4.Y = (az1) obj;
                jue jueVar4 = jue.a;
                pf0Var4.o(jueVar4);
                return jueVar4;
            case 4:
                pf0 pf0Var5 = new pf0(3, (Continuation) obj3, 4);
                pf0Var5.Y = (CoordinatorLayout) obj;
                jue jueVar5 = jue.a;
                pf0Var5.o(jueVar5);
                return jueVar5;
            case 5:
                pf0 pf0Var6 = new pf0((ht4) this.Y, (Continuation) obj3, 5);
                jue jueVar6 = jue.a;
                pf0Var6.o(jueVar6);
                return jueVar6;
            case 6:
                pf0 pf0Var7 = new pf0(3, (Continuation) obj3, 6);
                pf0Var7.Y = (ConstraintLayout) obj;
                jue jueVar7 = jue.a;
                pf0Var7.o(jueVar7);
                return jueVar7;
            case 7:
                pf0 pf0Var8 = new pf0(3, (Continuation) obj3, 7);
                pf0Var8.Y = (EndlessRecyclerView2) obj;
                jue jueVar8 = jue.a;
                pf0Var8.o(jueVar8);
                return jueVar8;
            case 8:
                pf0 pf0Var9 = new pf0((MainActivity) this.Y, (Continuation) obj3, 8);
                jue jueVar9 = jue.a;
                pf0Var9.o(jueVar9);
                return jueVar9;
            case 9:
                pf0 pf0Var10 = new pf0(3, (Continuation) obj3, 9);
                pf0Var10.Y = (flb) obj;
                jue jueVar10 = jue.a;
                pf0Var10.o(jueVar10);
                return jueVar10;
            case 10:
                pf0 pf0Var11 = new pf0(3, (Continuation) obj3, 10);
                pf0Var11.Y = (ImageView) obj;
                jue jueVar11 = jue.a;
                pf0Var11.o(jueVar11);
                return jueVar11;
            case 11:
                pf0 pf0Var12 = new pf0((dna) this.Y, (Continuation) obj3, 11);
                jue jueVar12 = jue.a;
                pf0Var12.o(jueVar12);
                return jueVar12;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                pf0 pf0Var13 = new pf0(3, (Continuation) obj3, 12);
                pf0Var13.Y = (a1b) obj;
                jue jueVar13 = jue.a;
                pf0Var13.o(jueVar13);
                return jueVar13;
            case 13:
                pf0 pf0Var14 = new pf0((RecordControlsWidget) this.Y, (Continuation) obj3, 13);
                jue jueVar14 = jue.a;
                pf0Var14.o(jueVar14);
                return jueVar14;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                pf0 pf0Var15 = new pf0(3, (Continuation) obj3, 14);
                pf0Var15.Y = (z0b) obj;
                jue jueVar15 = jue.a;
                pf0Var15.o(jueVar15);
                return jueVar15;
            default:
                pf0 pf0Var16 = new pf0((l7c) this.Y, (Continuation) obj3, 15);
                jue jueVar16 = jue.a;
                pf0Var16.o(jueVar16);
                return jueVar16;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        s59 s59Var = km4.y0;
        jue jueVar = jue.a;
        switch (this.X) {
            case 0:
                wx3.H(obj);
                qf0 qf0Var = (qf0) this.Y;
                qf0Var.a.unregisterActivityLifecycleCallbacks(qf0Var.f);
                break;
            case 1:
                wx3.H(obj);
                ku0 ku0Var = (ku0) this.Y;
                TextPaint textPaint = ku0Var.C0;
                s59Var.r(ku0Var);
                textPaint.setColor(-1);
                ku0Var.A0.setColor(s59Var.r(ku0Var).a().a(true).a.a.a);
                ku0Var.B0.setColor(s59Var.r(ku0Var).a().a(true).a.a.c);
                ov6 ov6Var = ku0Var.K0;
                if (ov6Var != null) {
                    ov6Var.b = new int[]{s59Var.r(ku0Var).d().f.b, s59Var.r(ku0Var).d().f.a};
                    break;
                }
                break;
            case 2:
                wx3.H(obj);
                AppCompatTextView appCompatTextView = (AppCompatTextView) this.Y;
                appCompatTextView.setTextColor(s59Var.r(appCompatTextView).getText().h);
                break;
            case 3:
                wx3.H(obj);
                az1 az1Var = (az1) this.Y;
                az1Var.setBackgroundColor(s59Var.r(az1Var).a().d().a.a);
                break;
            case 4:
                wx3.H(obj);
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.Y;
                coordinatorLayout.setBackgroundColor(s59Var.r(coordinatorLayout).b().h);
                break;
            case 5:
                wx3.H(obj);
                int i = ht4.L0;
                ImageView imageView = (ImageView) ((ht4) this.Y).a;
                int i2 = s59Var.r(imageView).c().a.f;
                ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                shapeDrawable.getPaint().setColor(-1);
                imageView.setBackground(new RippleDrawable(ColorStateList.valueOf(i2), null, shapeDrawable));
                break;
            case 6:
                wx3.H(obj);
                ConstraintLayout constraintLayout = (ConstraintLayout) this.Y;
                constraintLayout.setBackgroundColor(s59Var.r(constraintLayout).b().h);
                break;
            case 7:
                wx3.H(obj);
                EndlessRecyclerView2 endlessRecyclerView2 = (EndlessRecyclerView2) this.Y;
                endlessRecyclerView2.setBackgroundColor(s59Var.r(endlessRecyclerView2).b().k);
                km4.d(s59Var.n(endlessRecyclerView2.getContext()), endlessRecyclerView2);
                endlessRecyclerView2.Y();
                break;
            case 8:
                wx3.H(obj);
                w71 w71Var = ((MainActivity) this.Y).a1;
                if (w71Var != null) {
                    w71Var.j();
                    break;
                }
                break;
            case 9:
                wx3.H(obj);
                flb flbVar = (flb) this.Y;
                flbVar.setBackgroundColor(s59Var.r(flbVar).a().d().a.a);
                break;
            case 10:
                wx3.H(obj);
                ImageView imageView2 = (ImageView) this.Y;
                imageView2.setImageTintList(ColorStateList.valueOf(s59Var.r(imageView2).getIcon().f));
                imageView2.setBackgroundColor(s59Var.r(imageView2).b().a.g);
                break;
            case 11:
                wx3.H(obj);
                dna dnaVar = (dna) this.Y;
                dnaVar.a.unregisterActivityLifecycleCallbacks(dnaVar.c);
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                wx3.H(obj);
                a1b a1bVar = (a1b) this.Y;
                int i3 = a1bVar.getCurrentTheme().c().a.c;
                ShapeDrawable shapeDrawable2 = new ShapeDrawable(new RectShape());
                shapeDrawable2.getPaint().setColor(a1bVar.getCurrentTheme().b().f);
                a1bVar.setBackground(new RippleDrawable(ColorStateList.valueOf(i3), shapeDrawable2, null));
                break;
            case 13:
                wx3.H(obj);
                k77[] k77VarArr = RecordControlsWidget.m1;
                RecordControlsWidget recordControlsWidget = (RecordControlsWidget) this.Y;
                if (!(recordControlsWidget.L0().B0.a.getValue() instanceof m3c)) {
                    GradientDrawable gradientDrawableM0 = recordControlsWidget.M0();
                    s59Var.r(recordControlsWidget.x0()).b().a.getClass();
                    gradientDrawableM0.setColor(r1g.G(-16745729, 0.08f));
                    break;
                } else {
                    GradientDrawable gradientDrawableM02 = recordControlsWidget.M0();
                    s59Var.r(recordControlsWidget.E0());
                    gradientDrawableM02.setColor(-16745729);
                    break;
                }
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                wx3.H(obj);
                z0b z0bVar = (z0b) this.Y;
                s59Var.r(z0bVar);
                z0bVar.setBackground(new ColorDrawable(-1728053248));
                break;
            default:
                wx3.H(obj);
                ((g37) ((l7c) this.Y).a).cancel(null);
                break;
        }
        return jueVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pf0(Object obj, Continuation continuation, int i) {
        super(3, continuation);
        this.X = i;
        this.Y = obj;
    }
}
