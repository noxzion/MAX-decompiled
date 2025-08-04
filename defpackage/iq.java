package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes.dex */
public final class iq extends l6c {
    public final /* synthetic */ int a;

    public /* synthetic */ iq(int i) {
        this.a = i;
    }

    @Override // defpackage.l6c
    public final void f(Rect rect, View view, RecyclerView recyclerView, x6c x6cVar) {
        int iR;
        switch (this.a) {
            case 0:
                recyclerView.getClass();
                int iR2 = RecyclerView.R(view);
                f6c adapter = recyclerView.getAdapter();
                tp0 tp0Var = null;
                Integer numValueOf = adapter != null ? Integer.valueOf(adapter.j()) : null;
                if (iR2 != -1 && numValueOf != null) {
                    view.setClipToOutline(true);
                    if (iR2 == 0) {
                        tp0Var = new tp0(1, dh4.c().getDisplayMetrics().density * 16.0f);
                    } else if (iR2 == numValueOf.intValue() - 1) {
                        tp0Var = new tp0(0, dh4.c().getDisplayMetrics().density * 16.0f);
                    }
                    view.setOutlineProvider(tp0Var);
                    break;
                }
                break;
            case 1:
                float f = 4;
                rect.top = a24.X(dh4.c().getDisplayMetrics().density * f);
                rect.bottom = a24.X(f * dh4.c().getDisplayMetrics().density);
                break;
            case 2:
                recyclerView.getClass();
                int iR3 = RecyclerView.R(view);
                if (!xy6.w(view)) {
                    rect.left = a24.X((iR3 == 0 ? 16 : 8) * dh4.c().getDisplayMetrics().density);
                    break;
                } else {
                    rect.right = a24.X((iR3 == 0 ? 16 : 8) * dh4.c().getDisplayMetrics().density);
                    break;
                }
            case 3:
                b7c b7cVarT = recyclerView.T(view);
                if (b7cVarT != null) {
                    int i = b7cVarT.Y;
                    if (i == f2a.a || i == f2a.b || i == f2a.u || i == f2a.v) {
                        float f2 = 6;
                        rect.set(a24.X(dh4.c().getDisplayMetrics().density * f2), 0, a24.X(f2 * dh4.c().getDisplayMetrics().density), 0);
                        break;
                    }
                }
                break;
            case 4:
                recyclerView.getClass();
                int iR4 = RecyclerView.R(view);
                rect.set((iR4 == -1 || iR4 == 0) ? 0 : a24.X(8 * dh4.c().getDisplayMetrics().density), a24.X(24 * dh4.c().getDisplayMetrics().density), rect.right, 0);
                break;
            case 5:
                super.f(rect, view, recyclerView, x6cVar);
                f6c adapter2 = recyclerView.getAdapter();
                if (adapter2 != null && (iR = RecyclerView.R(view)) > 0) {
                    int iL = adapter2.l(iR);
                    if ((iL == p2a.m || iL == p2a.s) && adapter2.l(iR - 1) == u5a.c) {
                        rect.top = a24.X(10 * dh4.c().getDisplayMetrics().density);
                        break;
                    }
                }
                break;
            case 6:
                recyclerView.getClass();
                int iR5 = RecyclerView.R(view);
                f6c adapter3 = recyclerView.getAdapter();
                Integer numValueOf2 = adapter3 != null ? Integer.valueOf(adapter3.j()) : null;
                if (iR5 != -1 && numValueOf2 != null) {
                    rect.top = iR5 == 0 ? a24.X(16 * dh4.c().getDisplayMetrics().density) : 0;
                    float f3 = 12;
                    rect.left = a24.X(dh4.c().getDisplayMetrics().density * f3);
                    rect.right = a24.X(f3 * dh4.c().getDisplayMetrics().density);
                    rect.bottom = iR5 == numValueOf2.intValue() + (-1) ? a24.X(16 * dh4.c().getDisplayMetrics().density) : 0;
                    break;
                }
                break;
            case 7:
                recyclerView.getClass();
                int iR6 = RecyclerView.R(view);
                f6c adapter4 = recyclerView.getAdapter();
                Integer numValueOf3 = adapter4 != null ? Integer.valueOf(adapter4.j()) : null;
                if (iR6 != -1 && numValueOf3 != null) {
                    rect.top = iR6 == 0 ? a24.X(16 * dh4.c().getDisplayMetrics().density) : 0;
                    break;
                }
                break;
            case 8:
                f6c adapter5 = recyclerView.getAdapter();
                if (adapter5 != null) {
                    if (RecyclerView.R(view) != adapter5.j() - 1) {
                    }
                    rect.left = a24.X(4 * dh4.c().getDisplayMetrics().density);
                    rect.top = a24.X(8 * dh4.c().getDisplayMetrics().density);
                    rect.right = a24.X(4 * dh4.c().getDisplayMetrics().density);
                    rect.bottom = a24.X(16 * dh4.c().getDisplayMetrics().density);
                    break;
                }
                break;
            case 9:
                recyclerView.getClass();
                if (RecyclerView.R(view) != -1 && (view instanceof OneMeButton)) {
                    rect.set(rect.left, a24.X(16 * dh4.c().getDisplayMetrics().density), rect.right, rect.bottom);
                    break;
                }
                break;
            default:
                recyclerView.getClass();
                int iR7 = RecyclerView.R(view);
                if (iR7 != -1 && iR7 != 0 && (view instanceof AppCompatTextView)) {
                    rect.set(rect.left, a24.X(12 * dh4.c().getDisplayMetrics().density), rect.right, rect.bottom);
                    break;
                }
                break;
        }
    }
}
