package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior;
import one.me.settings.SettingsListScreen;

/* loaded from: classes2.dex */
public final /* synthetic */ class x7d implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ SettingsListScreen b;

    public /* synthetic */ x7d(SettingsListScreen settingsListScreen, int i) {
        this.a = i;
        this.b = settingsListScreen;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        int i = 1;
        jue jueVar = jue.a;
        SettingsListScreen settingsListScreen = this.b;
        switch (this.a) {
            case 0:
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) obj;
                k77[] k77VarArr = SettingsListScreen.D0;
                fm fmVar = new fm(coordinatorLayout.getContext());
                fmVar.setId(yaa.g);
                fmVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                urd.B(new zi9(3, null, 1), fmVar);
                settingsListScreen.A0 = fmVar;
                fmVar.setLiftOnScroll(true);
                n23 n23Var = new n23(fmVar.getContext());
                n23Var.setId(yaa.e);
                dm dmVar = new dm(-1, -2);
                dmVar.a = 19;
                n23Var.setLayoutParams(dmVar);
                n23Var.setTitleEnabled(false);
                x7d x7dVar = new x7d(settingsListScreen, i);
                Toolbar toolbar = new Toolbar(n23Var.getContext(), null);
                toolbar.setId(yaa.h);
                k23 k23Var = new k23(-1, -2);
                k23Var.a = 1;
                toolbar.setLayoutParams(k23Var);
                toolbar.setNavigationIcon((Drawable) null);
                toolbar.u(0, 0);
                x7dVar.invoke(toolbar);
                n23Var.addView(toolbar);
                n23Var.addView(new v9d(n23Var.getContext()));
                fmVar.addView(n23Var);
                coordinatorLayout.addView(fmVar);
                RecyclerView recyclerViewN0 = settingsListScreen.n0(24);
                nt3 nt3Var = new nt3(-1, -1);
                nt3Var.b(new AppBarLayout$ScrollingViewBehavior());
                recyclerViewN0.setLayoutParams(nt3Var);
                recyclerViewN0.setPaddingRelative(recyclerViewN0.getPaddingStart(), recyclerViewN0.getPaddingTop(), recyclerViewN0.getPaddingEnd(), a24.X(12 * dh4.c().getDisplayMetrics().density));
                recyclerViewN0.setClipToPadding(false);
                recyclerViewN0.setItemAnimator(null);
                recyclerViewN0.setClipChildren(false);
                recyclerViewN0.j(new iq(9));
                recyclerViewN0.j(new iq(10));
                coordinatorLayout.addView(recyclerViewN0);
                break;
            case 1:
                Toolbar toolbar2 = (Toolbar) obj;
                k77[] k77VarArr2 = SettingsListScreen.D0;
                nea neaVar = new nea(toolbar2.getContext(), 6);
                neaVar.setId(yaa.i);
                neaVar.setForm(fea.a);
                neaVar.setRightActions(new aea(null, new gea(phc.G, new x7d(settingsListScreen, 2))));
                neaVar.setLeftActions(new zda(new gea(phc.M1, new u1c(8))));
                toolbar2.addView(neaVar);
                break;
            default:
                k77[] k77VarArr3 = SettingsListScreen.D0;
                v4d v4dVarP0 = settingsListScreen.p0();
                Long lT = v4dVarP0.t();
                if (lT != null) {
                    taf.o(v4dVarP0.B0, new p8d(lT.longValue()));
                    break;
                }
                break;
        }
        return jueVar;
    }
}
