package defpackage;

import android.text.Layout;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class uq8 extends ibe implements zq8 {
    public u16 X;
    public tq8 Y;
    public i26 o;

    public uq8() {
        super(new xz6(18));
    }

    @Override // defpackage.ibe
    public final void Y(View view) {
        a24.Z((yq8) view, 300L, new eu5(16, this));
    }

    @Override // defpackage.zq8
    public final void c(dr0 dr0Var) {
        t97 t97Var = (t97) this.c;
        if (t97Var.a()) {
            ((yq8) t97Var.getValue()).a(dr0Var);
        }
    }

    @Override // defpackage.zq8
    public final void l() {
        this.Y = null;
        t97 t97Var = (t97) this.c;
        if (t97Var.a()) {
            ((yq8) t97Var.getValue()).setVisibility(8);
        }
    }

    @Override // defpackage.zq8
    public final void setForwardClickListener(u16 u16Var) {
        this.X = u16Var;
    }

    @Override // defpackage.zq8
    public final void setLink(tq8 tq8Var) {
        this.Y = tq8Var;
        ViewGroup viewGroup = (ViewGroup) this.b;
        if (viewGroup == null) {
            viewGroup = null;
        }
        if (!viewGroup.isLaidOut() || viewGroup.isLayoutRequested()) {
            viewGroup.addOnLayoutChangeListener(new mp0(5, this));
        } else {
            ViewGroup viewGroup2 = (ViewGroup) this.b;
            if (viewGroup2 == null) {
                viewGroup2 = null;
            }
            int iP = me4.p(10, dh4.c().getDisplayMetrics().density, viewGroup2.getMeasuredWidth()) - L();
            if (iP < 0) {
                iP = 0;
            }
            ViewGroup viewGroup3 = (ViewGroup) this.b;
            x87.I(iP, Q(), viewGroup3 != null ? viewGroup3 : null);
        }
        qq8 qq8Var = tq8Var.d;
        boolean z = qq8Var != null;
        mq8 mq8Var = tq8Var.e;
        boolean z2 = mq8Var != null;
        if (!z2 || z) {
            Layout layout = tq8Var.c;
            if (z2 && (qq8Var instanceof pq8)) {
                yq8 yq8Var = (yq8) Q();
                if (layout == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                yq8Var.i(layout, ((pq8) qq8Var).a, mq8Var);
            } else if (qq8Var instanceof pq8) {
                yq8 yq8Var2 = (yq8) Q();
                if (layout == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                yq8Var2.j(layout, ((pq8) qq8Var).a);
            } else if (z2 && (qq8Var instanceof oq8)) {
                yq8 yq8Var3 = (yq8) Q();
                if (layout == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                yq8Var3.g(layout, (oq8) qq8Var, mq8Var);
            } else if (qq8Var instanceof oq8) {
                yq8 yq8Var4 = (yq8) Q();
                if (layout == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                yq8Var4.h(layout, (oq8) qq8Var);
            } else if (qq8Var instanceof nq8) {
                yq8 yq8Var5 = (yq8) Q();
                if (layout == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                yq8Var5.f(layout, (nq8) qq8Var);
            }
        } else {
            ((yq8) Q()).setSingleForward(mq8Var);
        }
        u();
    }

    @Override // defpackage.zq8
    public final void setReplyClickListener(i26 i26Var) {
        this.o = i26Var;
    }
}
