package one.me.inappreview.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import defpackage.a06;
import defpackage.a24;
import defpackage.ac2;
import defpackage.bf3;
import defpackage.cic;
import defpackage.cyb;
import defpackage.d85;
import defpackage.dh4;
import defpackage.e85;
import defpackage.gz3;
import defpackage.hq0;
import defpackage.hr1;
import defpackage.hw9;
import defpackage.ic3;
import defpackage.j5a;
import defpackage.k5a;
import defpackage.k77;
import defpackage.khb;
import defpackage.km4;
import defpackage.l5a;
import defpackage.m5a;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.nte;
import defpackage.oc4;
import defpackage.p23;
import defpackage.r7e;
import defpackage.s59;
import defpackage.s9;
import defpackage.urd;
import defpackage.wn6;
import defpackage.xz;
import defpackage.yq4;
import defpackage.zu4;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.richvector.EnhancedVectorDrawable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lone/me/inappreview/ui/FakeInAppReviewBottomSheet;", "Lone/me/sdk/bottomsheet/BottomSheetWidget;", "<init>", "()V", "in-app-review_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class FakeInAppReviewBottomSheet extends BottomSheetWidget {
    public static final /* synthetic */ k77[] L0 = {new khb(FakeInAppReviewBottomSheet.class, "rateView", "getRateView()Landroidx/constraintlayout/widget/ConstraintLayout;", 0), wn6.e(m7c.a, FakeInAppReviewBottomSheet.class, "thankView", "getThankView()Landroid/widget/FrameLayout;", 0)};
    public final n0c C0;
    public final n0c D0;
    public final ShapeDrawable E0;
    public final ShapeDrawable F0;
    public final ShapeDrawable G0;
    public final ShapeDrawable H0;
    public final r7e I0;
    public final oc4 J0;
    public boolean K0;

    public FakeInAppReviewBottomSheet() {
        super(null, 1, 0 == true ? 1 : 0);
        this.C0 = viewBinding(k5a.a);
        this.D0 = viewBinding(k5a.h);
        float[] fArr = {dh4.c().getDisplayMetrics().density * 50.0f, dh4.c().getDisplayMetrics().density * 50.0f, dh4.c().getDisplayMetrics().density * 50.0f, dh4.c().getDisplayMetrics().density * 50.0f, dh4.c().getDisplayMetrics().density * 50.0f, dh4.c().getDisplayMetrics().density * 50.0f, dh4.c().getDisplayMetrics().density * 50.0f, dh4.c().getDisplayMetrics().density * 50.0f};
        this.E0 = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        shapeDrawable.getPaint().setStyle(Paint.Style.STROKE);
        shapeDrawable.getPaint().setStrokeWidth(dh4.c().getDisplayMetrics().density * 1.0f);
        this.F0 = shapeDrawable;
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        shapeDrawable2.getPaint().setColor(-16611745);
        this.G0 = shapeDrawable2;
        this.H0 = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        this.I0 = new r7e(new gz3(8, this));
        this.J0 = new oc4(18, this);
        this.K0 = true;
    }

    @Override // one.me.sdk.bottomsheet.BottomSheetWidget
    public final View w0(LayoutInflater layoutInflater, FrameLayout frameLayout) {
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        ConstraintLayout constraintLayout = new ConstraintLayout(getContext());
        constraintLayout.setId(k5a.a);
        AppCompatImageView appCompatImageView = new AppCompatImageView(constraintLayout.getContext(), null);
        appCompatImageView.setId(k5a.b);
        appCompatImageView.setImageDrawable(appCompatImageView.getContext().getPackageManager().getApplicationIcon(appCompatImageView.getContext().getApplicationInfo()));
        float f = 44;
        constraintLayout.addView(appCompatImageView, a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f));
        AppCompatTextView appCompatTextView = new AppCompatTextView(constraintLayout.getContext(), null);
        appCompatTextView.setId(k5a.g);
        nte.c.b(appCompatTextView, yq4.b);
        appCompatTextView.setText(cic.b3);
        s59 s59Var = km4.y0;
        appCompatTextView.setTextColor(s59Var.r(appCompatTextView).getText().e);
        constraintLayout.addView(appCompatTextView, -2, -2);
        AppCompatTextView appCompatTextView2 = new AppCompatTextView(constraintLayout.getContext(), null);
        appCompatTextView2.setId(k5a.f);
        nte.j.b(appCompatTextView2, yq4.b);
        appCompatTextView2.setText(m5a.d);
        appCompatTextView2.setTextColor(s59Var.r(appCompatTextView2).getText().h);
        constraintLayout.addView(appCompatTextView2, -2, -2);
        AppCompatTextView appCompatTextView3 = new AppCompatTextView(constraintLayout.getContext(), null);
        appCompatTextView3.setId(k5a.c);
        appCompatTextView3.setGravity(17);
        appCompatTextView3.setBackground(new RippleDrawable(ColorStateList.valueOf(s59Var.r(appCompatTextView3).c().a.b), this.F0, this.E0));
        appCompatTextView3.setText(m5a.b);
        appCompatTextView3.setTextColor(-16611745);
        a24.Z(appCompatTextView3, 300L, new d85(this, 0));
        constraintLayout.addView(appCompatTextView3, 0, a24.X(dh4.c().getDisplayMetrics().density * f));
        AppCompatTextView appCompatTextView4 = new AppCompatTextView(constraintLayout.getContext(), null);
        appCompatTextView4.setId(k5a.e);
        appCompatTextView4.setGravity(17);
        appCompatTextView4.setBackground(this.H0);
        appCompatTextView4.setTextColor(s59Var.r(appCompatTextView4).getText().h);
        appCompatTextView4.setText(m5a.c);
        constraintLayout.addView(appCompatTextView4, 0, a24.X(f * dh4.c().getDisplayMetrics().density));
        Context context = constraintLayout.getContext();
        cyb cybVar = new cyb(context);
        cybVar.K0 = -1;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < 5) {
            ImageView imageView = new ImageView(context);
            imageView.setId(View.generateViewId());
            int i2 = i + 1;
            imageView.setContentDescription(imageView.getResources().getQuantityString(l5a.b, i2, Integer.valueOf(i2)));
            imageView.setImageDrawable(new EnhancedVectorDrawable(context, j5a.c));
            imageView.setOnClickListener(new ic3(i, 2, cybVar));
            urd.B(new ac2(3, null, 4), imageView);
            float f2 = 28;
            cybVar.addView(imageView, a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density));
            arrayList.add(imageView);
            i = i2;
            appCompatTextView3 = appCompatTextView3;
        }
        AppCompatTextView appCompatTextView5 = appCompatTextView3;
        bf3 bf3VarP = a06.p(cybVar);
        Iterator it = arrayList.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                p23.G();
                throw null;
            }
            ImageView imageView2 = (ImageView) next;
            if (i3 == 0) {
                int id = imageView2.getId();
                bf3VarP.d(id, 6, 0, 6);
                bf3VarP.d(id, 7, ((ImageView) arrayList.get(1)).getId(), 6);
                bf3VarP.g(id).d.V = 1;
            } else if (i3 == arrayList.size() - 1) {
                int id2 = imageView2.getId();
                bf3VarP.d(id2, 6, ((ImageView) arrayList.get(i3 - 1)).getId(), 7);
                bf3VarP.d(id2, 7, 0, 7);
            } else {
                int id3 = imageView2.getId();
                bf3VarP.d(id3, 6, ((ImageView) arrayList.get(i3 - 1)).getId(), 7);
                bf3VarP.d(id3, 7, ((ImageView) arrayList.get(i4)).getId(), 6);
            }
            i3 = i4;
        }
        bf3VarP.a(cybVar);
        cybVar.setContentDescription(cybVar.getResources().getQuantityString(l5a.a, 5, Integer.valueOf(cybVar.getSelected()), 5));
        cybVar.setId(k5a.d);
        cybVar.setOnSelectListener(new xz(appCompatTextView4, this, frameLayout2, 9));
        constraintLayout.addView(cybVar, -1, -2);
        urd.B(new e85(this, appCompatTextView, appCompatTextView2, appCompatTextView4, cybVar, null), constraintLayout);
        bf3 bf3VarP2 = a06.p(constraintLayout);
        int id4 = appCompatImageView.getId();
        bf3VarP2.d(id4, 3, 0, 3);
        float f3 = 24;
        hr1.q(f3, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP2, 3, id4, 4));
        bf3VarP2.d(id4, 6, 0, 6);
        new hw9(bf3VarP2, 6, id4, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f3));
        int id5 = appCompatTextView.getId();
        bf3VarP2.d(id5, 3, appCompatImageView.getId(), 3);
        bf3VarP2.d(id5, 6, appCompatImageView.getId(), 7);
        hw9 hw9Var = new hw9(bf3VarP2, 6, id5, 4);
        float f4 = 12;
        hw9Var.e(a24.X(dh4.c().getDisplayMetrics().density * f4));
        int id6 = appCompatTextView2.getId();
        bf3VarP2.d(id6, 3, appCompatTextView.getId(), 4);
        new hw9(bf3VarP2, 3, id6, 4).e(a24.X(4 * dh4.c().getDisplayMetrics().density));
        bf3VarP2.d(id6, 6, appCompatImageView.getId(), 7);
        new hw9(bf3VarP2, 6, id6, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f4));
        int id7 = cybVar.getId();
        bf3VarP2.d(id7, 3, appCompatTextView2.getId(), 4);
        float f5 = 40;
        hr1.q(f5, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP2, 3, id7, 4));
        bf3VarP2.d(id7, 6, 0, 6);
        float f6 = 20;
        hr1.q(f6, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP2, 6, id7, 4));
        bf3VarP2.d(id7, 7, 0, 7);
        new hw9(bf3VarP2, 7, id7, 4).e(a24.X(f6 * dh4.c().getDisplayMetrics().density));
        int id8 = appCompatTextView5.getId();
        bf3VarP2.d(id8, 3, cybVar.getId(), 4);
        hr1.q(f5, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP2, 3, id8, 4));
        bf3VarP2.d(id8, 6, 0, 6);
        new hw9(bf3VarP2, 6, id8, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f4));
        bf3VarP2.d(id8, 7, appCompatTextView4.getId(), 6);
        float f7 = 8;
        hr1.q(f7, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP2, 7, id8, 4));
        bf3VarP2.d(id8, 4, 0, 4);
        new hw9(bf3VarP2, 4, id8, 4).e(a24.X(dh4.c().getDisplayMetrics().density * f3));
        int id9 = appCompatTextView4.getId();
        bf3VarP2.d(id9, 3, cybVar.getId(), 4);
        new hw9(bf3VarP2, 3, id9, 4).e(a24.X(f5 * dh4.c().getDisplayMetrics().density));
        bf3VarP2.d(id9, 6, appCompatTextView5.getId(), 7);
        hr1.q(f7, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP2, 6, id9, 4));
        bf3VarP2.d(id9, 7, 0, 7);
        hr1.q(f4, dh4.c().getDisplayMetrics().density, new hw9(bf3VarP2, 7, id9, 4));
        bf3VarP2.d(id9, 4, 0, 4);
        new hw9(bf3VarP2, 4, id9, 4).e(a24.X(f3 * dh4.c().getDisplayMetrics().density));
        bf3VarP2.a(constraintLayout);
        frameLayout2.addView(constraintLayout);
        hq0 hq0Var = new hq0(this, new zu4(frameLayout2, 6, this));
        if (getRouter() != null) {
            getRouter().a(hq0Var);
        } else {
            addLifecycleListener(new s9(this, hq0Var, 4));
        }
        return frameLayout2;
    }
}
