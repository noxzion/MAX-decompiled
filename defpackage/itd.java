package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public final class itd extends ViewGroup implements i04, etd, i0c, zq8 {
    public final etd a;
    public final nzb b;
    public final uq8 c;
    public final FrameLayout o;
    public final int w0;
    public final h04 x0;
    public final t97 y0;

    public itd(Context context, etd etdVar) {
        nzb nzbVar = new nzb();
        uq8 uq8Var = new uq8();
        super(context);
        this.a = etdVar;
        this.b = nzbVar;
        this.c = uq8Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.o = frameLayout;
        this.w0 = a24.X(10 * dh4.c().getDisplayMetrics().density);
        h04 h04Var = new h04(context);
        h04Var.setBackgroundEnabled$message_list_release(true);
        this.x0 = h04Var;
        this.y0 = ez3.O(3, new u5b(27, this));
        nzbVar.b = this;
        uq8Var.b = this;
        etdVar.setParent(frameLayout);
        setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        addView(frameLayout, new ViewGroup.LayoutParams(-2, -2));
        addView(h04Var, new ViewGroup.LayoutParams(-2, -2));
    }

    private final on8 getMessageBackground() {
        return (on8) this.y0.getValue();
    }

    @Override // defpackage.etd
    public final void a(ktd ktdVar) {
        this.a.a(ktdVar);
    }

    @Override // defpackage.etd
    public final void b(er7 er7Var) {
        this.a.b(er7Var);
    }

    @Override // defpackage.zq8
    public final void c(dr0 dr0Var) {
        this.c.c(dr0Var);
    }

    @Override // defpackage.i0c
    public final void f(yr8 yr8Var, boolean z) {
        this.b.f(yr8Var, z);
    }

    @Override // defpackage.i04
    public final void g(CharSequence charSequence, boolean z) {
        k77[] k77VarArr = h04.H0;
        this.x0.c(charSequence, false);
    }

    @Override // defpackage.i0c
    public final void k(dr0 dr0Var, boolean z) {
        this.b.k(dr0Var, z);
    }

    @Override // defpackage.zq8
    public final void l() {
        this.c.l();
        this.x0.setBackgroundEnabled$message_list_release(true);
        setBackground(null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iB;
        int measuredWidth;
        float f = 10;
        int iX = a24.X(dh4.c().getDisplayMetrics().density * f);
        uq8 uq8Var = this.c;
        boolean zL = ek8.L((t97) uq8Var.c);
        int measuredWidth2 = this.w0;
        if (zL) {
            uq8Var.T(iX, measuredWidth2);
            iB = rf0.b(4, dh4.c().getDisplayMetrics().density, uq8Var.K(), measuredWidth2);
        } else {
            iB = measuredWidth2;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        rn8 rn8Var = layoutParams instanceof rn8 ? (rn8) layoutParams : null;
        boolean z2 = (rn8Var == null || rn8Var.a) ? false : true;
        FrameLayout frameLayout = this.o;
        t97 t97Var = (t97) uq8Var.c;
        if (z2 && !ek8.L(t97Var)) {
            iX = (getMeasuredWidth() - frameLayout.getMeasuredWidth()) - measuredWidth2;
        }
        n1g.D(frameLayout, iX, iB, 0, 12);
        int iB2 = rf0.b(2, dh4.c().getDisplayMetrics().density, frameLayout.getMeasuredHeight(), iB);
        boolean zL2 = ek8.L(t97Var);
        h04 h04Var = this.x0;
        if (zL2 || z2) {
            measuredWidth = getMeasuredWidth() - h04Var.getMeasuredWidth();
        } else {
            measuredWidth = frameLayout.getMeasuredWidth();
            measuredWidth2 = h04Var.getMeasuredWidth();
        }
        n1g.D(h04Var, measuredWidth - measuredWidth2, iB2, 0, 12);
        int iC = iB2 + (getBackground() != null ? me4.c(4, dh4.c().getDisplayMetrics().density, h04Var.getMeasuredHeight()) : h04Var.getMeasuredHeight());
        nzb nzbVar = this.b;
        if (ek8.L((t97) nzbVar.c)) {
            nzbVar.T(nzbVar.Z ? getMeasuredWidth() - nzbVar.L() : 0, a24.X(f * dh4.c().getDisplayMetrics().density) + iC);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.w0;
        int i4 = size - (i3 * 2);
        int iX = a24.X(8 * dh4.c().getDisplayMetrics().density);
        FrameLayout frameLayout = this.o;
        frameLayout.measure(View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE), i2);
        int iMax = Math.max(0, frameLayout.getMeasuredWidth());
        int measuredHeight = frameLayout.getMeasuredHeight() + iX;
        uq8 uq8Var = this.c;
        if (ek8.L((t97) uq8Var.c)) {
            uq8Var.U(View.MeasureSpec.makeMeasureSpec(iMax, Integer.MIN_VALUE), i2);
            iMax = Math.max(iMax, uq8Var.L());
            measuredHeight = rf0.b(4, dh4.c().getDisplayMetrics().density, uq8Var.K(), measuredHeight);
        }
        h04 h04Var = this.x0;
        h04Var.measure(i, i2);
        int iB = rf0.b(4, dh4.c().getDisplayMetrics().density, h04Var.getMeasuredHeight() + a24.X(2 * dh4.c().getDisplayMetrics().density), measuredHeight);
        int iMax2 = (i3 * 2) + iMax;
        nzb nzbVar = this.b;
        if (ek8.L((t97) nzbVar.c)) {
            nzbVar.U(View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE), i2);
            iMax2 = Math.max(iMax2, nzbVar.L());
            int iC = me4.c(10, dh4.c().getDisplayMetrics().density, nzbVar.K());
            iB += iC;
            if (getBackground() != null) {
                ((on8) getBackground()).w = iC;
            }
        } else if (getBackground() != null) {
            ((on8) getBackground()).w = 0.0f;
        }
        setMeasuredDimension(iMax2, iB);
    }

    @Override // defpackage.i0c
    public final void q(boolean z) {
        this.b.q(z);
    }

    @Override // defpackage.i0c
    public void setChipObserver(syb sybVar) {
        this.b.setChipObserver(sybVar);
    }

    @Override // defpackage.i04
    public void setDateBackgroundColor(int i) {
        this.x0.setBackgroundColor(i);
    }

    @Override // defpackage.i04
    public void setDateTextColor(int i) {
        this.x0.setTextColor$message_list_release(i);
    }

    @Override // defpackage.i04
    public void setDateViewStatus(dcf dcfVar) {
        this.x0.setStatus$message_list_release(dcfVar);
    }

    @Override // defpackage.zq8
    public void setForwardClickListener(u16 u16Var) {
        this.c.X = u16Var;
    }

    @Override // defpackage.i0c
    public void setIsIncoming(boolean z) {
        this.b.o = z;
    }

    @Override // defpackage.zq8
    public void setLink(tq8 tq8Var) {
        this.c.setLink(tq8Var);
        this.x0.setBackgroundEnabled$message_list_release(false);
        if (getBackground() == null) {
            setBackground(getMessageBackground());
        }
    }

    @Override // defpackage.i0c
    public void setOnClickListener(u16 u16Var) {
        this.b.X = u16Var;
    }

    @Override // defpackage.etd
    public void setParent(ViewGroup viewGroup) {
        this.a.setParent(viewGroup);
    }

    @Override // defpackage.zq8
    public void setReplyClickListener(i26 i26Var) {
        this.c.o = i26Var;
    }

    @Override // defpackage.i0c
    public void setStackFromEnd(boolean z) {
        this.b.Z = z;
    }
}
