package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;

/* loaded from: classes2.dex */
public final class c76 extends ViewGroup implements i04, yxc, i0c, zq8, vxc {
    public final AppCompatImageView A0;
    public final h04 B0;
    public final int C0;
    public final int D0;
    public final int E0;
    public final int F0;
    public final int G0;
    public final nzb a;
    public final uq8 b;
    public final txc c;
    public dr0 o;
    public final r7e w0;
    public final zxc x0;
    public final TextView y0;
    public final TextView z0;

    public c76(Context context) {
        nzb nzbVar = new nzb();
        uq8 uq8Var = new uq8();
        txc txcVar = new txc();
        super(context);
        this.a = nzbVar;
        this.b = uq8Var;
        this.c = txcVar;
        s59 s59Var = km4.y0;
        this.o = s59Var.r(this).a().c();
        this.w0 = new r7e(new gz3(17, this));
        this.x0 = new zxc(this);
        TextView textView = new TextView(context);
        nge ngeVar = nte.a;
        jp2.i.b(textView, yq4.b);
        textView.setTextColor(getTitleColor());
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        this.y0 = textView;
        TextView textView2 = new TextView(context);
        jp2.f.b(textView2, yq4.b);
        textView2.setTextColor(getSubtitleColor());
        textView2.setMaxLines(1);
        textView2.setEllipsize(truncateAt);
        this.z0 = textView2;
        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
        appCompatImageView.setBackground(getIconBackground());
        int iX = a24.X(6 * dh4.c().getDisplayMetrics().density);
        appCompatImageView.setPadding(iX, iX, iX, iX);
        this.A0 = appCompatImageView;
        h04 h04Var = new h04(context);
        h04Var.setBackgroundEnabled$message_list_release(false);
        this.B0 = h04Var;
        this.C0 = a24.X(10 * dh4.c().getDisplayMetrics().density);
        float f = 4;
        this.D0 = a24.X(dh4.c().getDisplayMetrics().density * f);
        this.E0 = a24.X(dh4.c().getDisplayMetrics().density * f);
        this.F0 = a24.X(f * dh4.c().getDisplayMetrics().density);
        int iX2 = a24.X(40 * dh4.c().getDisplayMetrics().density);
        this.G0 = iX2;
        uq8Var.b = this;
        nzbVar.b = this;
        txcVar.b = this;
        setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        addView(appCompatImageView, new ViewGroup.LayoutParams(iX2, iX2));
        addView(textView, new ViewGroup.LayoutParams(-2, -2));
        addView(textView2, new ViewGroup.LayoutParams(-2, -2));
        addView(h04Var, new ViewGroup.LayoutParams(-2, -2));
        setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        lu7 lu7Var = on8.y;
        pda pdaVarR = s59Var.r(this);
        lu7Var.getClass();
        setBackground(lu7.g(pdaVarR));
    }

    public static ShapeDrawable a(c76 c76Var) {
        float f = dh4.c().getDisplayMetrics().density * 12.0f;
        float[] fArr = new float[8];
        for (int i = 0; i < 8; i++) {
            fArr[i] = f;
        }
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        shapeDrawable.getPaint().setColor(c76Var.getIconBackgroundColor());
        return shapeDrawable;
    }

    private final ShapeDrawable getIconBackground() {
        return (ShapeDrawable) this.w0.getValue();
    }

    private final int getIconBackgroundColor() {
        return this.o.a.i;
    }

    private final int getIconColor() {
        return this.o.c.f;
    }

    private final int getSubtitleColor() {
        return this.o.b.e;
    }

    private final int getTitleColor() {
        return this.o.b.d;
    }

    public final void b(b76 b76Var, boolean z) {
        this.o = km4.y0.r(this).a().a(z);
        TextView textView = this.y0;
        textView.setText(b76Var.b);
        textView.setTextColor(getTitleColor());
        TextView textView2 = this.z0;
        textView2.setText(b76Var.c);
        textView2.setTextColor(getSubtitleColor());
        int i = phc.Q;
        AppCompatImageView appCompatImageView = this.A0;
        appCompatImageView.setImageResource(i);
        appCompatImageView.setImageTintList(ColorStateList.valueOf(getIconColor()));
    }

    @Override // defpackage.zq8
    public final void c(dr0 dr0Var) {
        this.b.c(dr0Var);
    }

    public final void d(dr0 dr0Var) {
        this.o = dr0Var;
        this.y0.setTextColor(getTitleColor());
        this.z0.setTextColor(getSubtitleColor());
        this.A0.setImageTintList(ColorStateList.valueOf(getIconColor()));
        getIconBackground().getPaint().setColor(getIconBackgroundColor());
        this.B0.setTextColor$message_list_release(this.o.c.a);
    }

    @Override // defpackage.i0c
    public final void f(yr8 yr8Var, boolean z) {
        this.a.f(yr8Var, z);
    }

    @Override // defpackage.i04
    public final void g(CharSequence charSequence, boolean z) {
        k77[] k77VarArr = h04.H0;
        this.B0.c(charSequence, false);
    }

    public int getAliasWidthWithPaddings() {
        return this.c.h0();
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
        zxc zxcVar = this.x0;
        boolean zL = ek8.L(zxcVar.b);
        int i5 = this.C0;
        if (zL) {
            zxcVar.c(i5, i5);
            iK = zxcVar.a() + this.D0 + i5;
        } else {
            iK = i5;
        }
        txc txcVar = this.c;
        boolean zL2 = ek8.L((t97) txcVar.c);
        int i6 = this.C0;
        if (zL2 && ek8.L(zxcVar.b)) {
            txcVar.T((getMeasuredWidth() - i6) - txcVar.L(), ((zxcVar.a() / 2) - (txcVar.K() / 2)) + i6);
        }
        uq8 uq8Var = this.b;
        if (ek8.L((t97) uq8Var.c)) {
            uq8Var.T(i5, iK);
            iK += uq8Var.K() + this.F0;
        }
        AppCompatImageView appCompatImageView = this.A0;
        int i7 = this.G0;
        int i8 = iK;
        xy6.z(i5, i8, i5 + i7, iK + i7, appCompatImageView, this);
        int i9 = i5 + i7 + i6;
        TextView textView = this.y0;
        xy6.z(i9, i8, textView.getMeasuredWidth() + i9, textView.getMeasuredHeight() + iK, textView, this);
        int measuredHeight = textView.getMeasuredHeight() + iK;
        TextView textView2 = this.z0;
        xy6.z(i9, measuredHeight, textView2.getMeasuredWidth() + i9, textView2.getMeasuredHeight() + measuredHeight, textView2, this);
        int bottom = appCompatImageView.getBottom();
        nzb nzbVar = this.a;
        if (ek8.L((t97) nzbVar.c)) {
            float f = 10;
            nzbVar.T(a24.X(f * dh4.c().getDisplayMetrics().density), me4.c(f, dh4.c().getDisplayMetrics().density, bottom));
            nzbVar.K();
        }
        int measuredWidth = getMeasuredWidth();
        h04 h04Var = this.B0;
        int measuredWidth2 = (measuredWidth - h04Var.getMeasuredWidth()) - i6;
        int measuredHeight2 = (getMeasuredHeight() - h04Var.getMeasuredHeight()) - this.E0;
        h04 h04Var2 = this.B0;
        xy6.z(measuredWidth2, measuredHeight2, h04Var2.getMeasuredWidth() + measuredWidth2, h04Var.getMeasuredHeight() + measuredHeight2, h04Var2, this);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int iK;
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.C0;
        int i4 = size - (i3 * 2);
        txc txcVar = this.c;
        boolean zL = ek8.L((t97) txcVar.c);
        zxc zxcVar = this.x0;
        int iMax = 0;
        if (zL && ek8.L(zxcVar.b)) {
            txcVar.U(View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE), i2);
            iMax = Math.max(0, txcVar.L());
        }
        if (ek8.L(zxcVar.b)) {
            zxcVar.d(View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE), i2);
            iMax = Math.max(iMax, (i3 * 2) + zxcVar.b() + txcVar.h0());
            iK = zxcVar.a() + this.D0 + i3;
        } else {
            iK = i3;
        }
        uq8 uq8Var = this.b;
        if (ek8.L((t97) uq8Var.c)) {
            uq8Var.U(View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE), i2);
            iMax = Math.max(iMax, (i3 * 2) + uq8Var.L());
            iK += uq8Var.K() + this.F0;
        }
        h04 h04Var = this.B0;
        h04Var.measure(i, i2);
        this.A0.measure(View.MeasureSpec.makeMeasureSpec(i4, 1073741824), i2);
        int i5 = this.G0;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((i4 - i5) - (i3 * 2), Integer.MIN_VALUE);
        TextView textView = this.y0;
        textView.measure(iMakeMeasureSpec, i2);
        TextView textView2 = this.z0;
        textView2.measure(iMakeMeasureSpec, i2);
        int iMax2 = Math.max(Math.min(i4, h04Var.getMeasuredWidth() + Math.max(textView.getMeasuredWidth(), textView2.getMeasuredWidth()) + i5) + i3, iMax);
        int measuredHeight = h04Var.getMeasuredHeight() + me4.c(2, dh4.c().getDisplayMetrics().density, textView.getMeasuredHeight() + textView2.getMeasuredHeight()) + this.E0 + iK;
        nzb nzbVar = this.a;
        if (ek8.L((t97) nzbVar.c)) {
            nzbVar.U(View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE), i2);
            float f = 10;
            iMax2 = Math.max(iMax2, (a24.X(dh4.c().getDisplayMetrics().density * f) * 2) + nzbVar.L());
            measuredHeight = rf0.b(f, dh4.c().getDisplayMetrics().density, nzbVar.K(), measuredHeight);
        }
        setMeasuredDimension(iMax2, measuredHeight);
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
    }

    @Override // defpackage.i04
    public void setDateTextColor(int i) {
        this.B0.setTextColor$message_list_release(i);
    }

    @Override // defpackage.i04
    public void setDateViewStatus(dcf dcfVar) {
        this.B0.setStatus$message_list_release(dcfVar);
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
        this.x0.e(layout);
    }

    @Override // defpackage.yxc
    public void setSenderNameColor(int i) {
        this.x0.f(i);
    }

    @Override // defpackage.i0c
    public void setStackFromEnd(boolean z) {
        this.a.Z = z;
    }
}
