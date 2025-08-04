package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class xk0 extends ViewGroup implements i04, wfe, i0c, zq8, mha {
    public final nzb a;
    public final uq8 b;
    public final nha c;
    public final ts8 o;
    public final h04 w0;
    public final int x0;
    public final t97 y0;

    public xk0(Context context) {
        nzb nzbVar = new nzb();
        uq8 uq8Var = new uq8();
        nha nhaVar = new nha();
        super(context);
        this.a = nzbVar;
        this.b = uq8Var;
        this.c = nhaVar;
        ts8 ts8Var = new ts8(context);
        ts8Var.setId(a7a.N);
        this.o = ts8Var;
        h04 h04Var = new h04(context);
        this.w0 = h04Var;
        this.x0 = a24.X(10 * dh4.c().getDisplayMetrics().density);
        this.y0 = ez3.O(3, new c6(14, this));
        nzbVar.b = this;
        uq8Var.b = this;
        ts8Var.setSingleClickAction(new b(15, this));
        ts8Var.setOnLongClickListener(new wk0(0, this));
        setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        addView(ts8Var, new ViewGroup.LayoutParams(-2, -2));
        addView(h04Var, new ViewGroup.LayoutParams(-2, -2));
    }

    private final on8 getMessageBackground() {
        return (on8) this.y0.getValue();
    }

    @Override // defpackage.zq8
    public final void c(dr0 dr0Var) {
        this.b.c(dr0Var);
    }

    @Override // defpackage.i0c
    public final void f(yr8 yr8Var, boolean z) {
        this.a.f(yr8Var, z);
    }

    @Override // defpackage.i04
    public final void g(CharSequence charSequence, boolean z) {
        this.w0.c(charSequence, z);
    }

    public boolean getDependOnOutsideView() {
        return this.c.a;
    }

    public final CharSequence getText() {
        return this.o.getText();
    }

    @Override // defpackage.i0c
    public final void k(dr0 dr0Var, boolean z) {
        this.a.k(dr0Var, z);
    }

    @Override // defpackage.zq8
    public final void l() {
        this.b.l();
        this.w0.setBackgroundEnabled$message_list_release(true);
        setBackground(null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iB;
        int measuredWidth;
        uq8 uq8Var = this.b;
        boolean zL = ek8.L((t97) uq8Var.c);
        int measuredWidth2 = this.x0;
        if (zL) {
            uq8Var.T(measuredWidth2, measuredWidth2);
            iB = rf0.b(4, dh4.c().getDisplayMetrics().density, uq8Var.K(), measuredWidth2);
        } else {
            iB = measuredWidth2;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        rn8 rn8Var = layoutParams instanceof rn8 ? (rn8) layoutParams : null;
        boolean z2 = (rn8Var == null || rn8Var.a) ? false : true;
        ts8 ts8Var = this.o;
        t97 t97Var = (t97) uq8Var.c;
        n1g.D(ts8Var, (!z2 || ek8.L(t97Var)) ? measuredWidth2 : (getMeasuredWidth() - ts8Var.getMeasuredWidth()) - measuredWidth2, iB, 0, 12);
        int measuredHeight = ts8Var.getMeasuredHeight() + (getBackground() == null ? a24.X(2 * dh4.c().getDisplayMetrics().density) : 0) + iB;
        boolean zL2 = ek8.L(t97Var);
        h04 h04Var = this.w0;
        if (zL2 || z2) {
            measuredWidth = getMeasuredWidth() - h04Var.getMeasuredWidth();
        } else {
            measuredWidth = ts8Var.getMeasuredWidth();
            measuredWidth2 = h04Var.getMeasuredWidth();
        }
        n1g.D(h04Var, measuredWidth - measuredWidth2, measuredHeight, 0, 12);
        int iC = measuredHeight + (getBackground() != null ? me4.c(4, dh4.c().getDisplayMetrics().density, h04Var.getMeasuredHeight()) : h04Var.getMeasuredHeight());
        nzb nzbVar = this.a;
        if (ek8.L((t97) nzbVar.c)) {
            nzbVar.T(nzbVar.Z ? getMeasuredWidth() - nzbVar.L() : 0, a24.X(10 * dh4.c().getDisplayMetrics().density) + iC);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        float f = 10;
        int iL = rf0.l(f, dh4.c().getDisplayMetrics().density, 2, View.MeasureSpec.getSize(i));
        ts8 ts8Var = this.o;
        ts8Var.h();
        int measuredWidth = getDependOnOutsideView() ? iL : ts8Var.getMeasuredWidth();
        int measuredHeight = ts8Var.getMeasuredHeight() + (getBackground() == null ? a24.X(2 * dh4.c().getDisplayMetrics().density) : 0);
        uq8 uq8Var = this.b;
        if (ek8.L((t97) uq8Var.c)) {
            uq8Var.U(View.MeasureSpec.makeMeasureSpec(iL, Integer.MIN_VALUE), i2);
            measuredWidth = Math.max(measuredWidth, uq8Var.L());
            measuredHeight = rf0.b(4, dh4.c().getDisplayMetrics().density, uq8Var.K(), measuredHeight);
        }
        nzb nzbVar = this.a;
        if (ek8.L((t97) nzbVar.c)) {
            nzbVar.U(View.MeasureSpec.makeMeasureSpec(iL, Integer.MIN_VALUE), i2);
            measuredWidth = Math.max(measuredWidth, nzbVar.L());
            int iC = me4.c(f, dh4.c().getDisplayMetrics().density, nzbVar.K());
            measuredHeight += iC;
            if (getBackground() != null) {
                ((on8) getBackground()).w = iC;
            }
        } else if (getBackground() != null) {
            ((on8) getBackground()).w = 0.0f;
        }
        h04 h04Var = this.w0;
        h04Var.measure(i, i2);
        setMeasuredDimension((a24.X(f * dh4.c().getDisplayMetrics().density) * 2) + Math.max(measuredWidth, h04Var.getMeasuredWidth()), (a24.X(8 * dh4.c().getDisplayMetrics().density) * 2) + h04Var.getMeasuredHeight() + measuredHeight);
    }

    @Override // defpackage.i0c
    public final void q(boolean z) {
        this.a.q(z);
    }

    @Override // defpackage.i0c
    public void setChipObserver(syb sybVar) {
        this.a.setChipObserver(sybVar);
    }

    @Override // defpackage.i04
    public void setDateBackgroundColor(int i) {
        this.w0.setBackgroundColor(i);
    }

    @Override // defpackage.i04
    public void setDateTextColor(int i) {
        this.w0.setTextColor$message_list_release(i);
    }

    @Override // defpackage.i04
    public void setDateViewStatus(dcf dcfVar) {
        this.w0.setStatus$message_list_release(dcfVar);
    }

    @Override // defpackage.mha
    public void setDependOnOutsideView(boolean z) {
        this.c.a = z;
    }

    @Override // defpackage.zq8
    public void setForwardClickListener(u16 u16Var) {
        this.b.X = u16Var;
    }

    @Override // defpackage.i0c
    public void setIsIncoming(boolean z) {
        this.a.o = z;
    }

    @Override // defpackage.zq8
    public void setLink(tq8 tq8Var) {
        this.b.setLink(tq8Var);
        this.w0.setBackgroundEnabled$message_list_release(false);
        if (getBackground() == null) {
            setBackground(getMessageBackground());
        }
    }

    @Override // defpackage.i0c
    public void setOnClickListener(u16 u16Var) {
        this.a.X = u16Var;
    }

    @Override // defpackage.zq8
    public void setReplyClickListener(i26 i26Var) {
        this.b.o = i26Var;
    }

    @Override // defpackage.i0c
    public void setStackFromEnd(boolean z) {
        this.a.Z = z;
    }

    @Override // defpackage.wfe
    public void setTextMessageColors(dr0 dr0Var) {
        this.o.setTextColors(dr0Var);
    }

    @Override // defpackage.wfe
    public void setTextMessageLayout(qs8 qs8Var) {
        this.o.setLayout(qs8Var);
    }

    @Override // defpackage.wfe
    public /* bridge */ /* synthetic */ void setTextMessageLinkClickListener(of7 of7Var) {
    }
}
