package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior;
import kotlin.coroutines.Continuation;
import one.me.calllist.ui.callinfo.CallLinkInfoScreen;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes.dex */
public final /* synthetic */ class ab1 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ CallLinkInfoScreen b;

    public /* synthetic */ ab1(CallLinkInfoScreen callLinkInfoScreen, int i) {
        this.a = i;
        this.b = callLinkInfoScreen;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        jue jueVar = jue.a;
        int i = 1;
        Continuation continuation = null;
        CallLinkInfoScreen callLinkInfoScreen = this.b;
        switch (this.a) {
            case 0:
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) obj;
                k77[] k77VarArr = CallLinkInfoScreen.F0;
                fm fmVar = new fm(coordinatorLayout.getContext());
                fmVar.setId(i1a.m);
                fmVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                fmVar.setBackground(null);
                fmVar.setStateListAnimator(null);
                k77[] k77VarArr2 = CallLinkInfoScreen.F0;
                ab1 ab1Var = new ab1(callLinkInfoScreen, i);
                n23 n23Var = new n23(fmVar.getContext());
                dm dmVar = new dm(-1, -2);
                dmVar.a = 19;
                n23Var.setLayoutParams(dmVar);
                n23Var.setTitleEnabled(false);
                ab1Var.invoke(n23Var);
                fmVar.addView(n23Var);
                coordinatorLayout.addView(fmVar);
                RecyclerView recyclerView = new RecyclerView(coordinatorLayout.getContext(), null);
                recyclerView.setId(i1a.k);
                nt3 nt3Var = new nt3(-1, -1);
                nt3Var.b(new AppBarLayout$ScrollingViewBehavior());
                recyclerView.setLayoutParams(nt3Var);
                recyclerView.getContext();
                recyclerView.setLayoutManager(new LinearLayoutManager());
                recyclerView.setAdapter(callLinkInfoScreen.D0);
                recyclerView.setItemAnimator(null);
                float f = 12;
                recyclerView.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), 0, a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(0 * dh4.c().getDisplayMetrics().density));
                recyclerView.j(new qtc(km4.y0.r(recyclerView), new rgc(15, callLinkInfoScreen), null, 12));
                coordinatorLayout.addView(recyclerView);
                OneMeButton oneMeButton = new OneMeButton(coordinatorLayout.getContext(), null);
                oneMeButton.setId(i1a.n);
                oneMeButton.setSize(v0a.c);
                oneMeButton.setMode(u0a.a);
                oneMeButton.setAppearance(s0a.a);
                nt3 nt3Var2 = new nt3(-1, -2);
                nt3Var2.c = 81;
                nt3Var2.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f));
                nt3Var2.setMarginEnd(a24.X(f * dh4.c().getDisplayMetrics().density));
                ((ViewGroup.MarginLayoutParams) nt3Var2).bottomMargin = a24.X(16 * dh4.c().getDisplayMetrics().density);
                ((ViewGroup.MarginLayoutParams) nt3Var2).topMargin = a24.X(8 * dh4.c().getDisplayMetrics().density);
                oneMeButton.setLayoutParams(nt3Var2);
                coordinatorLayout.addView(oneMeButton);
                urd.B(new c3(callLinkInfoScreen, continuation, 3), coordinatorLayout);
                break;
            default:
                n23 n23Var2 = (n23) obj;
                k77[] k77VarArr3 = CallLinkInfoScreen.F0;
                o8 o8Var = new o8(callLinkInfoScreen, 23);
                Toolbar toolbar = new Toolbar(n23Var2.getContext(), null);
                k23 k23Var = new k23(-1, -2);
                k23Var.a = 1;
                toolbar.setLayoutParams(k23Var);
                toolbar.setNavigationIcon((Drawable) null);
                toolbar.u(0, 0);
                o8Var.invoke(toolbar);
                n23Var2.addView(toolbar);
                o8 o8Var2 = new o8(callLinkInfoScreen, 24);
                LinearLayout linearLayout = new LinearLayout(n23Var2.getContext());
                linearLayout.setId(i1a.o);
                k23 k23Var2 = new k23(-1, -2);
                k23Var2.a = 2;
                ((FrameLayout.LayoutParams) k23Var2).bottomMargin = a24.X(16 * dh4.c().getDisplayMetrics().density);
                linearLayout.setLayoutParams(k23Var2);
                linearLayout.setOrientation(1);
                o8Var2.invoke(linearLayout);
                n23Var2.addView(linearLayout);
                break;
        }
        return jueVar;
    }
}
