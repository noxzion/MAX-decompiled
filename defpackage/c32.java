package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class c32 extends LinearLayout implements mhe {
    public final tj2 a;
    public final AppCompatTextView b;
    public b32 c;
    public final mr5 o;

    public c32(Context context, ExecutorService executorService) {
        super(context, null);
        tj2 tj2Var = new tj2(context);
        this.a = tj2Var;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context, null);
        appCompatTextView.setText(d8.u(appCompatTextView.getContext(), ky9.a));
        nte.i.b(appCompatTextView, yq4.b);
        s59 s59Var = km4.y0;
        appCompatTextView.setTextColor(s59Var.r(appCompatTextView).getText().e);
        this.b = appCompatTextView;
        mr5 mr5Var = new mr5(new a32(this), executorService, 4);
        this.o = mr5Var;
        RecyclerView recyclerView = new RecyclerView(context, null);
        recyclerView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        recyclerView.setAdapter(mr5Var);
        recyclerView.setItemAnimator(null);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager();
        linearLayoutManager.o1(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.j(new iq(2));
        setOrientation(1);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        tj2Var.setClipToOutline(true);
        tj2Var.setOutlineProvider(new tp0(1, dh4.c().getDisplayMetrics().density * 16.0f));
        Integer numValueOf = Integer.valueOf(s59Var.r(this).b().f);
        float f = 16;
        setBackground(swb.L(numValueOf, null, null, a24.X(dh4.c().getDisplayMetrics().density * f)));
        setPaddingRelative(0, 0, 0, a24.X(dh4.c().getDisplayMetrics().density * f));
        addView(tj2Var, new LinearLayout.LayoutParams(-1, a24.X(220 * dh4.c().getDisplayMetrics().density)));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMarginStart(a24.X(f * dh4.c().getDisplayMetrics().density));
        layoutParams.topMargin = a24.X(12 * dh4.c().getDisplayMetrics().density);
        layoutParams.bottomMargin = a24.X(8 * dh4.c().getDisplayMetrics().density);
        addView(appCompatTextView, layoutParams);
        addView(recyclerView);
    }

    private final void setSelectedBackground(Drawable drawable) {
        this.a.setBackgroundPreview(drawable);
    }

    public final void a(sj2 sj2Var) {
        tj2 tj2Var = this.a;
        tj2Var.getClass();
        sw8 sw8Var = sj2Var.e;
        i22 i22Var = sj2Var.a;
        xm8 xm8Var = sj2Var.c;
        qs8 qs8VarC = sw8.c(sw8Var, i22Var, xm8Var, true);
        xm8 xm8Var2 = sj2Var.b;
        qs8 qs8VarC2 = sw8.c(sw8Var, i22Var, xm8Var2, true);
        vfe vfeVar = tj2Var.a;
        if (qs8VarC2 != null) {
            vfeVar.setTextMessageLayout(qs8VarC2);
        }
        on8 on8Var = tj2Var.c;
        vfeVar.setBackground(on8Var);
        o1b o1bVar = xm8Var2.X;
        o1bVar.f();
        vfeVar.g(o1bVar.k, false);
        vfe vfeVar2 = tj2Var.b;
        if (qs8VarC != null) {
            vfeVar2.setTextMessageLayout(qs8VarC);
        }
        on8 on8Var2 = tj2Var.o;
        vfeVar2.setBackground(on8Var2);
        vfeVar2.setDateViewStatus(sj2Var.d);
        o1b o1bVar2 = xm8Var.X;
        o1bVar2.f();
        vfeVar2.g(o1bVar2.k, false);
        jo2 jo2Var = sj2Var.f;
        int[] iArr = jo2Var.c().a.l;
        on8Var.getClass();
        k77[] k77VarArr = on8.z;
        on8Var.u.o1(on8Var, k77VarArr[0], iArr);
        vfeVar.setDateTextColor(jo2Var.c().b.f);
        vfeVar.setTextMessageColors(jo2Var.a(true));
        vfeVar.getBackground().invalidateSelf();
        vfeVar.requestLayout();
        int[] iArr2 = jo2Var.f().a.l;
        on8Var2.getClass();
        on8Var2.v.o1(on8Var2, k77VarArr[1], iArr2);
        vfeVar2.setDateTextColor(jo2Var.f().b.f);
        vfeVar2.setTextMessageColors(jo2Var.f());
        vfeVar2.getBackground().invalidateSelf();
        vfeVar2.requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c = null;
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        Drawable background = getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(pdaVar.b().f);
        }
        this.b.setTextColor(pdaVar.getText().e);
        km4.d(km4.y0.n(getContext()), this);
    }

    public final void setBackgroundSelectedListener(b32 b32Var) {
        this.c = b32Var;
    }

    public final void setThemeItems(List<g32> list) {
        Object next;
        this.o.E(list);
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Boolean bool = ((g32) next).a;
            if (bool != null ? bool.booleanValue() : false) {
                break;
            }
        }
        g32 g32Var = (g32) next;
        setSelectedBackground(g32Var != null ? g32Var.c : null);
    }
}
