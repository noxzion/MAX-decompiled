package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.Iterator;
import java.util.List;
import one.me.sdk.contextmenu.popup.ContextMenuPopupWindow;

/* loaded from: classes2.dex */
public final class yq3 extends FrameLayout implements mhe {
    public final /* synthetic */ ContextMenuPopupWindow a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq3(ContextMenuPopupWindow contextMenuPopupWindow, LayoutInflater layoutInflater, Context context) {
        boolean z;
        super(context);
        this.a = contextMenuPopupWindow;
        boolean z2 = true;
        setClickable(true);
        a24.Z(this, 300L, new d5(24, contextMenuPopupWindow));
        k77[] k77VarArr = ContextMenuPopupWindow.y0;
        contextMenuPopupWindow.getClass();
        b1b b1bVar = new b1b(layoutInflater.getContext(), contextMenuPopupWindow.m0());
        b1bVar.setId(ContextMenuPopupWindow.z0);
        Bundle bundle = contextMenuPopupWindow.getArgs().getBundle("actions");
        List listF = bundle != null ? kjd.f(bundle) : null;
        List list = hw4.a;
        listF = listF == null ? list : listF;
        if (listF.isEmpty()) {
            z = false;
        } else {
            Iterator it = listF.iterator();
            while (it.hasNext()) {
                if (((pq3) it.next()).d != null) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        mge mgeVar = (mge) ((Parcelable) ek8.E(contextMenuPopupWindow.getArgs(), "header", mge.class));
        int i = -1;
        int i2 = -2;
        if (mgeVar != null) {
            xq3 xq3Var = new xq3(mgeVar, contextMenuPopupWindow, b1bVar.getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            float f = 12;
            layoutParams.topMargin = a24.X(dh4.c().getDisplayMetrics().density * f);
            layoutParams.bottomMargin = a24.X(dh4.c().getDisplayMetrics().density * f);
            layoutParams.setMarginStart(a24.X(dh4.c().getDisplayMetrics().density * f));
            layoutParams.setMarginEnd(a24.X(f * dh4.c().getDisplayMetrics().density));
            b1bVar.addView(xq3Var, layoutParams);
        }
        Bundle bundle2 = contextMenuPopupWindow.getArgs().getBundle("actions");
        List listF2 = bundle2 != null ? kjd.f(bundle2) : null;
        for (pq3 pq3Var : listF2 != null ? listF2 : list) {
            a1b a1bVar = new a1b(b1bVar.getContext(), contextMenuPopupWindow.m0());
            mge mgeVar2 = pq3Var.b;
            Integer num = pq3Var.d;
            boolean z3 = num != null ? z2 : false;
            int i3 = i2;
            int i4 = i;
            a1bVar.c(a1bVar, mgeVar2, pq3Var.c, z3, z);
            a1bVar.b(num, pq3Var.e);
            a24.Z(a1bVar, 300L, new ub(contextMenuPopupWindow, 21, pq3Var));
            b1bVar.addView(a1bVar, i4, i3);
            i2 = i3;
            i = i4;
            z2 = true;
        }
        addView(b1bVar, new FrameLayout.LayoutParams(a24.X(250 * dh4.c().getDisplayMetrics().density), i2, 51));
        onThemeChanged(ContextMenuPopupWindow.l0(contextMenuPopupWindow));
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        ContextMenuPopupWindow contextMenuPopupWindow = this.a;
        if (contextMenuPopupWindow.getArgs().getBoolean("dim")) {
            setBackgroundColor(ContextMenuPopupWindow.l0(contextMenuPopupWindow).b().d);
        }
    }
}
