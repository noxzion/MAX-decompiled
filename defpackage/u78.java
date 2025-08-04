package defpackage;

import android.content.Context;
import android.text.Layout;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public abstract class u78 extends ViewGroup implements i04, yxc, i0c, zq8, mha, vxc, f78 {
    public static final /* synthetic */ k77[] z0;
    public final nzb a;
    public final uq8 b;
    public final txc c;
    public final nha o;
    public final zxc w0;
    public final h04 x0;
    public final yj y0;

    static {
        hc9 hc9Var = new hc9(u78.class, "model", "getModel()Lone/me/messages/list/loader/model/MediaAttachInfo;");
        m7c.a.getClass();
        z0 = new k77[]{hc9Var};
    }

    public u78(Context context) {
        nzb nzbVar = new nzb();
        uq8 uq8Var = new uq8();
        nha nhaVar = new nha();
        txc txcVar = new txc();
        super(context);
        this.a = nzbVar;
        this.b = uq8Var;
        this.c = txcVar;
        this.o = nhaVar;
        this.w0 = new zxc(this);
        h04 h04Var = new h04(context);
        h04Var.setBackgroundEnabled$message_list_release(true);
        this.x0 = h04Var;
        this.y0 = new yj(11, this);
        uq8Var.b = this;
        nzbVar.b = this;
        txcVar.b = this;
        setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        addView(h04Var, new ViewGroup.LayoutParams(-2, -2));
        lu7 lu7Var = on8.y;
        pda pdaVarR = km4.y0.r(this);
        lu7Var.getClass();
        setBackground(lu7.g(pdaVarR));
        setWillNotDraw(false);
        setTransitionGroup(true);
    }

    public void a(w13 w13Var) {
        setModel(w13Var);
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
        this.x0.c(charSequence, z);
    }

    public int getAliasWidthWithPaddings() {
        return this.c.h0();
    }

    public final h04 getDate() {
        return this.x0;
    }

    public boolean getDependOnOutsideView() {
        return this.o.a;
    }

    public sy7 getModel() {
        k77 k77Var = z0[0];
        return (sy7) this.y0.b;
    }

    public void i(wid widVar) {
        setModel(widVar);
    }

    @Override // defpackage.i0c
    public final void k(dr0 dr0Var, boolean z) {
        this.a.k(dr0Var, z);
    }

    @Override // defpackage.zq8
    public final void l() {
        this.b.l();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iK;
        int iX = a24.X(10 * dh4.c().getDisplayMetrics().density);
        zxc zxcVar = this.w0;
        if (ek8.L(zxcVar.b)) {
            int iX2 = a24.X(8 * dh4.c().getDisplayMetrics().density);
            zxcVar.c(iX, iX2);
            iK = zxcVar.a() + iX2;
        } else {
            iK = 0;
        }
        txc txcVar = this.c;
        if (ek8.L((t97) txcVar.c) && ek8.L(zxcVar.b)) {
            txcVar.T((getMeasuredWidth() - iX) - txcVar.L(), me4.c(8, dh4.c().getDisplayMetrics().density, (zxcVar.a() / 2) - (txcVar.K() / 2)));
        }
        uq8 uq8Var = this.b;
        if (ek8.L((t97) uq8Var.c)) {
            int iX3 = iK + a24.X((iK == 0 ? 8 : 4) * dh4.c().getDisplayMetrics().density);
            uq8Var.T(iX, iX3);
            iK = iX3 + uq8Var.K();
        }
        float f = 1;
        int iX4 = a24.X(dh4.c().getDisplayMetrics().density * f) + (iK == 0 ? 0 : a24.X(8 * dh4.c().getDisplayMetrics().density)) + iK;
        int iB = b(a24.X(f * dh4.c().getDisplayMetrics().density), iX4) + iX4;
        int measuredWidth = getMeasuredWidth();
        h04 h04Var = this.x0;
        float f2 = 4;
        n1g.D(h04Var, me4.p(f2, dh4.c().getDisplayMetrics().density, measuredWidth - h04Var.getMeasuredWidth()), me4.p(f2, dh4.c().getDisplayMetrics().density, iB - h04Var.getMeasuredHeight()), 0, 12);
        nzb nzbVar = this.a;
        if (ek8.L((t97) nzbVar.c)) {
            nzbVar.T(nzbVar.Z ? getMeasuredWidth() - nzbVar.L() : 0, me4.c(f2, dh4.c().getDisplayMetrics().density, iB));
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int iK;
        float f = 10;
        int iL = rf0.l(f, dh4.c().getDisplayMetrics().density, 2, View.MeasureSpec.getSize(i));
        int size = getDependOnOutsideView() ? View.MeasureSpec.getSize(i) : 0;
        txc txcVar = this.c;
        boolean zL = ek8.L((t97) txcVar.c);
        zxc zxcVar = this.w0;
        if (zL && ek8.L(zxcVar.b)) {
            txcVar.U(View.MeasureSpec.makeMeasureSpec(iL, Integer.MIN_VALUE), i2);
            size = Math.max(size, txcVar.L());
        }
        if (ek8.L(zxcVar.b)) {
            zxcVar.d(View.MeasureSpec.makeMeasureSpec(iL, Integer.MIN_VALUE), i2);
            size = Math.max(size, (a24.X(dh4.c().getDisplayMetrics().density * f) * 2) + zxcVar.b() + txcVar.h0());
            iK = zxcVar.a() + a24.X(8 * dh4.c().getDisplayMetrics().density);
        } else {
            iK = 0;
        }
        uq8 uq8Var = this.b;
        if (ek8.L((t97) uq8Var.c)) {
            uq8Var.U(View.MeasureSpec.makeMeasureSpec(iL, Integer.MIN_VALUE), i2);
            size = Math.max(size, (a24.X(f * dh4.c().getDisplayMetrics().density) * 2) + uq8Var.L());
            iK += uq8Var.K() + a24.X((iK == 0 ? 8 : 4) * dh4.c().getDisplayMetrics().density);
        }
        int iX = iK + (iK != 0 ? a24.X(8 * dh4.c().getDisplayMetrics().density) : 0);
        this.x0.measure(i, i2);
        nzb nzbVar = this.a;
        if (ek8.L((t97) nzbVar.c)) {
            nzbVar.U(View.MeasureSpec.makeMeasureSpec(iL, Integer.MIN_VALUE), i2);
            size = Math.max(size, nzbVar.L());
            int iC = me4.c(8, dh4.c().getDisplayMetrics().density, nzbVar.K() + a24.X(4 * dh4.c().getDisplayMetrics().density));
            iX += iC;
            ((on8) getBackground()).w = iC;
        } else {
            ((on8) getBackground()).w = 0.0f;
        }
        float f2 = 1;
        long jS = s(rf0.l(f2, dh4.c().getDisplayMetrics().density, 2, size), rf0.l(f2, dh4.c().getDisplayMetrics().density, 2, View.MeasureSpec.getSize(i)), i, i2);
        setMeasuredDimension(Math.max(size, (a24.X(dh4.c().getDisplayMetrics().density * f2) * 2) + ((int) (jS >> 32))), (a24.X(f2 * dh4.c().getDisplayMetrics().density) * 2) + ((int) (jS & 4294967295L)) + iX);
    }

    public void p(qhd qhdVar) {
        setModel(qhdVar);
    }

    @Override // defpackage.i0c
    public final void q(boolean z) {
        this.a.q(z);
    }

    @Override // defpackage.vxc
    public void setAlias(Layout layout) {
        this.c.setAlias(layout);
    }

    @Override // defpackage.vxc
    public void setAliasColor(int i) {
        this.c.setAliasColor(i);
    }

    @Override // defpackage.i0c
    public void setChipObserver(syb sybVar) {
        this.a.setChipObserver(sybVar);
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

    @Override // defpackage.mha
    public void setDependOnOutsideView(boolean z) {
        this.o.a = z;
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
    }

    public void setModel(sy7 sy7Var) {
        this.y0.o1(this, z0[0], sy7Var);
    }

    @Override // defpackage.i0c
    public void setOnClickListener(u16 u16Var) {
        this.a.X = u16Var;
    }

    @Override // defpackage.zq8
    public void setReplyClickListener(i26 i26Var) {
        this.b.o = i26Var;
    }

    @Override // defpackage.yxc
    public void setSenderName(Layout layout) {
        this.w0.e(layout);
    }

    @Override // defpackage.yxc
    public void setSenderNameColor(int i) {
        this.w0.f(i);
    }

    @Override // defpackage.i0c
    public void setStackFromEnd(boolean z) {
        this.a.Z = z;
    }
}
