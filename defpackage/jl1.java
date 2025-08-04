package defpackage;

import android.content.Context;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public final class jl1 extends FrameLayout {
    public final t97 a;
    public final t97 b;
    public final t97 c;

    public jl1(final Context context) {
        super(context, null);
        this.a = ez3.O(3, new di1(12));
        final int i = 0;
        this.b = ez3.O(3, new s16() { // from class: il1
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        hl1 hl1Var = new hl1(context, null);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, a24.X(68 * dh4.c().getDisplayMetrics().density));
                        jl1 jl1Var = this;
                        jl1Var.setLayoutParams(layoutParams);
                        float f = 12;
                        jl1Var.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(6 * dh4.c().getDisplayMetrics().density));
                        jl1Var.removeAllViews();
                        jl1Var.addView(hl1Var);
                        return hl1Var;
                    default:
                        el1 el1Var = new el1(context, null);
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, a24.X(54 * dh4.c().getDisplayMetrics().density));
                        jl1 jl1Var2 = this;
                        jl1Var2.setLayoutParams(layoutParams2);
                        float f2 = 12;
                        float f3 = 6;
                        jl1Var2.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f2 * dh4.c().getDisplayMetrics().density), a24.X(f3 * dh4.c().getDisplayMetrics().density));
                        jl1Var2.removeAllViews();
                        jl1Var2.addView(el1Var);
                        return el1Var;
                }
            }
        });
        final int i2 = 1;
        this.c = ez3.O(3, new s16() { // from class: il1
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        hl1 hl1Var = new hl1(context, null);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, a24.X(68 * dh4.c().getDisplayMetrics().density));
                        jl1 jl1Var = this;
                        jl1Var.setLayoutParams(layoutParams);
                        float f = 12;
                        jl1Var.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(6 * dh4.c().getDisplayMetrics().density));
                        jl1Var.removeAllViews();
                        jl1Var.addView(hl1Var);
                        return hl1Var;
                    default:
                        el1 el1Var = new el1(context, null);
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, a24.X(54 * dh4.c().getDisplayMetrics().density));
                        jl1 jl1Var2 = this;
                        jl1Var2.setLayoutParams(layoutParams2);
                        float f2 = 12;
                        float f3 = 6;
                        jl1Var2.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f2 * dh4.c().getDisplayMetrics().density), a24.X(f3 * dh4.c().getDisplayMetrics().density));
                        jl1Var2.removeAllViews();
                        jl1Var2.addView(el1Var);
                        return el1Var;
                }
            }
        });
    }

    private final hl1 getNewCallTopPanel() {
        return (hl1) this.b.getValue();
    }

    private final el1 getOldCallTopPanel() {
        return (el1) this.c.getValue();
    }

    public final void a() {
        hl1 newCallTopPanel = getNewCallTopPanel();
        newCallTopPanel.P0.removeCallbacks(newCallTopPanel.Q0);
        jme jmeVar = newCallTopPanel.N0;
        if (jmeVar != null) {
            jmeVar.a();
        }
    }

    public final boolean b() {
        return ((Boolean) this.a.getValue()).booleanValue();
    }

    public final void c(boolean z) {
        if (b()) {
            hl1 newCallTopPanel = getNewCallTopPanel();
            if (hhd.f(newCallTopPanel.L0, Boolean.valueOf(z))) {
                return;
            }
            newCallTopPanel.L0 = Boolean.valueOf(z);
            newCallTopPanel.U0.setIconTint(z ? -855638017 : qda.f.b.f);
        }
    }

    public final void d(boolean z, gme gmeVar) {
        if (b()) {
            getNewCallTopPanel().y(z, gmeVar);
        }
    }

    public final void e(boolean z) {
        if (b()) {
            hl1 newCallTopPanel = getNewCallTopPanel();
            mt0.k(newCallTopPanel.S0, z, 0L, null, 6);
            mt0.k(newCallTopPanel.T0, z, 0L, null, 6);
        }
    }

    public final void setAddUserState(boolean z) {
        if (b()) {
            getNewCallTopPanel().setAddUserState(z);
        }
    }

    public final void setClickListener(gl1 gl1Var) {
        if (b()) {
            getNewCallTopPanel().setClickListener(gl1Var);
        } else {
            getOldCallTopPanel().setClickListener(gl1Var);
        }
    }

    public final void setMode(raf rafVar) {
        if (b()) {
            return;
        }
        getOldCallTopPanel().setMode(rafVar);
    }

    public final void setMoreState(boolean z) {
        if (b()) {
            getNewCallTopPanel().setMoreButtonVisible(z);
        }
    }

    public final void setStatus(CharSequence charSequence) {
        if (b()) {
            getNewCallTopPanel().setStatus(charSequence);
        } else {
            getOldCallTopPanel().setCallTime(charSequence);
        }
    }

    public final void setTitle(CharSequence charSequence) {
        if (b()) {
            getNewCallTopPanel().setTitle(charSequence);
        } else {
            getOldCallTopPanel().setTitle(charSequence);
        }
    }
}
