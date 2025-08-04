package defpackage;

import android.content.Context;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* loaded from: classes2.dex */
public class vfe extends ViewGroup implements yxc, i04, wfe, jg6, ho8, i0c, zq8, mha, vxc, jf7 {
    public final int A0;
    public final int B0;
    public final int C0;
    public xz2 D0;
    public final nzb a;
    public final uq8 b;
    public final nha c;
    public final txc o;
    public final zxc w0;
    public final ts8 x0;
    public final h04 y0;
    public final int z0;

    public vfe(Context context) {
        nzb nzbVar = new nzb();
        uq8 uq8Var = new uq8();
        nha nhaVar = new nha();
        txc txcVar = new txc();
        super(context);
        this.a = nzbVar;
        this.b = uq8Var;
        this.c = nhaVar;
        this.o = txcVar;
        this.w0 = new zxc(this);
        ts8 ts8Var = new ts8(context);
        ts8Var.setId(a7a.N);
        this.x0 = ts8Var;
        h04 h04Var = new h04(context);
        this.y0 = h04Var;
        this.z0 = a24.X(8 * dh4.c().getDisplayMetrics().density);
        this.A0 = a24.X(10 * dh4.c().getDisplayMetrics().density);
        float f = 4;
        this.B0 = a24.X(dh4.c().getDisplayMetrics().density * f);
        this.C0 = a24.X(f * dh4.c().getDisplayMetrics().density);
        nzbVar.b = this;
        uq8Var.b = this;
        txcVar.b = this;
        setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        addView(ts8Var, new ViewGroup.LayoutParams(-2, -2));
        addView(h04Var, new ViewGroup.LayoutParams(-2, -2));
        lu7 lu7Var = on8.y;
        pda pdaVarR = km4.y0.r(this);
        lu7Var.getClass();
        setBackground(lu7.g(pdaVarR));
        setWillNotDraw(false);
        final int i = 0;
        ts8Var.setSingleClickAction(new Runnable(this) { // from class: ufe
            public final /* synthetic */ vfe b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        ((View) this.b.getParent()).performClick();
                        break;
                    default:
                        ((View) this.b.getParent()).performClick();
                        break;
                }
            }
        });
        final int i2 = 1;
        ts8Var.setTryToSingleClickAction(new Runnable(this) { // from class: ufe
            public final /* synthetic */ vfe b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i2) {
                    case 0:
                        ((View) this.b.getParent()).performClick();
                        break;
                    default:
                        ((View) this.b.getParent()).performClick();
                        break;
                }
            }
        });
        ts8Var.setOnLongClickListener(new wk0(9, this));
        ts8Var.setLinkLongClickListener(new sic(26, this));
    }

    @Override // defpackage.zq8
    public final void c(dr0 dr0Var) {
        this.b.c(dr0Var);
    }

    @Override // defpackage.jg6
    public final void e(List list, i26 i26Var) {
        CharSequence text = getText();
        if (text == null) {
            return;
        }
        ts8 ts8Var = this.x0;
        if (list == null || list.isEmpty() || i26Var == null) {
            ts8.f(ts8Var);
        } else {
            ts8Var.g((List) i26Var.invoke(text.toString(), list));
        }
    }

    @Override // defpackage.i0c
    public final void f(yr8 yr8Var, boolean z) {
        this.a.f(yr8Var, z);
    }

    public void g(CharSequence charSequence, boolean z) {
        this.y0.c(charSequence, z);
    }

    public int getAliasWidthWithPaddings() {
        return this.o.h0();
    }

    public final int getContentHorizontalPadding$message_list_release() {
        return this.A0;
    }

    public final int getContentTopPadding$message_list_release() {
        return this.z0;
    }

    public final h04 getDate$message_list_release() {
        return this.y0;
    }

    public boolean getDependOnOutsideView() {
        return this.c.a;
    }

    public final uq8 getMessageLinkDelegate() {
        return this.b;
    }

    public final ts8 getMessageTextView$message_list_release() {
        return this.x0;
    }

    public xz2 getOnLinkLongClickListener() {
        return this.D0;
    }

    public final nzb getReactionsDelegate() {
        return this.a;
    }

    public final txc getSenderAliasDelegate() {
        return this.o;
    }

    public final int getSenderBottomMargin$message_list_release() {
        return this.B0;
    }

    public final zxc getSenderNameViewStub$message_list_release() {
        return this.w0;
    }

    public final int getStatusBottomMargin$message_list_release() {
        return this.C0;
    }

    public final CharSequence getText() {
        return this.x0.getText();
    }

    public boolean h(MotionEvent motionEvent) {
        return false;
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
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iB;
        zxc zxcVar = this.w0;
        boolean zL = ek8.L(zxcVar.b);
        int i5 = this.A0;
        int i6 = this.z0;
        if (zL) {
            zxcVar.c(i5, i6);
            iB = rf0.b(4, dh4.c().getDisplayMetrics().density, zxcVar.a(), i6);
        } else {
            iB = i6;
        }
        txc txcVar = this.o;
        if (ek8.L((t97) txcVar.c) && ek8.L(zxcVar.b)) {
            txcVar.T((getMeasuredWidth() - i5) - txcVar.L(), ((zxcVar.a() / 2) - (txcVar.K() / 2)) + i6);
        }
        uq8 uq8Var = this.b;
        if (ek8.L((t97) uq8Var.c)) {
            uq8Var.T(i5, iB);
            iB = rf0.b(4, dh4.c().getDisplayMetrics().density, uq8Var.K(), iB);
        }
        ts8 ts8Var = this.x0;
        n1g.D(ts8Var, i5, iB, 0, 12);
        int measuredHeight = ts8Var.getMeasuredHeight() + iB;
        nzb nzbVar = this.a;
        if (ek8.L((t97) nzbVar.c)) {
            nzbVar.T(i5, a24.X(8 * dh4.c().getDisplayMetrics().density) + measuredHeight);
            nzbVar.K();
        }
        int measuredWidth = getMeasuredWidth();
        h04 h04Var = this.y0;
        n1g.D(h04Var, (measuredWidth - h04Var.getMeasuredWidth()) - i5, me4.p(4, dh4.c().getDisplayMetrics().density, getMeasuredHeight() - h04Var.getMeasuredHeight()), 0, 12);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        float f = 10;
        int iL = rf0.l(f, dh4.c().getDisplayMetrics().density, 2, View.MeasureSpec.getSize(i));
        ts8 ts8Var = this.x0;
        ts8Var.h();
        int measuredWidth = getDependOnOutsideView() ? iL : ts8Var.getMeasuredWidth();
        int measuredHeight = ts8Var.getMeasuredHeight();
        txc txcVar = this.o;
        boolean zL = ek8.L((t97) txcVar.c);
        zxc zxcVar = this.w0;
        if (zL && ek8.L(zxcVar.b)) {
            txcVar.U(View.MeasureSpec.makeMeasureSpec(iL, Integer.MIN_VALUE), i2);
            measuredWidth = Math.max(measuredWidth, txcVar.L());
        }
        if (ek8.L(zxcVar.b)) {
            zxcVar.d(View.MeasureSpec.makeMeasureSpec(iL, Integer.MIN_VALUE), i2);
            measuredWidth = Math.max(measuredWidth, zxcVar.b() + txcVar.h0());
            measuredHeight = rf0.b(4, dh4.c().getDisplayMetrics().density, zxcVar.a(), measuredHeight);
        }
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
            measuredHeight = rf0.b(f, dh4.c().getDisplayMetrics().density, nzbVar.K(), measuredHeight);
        }
        h04 h04Var = this.y0;
        h04Var.measure(i, i2);
        int iC = me4.c(f, dh4.c().getDisplayMetrics().density, h04Var.getMeasuredWidth() + me4.c(6, dh4.c().getDisplayMetrics().density, ek8.L((t97) nzbVar.c) ? nzbVar.L() : ts8Var.e(iL)));
        if (iC < iL) {
            measuredWidth = Math.max(measuredWidth, iC);
        } else {
            measuredHeight = me4.c(12, dh4.c().getDisplayMetrics().density, measuredHeight);
        }
        setMeasuredDimension((a24.X(dh4.c().getDisplayMetrics().density * f) * 2) + measuredWidth, rf0.b(f, dh4.c().getDisplayMetrics().density, a24.X(8 * dh4.c().getDisplayMetrics().density), measuredHeight));
    }

    @Override // defpackage.i0c
    public final void q(boolean z) {
        this.a.q(z);
    }

    @Override // defpackage.vxc
    public void setAlias(Layout layout) {
        this.o.setAlias(layout);
    }

    @Override // defpackage.vxc
    public void setAliasColor(int i) {
        this.o.setAliasColor(i);
    }

    @Override // defpackage.i0c
    public void setChipObserver(syb sybVar) {
        this.a.setChipObserver(sybVar);
    }

    public void setDateBackgroundColor(int i) {
        this.y0.setBackgroundColor(i);
    }

    public void setDateTextColor(int i) {
        this.y0.setTextColor$message_list_release(i);
    }

    public void setDateViewStatus(dcf dcfVar) {
        this.y0.setStatus$message_list_release(dcfVar);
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
    }

    public final void setMaxHeightForClip(int i) {
        this.x0.setMaxHeightForClip(i);
    }

    @Override // defpackage.i0c
    public void setOnClickListener(u16 u16Var) {
        this.a.X = u16Var;
    }

    @Override // defpackage.jf7
    public void setOnLinkLongClickListener(xz2 xz2Var) {
        this.D0 = xz2Var;
    }

    @Override // defpackage.zq8
    public void setReplyClickListener(i26 i26Var) {
        this.b.o = i26Var;
    }

    public void setSenderName(Layout layout) {
        this.w0.e(layout);
    }

    public void setSenderNameColor(int i) {
        this.w0.f(i);
    }

    @Override // defpackage.i0c
    public void setStackFromEnd(boolean z) {
        this.a.Z = z;
    }

    @Override // defpackage.wfe
    public void setTextMessageColors(dr0 dr0Var) {
        this.x0.setTextColors(dr0Var);
    }

    @Override // defpackage.wfe
    public void setTextMessageLayout(qs8 qs8Var) {
        this.x0.setLayout(qs8Var);
    }

    @Override // defpackage.wfe
    public void setTextMessageLinkClickListener(of7 of7Var) {
        this.x0.setLinkListener(of7Var);
    }
}
