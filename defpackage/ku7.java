package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes2.dex */
public final class ku7 extends l6c {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;
    public final Object o;

    public /* synthetic */ ku7(rb9 rb9Var, rb9 rb9Var2, rb9 rb9Var3, int i) {
        this.a = i;
        this.b = rb9Var;
        this.c = rb9Var2;
        this.o = rb9Var3;
    }

    public static Integer i(RecyclerView recyclerView, int i) {
        f6c adapter = recyclerView.getAdapter();
        if (adapter != null) {
            return Integer.valueOf(adapter.l(i));
        }
        return null;
    }

    @Override // defpackage.l6c
    public void f(Rect rect, View view, RecyclerView recyclerView, x6c x6cVar) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
                b7c b7cVarT = recyclerView.T(view);
                if (b7cVarT != null && (i = b7cVarT.Y) != 0) {
                    int i3 = 536870911 & i;
                    rb9 rb9Var = (rb9) this.b;
                    rect.left = rb9Var.c(i3);
                    rect.right = rb9Var.c(i3);
                    if (!jjd.v(i)) {
                        if (b7cVarT.h() != 0 && !jjd.u(i)) {
                            rect.top = ((rb9) this.c).c(i3);
                        }
                        if (b7cVarT.h() != x6cVar.b() - 1 && !jjd.t(i)) {
                            rect.bottom = ((rb9) this.o).c(i3);
                            break;
                        }
                    }
                }
                break;
            case 1:
                b7c b7cVarT2 = recyclerView.T(view);
                if (b7cVarT2 != null && (i2 = b7cVarT2.Y) != 0) {
                    int i4 = 536870911 & i2;
                    rb9 rb9Var2 = (rb9) this.b;
                    rect.left = rb9Var2.c(i4);
                    rect.right = rb9Var2.c(i4);
                    if ((1073741824 & i2) == 0) {
                        if (b7cVarT2.h() != 0 && (Integer.MIN_VALUE & i2) == 0) {
                            rect.top = ((rb9) this.c).c(i4);
                        }
                        if (b7cVarT2.h() != x6cVar.b() - 1 && (536870912 & i2) == 0) {
                            rect.bottom = ((rb9) this.o).c(i4);
                            break;
                        }
                    }
                }
                break;
            default:
                super.f(rect, view, recyclerView, x6cVar);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01d7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0141  */
    @Override // defpackage.l6c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g(android.graphics.Canvas r12, androidx.recyclerview.widget.RecyclerView r13, defpackage.x6c r14) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ku7.g(android.graphics.Canvas, androidx.recyclerview.widget.RecyclerView, x6c):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ku7(int i) {
        this.a = i;
        switch (i) {
            case 2:
                this.b = new tp0(1, dh4.c().getDisplayMetrics().density * 16.0f);
                this.c = new eu3(dh4.c().getDisplayMetrics().density * 16.0f);
                this.o = new tp0(0, dh4.c().getDisplayMetrics().density * 16.0f);
                break;
            default:
                float f = 12;
                float f2 = 8;
                float f3 = 8;
                this(jjd.q(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY, a24.X(dh4.c().getDisplayMetrics().density * f), 512, a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(24 * dh4.c().getDisplayMetrics().density), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density)), jjd.q(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f2), LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY, a24.X(dh4.c().getDisplayMetrics().density * f2), 512, a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(6 * dh4.c().getDisplayMetrics().density), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density)), jjd.q(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f3), 512, a24.X(dh4.c().getDisplayMetrics().density * f3), LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY, a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(3 * dh4.c().getDisplayMetrics().density), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density)), 0);
                break;
        }
    }
}
