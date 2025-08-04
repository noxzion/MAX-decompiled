package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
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
public final class sb1 extends ViewGroup implements i04, yxc, i0c, vxc {
    public final int A0;
    public final int B0;
    public boolean C0;
    public boolean D0;
    public final nzb a;
    public final txc b;
    public final r7e c;
    public final zxc o;
    public final TextView w0;
    public final TextView x0;
    public final AppCompatImageView y0;
    public final h04 z0;

    public sb1(Context context) {
        nzb nzbVar = new nzb();
        txc txcVar = new txc();
        super(context);
        this.a = nzbVar;
        this.b = txcVar;
        this.c = new r7e(new c6(26, this));
        this.o = new zxc(this);
        TextView textView = new TextView(context);
        nge ngeVar = nte.a;
        jp2.i.b(textView, yq4.b);
        textView.setTextColor(getTitleColor());
        textView.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        this.w0 = textView;
        TextView textView2 = new TextView(context);
        jp2.f.b(textView2, yq4.b);
        textView2.setTextColor(getSubtitleColor());
        textView2.setMaxLines(1);
        textView2.setEllipsize(truncateAt);
        this.x0 = textView2;
        AppCompatImageView appCompatImageView = new AppCompatImageView(context, null);
        appCompatImageView.setBackground(getIconBackground());
        int iX = a24.X(6 * dh4.c().getDisplayMetrics().density);
        appCompatImageView.setPadding(iX, iX, iX, iX);
        this.y0 = appCompatImageView;
        h04 h04Var = new h04(context);
        h04Var.setBackgroundEnabled$message_list_release(false);
        this.z0 = h04Var;
        this.A0 = a24.X(10 * dh4.c().getDisplayMetrics().density);
        int iX2 = a24.X(40 * dh4.c().getDisplayMetrics().density);
        this.B0 = iX2;
        nzbVar.b = this;
        txcVar.b = this;
        setLayoutParams(new ViewGroup.MarginLayoutParams(-2, -2));
        addView(appCompatImageView, new ViewGroup.LayoutParams(iX2, iX2));
        addView(textView, new ViewGroup.LayoutParams(-2, -2));
        addView(textView2, new ViewGroup.LayoutParams(-2, -2));
        addView(h04Var, new ViewGroup.LayoutParams(-2, -2));
        setClipChildren(true);
        setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        lu7 lu7Var = on8.y;
        pda pdaVarR = km4.y0.r(this);
        lu7Var.getClass();
        setBackground(lu7.g(pdaVarR));
        setWillNotDraw(false);
        setTransitionGroup(true);
    }

    public static ShapeDrawable a(sb1 sb1Var) {
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{dh4.c().getDisplayMetrics().density * 12.0f, dh4.c().getDisplayMetrics().density * 12.0f, dh4.c().getDisplayMetrics().density * 12.0f, dh4.c().getDisplayMetrics().density * 12.0f, dh4.c().getDisplayMetrics().density * 12.0f, dh4.c().getDisplayMetrics().density * 12.0f, dh4.c().getDisplayMetrics().density * 12.0f, dh4.c().getDisplayMetrics().density * 12.0f}, null, null));
        shapeDrawable.getPaint().setColor(sb1Var.getIconBackgroundColor());
        return shapeDrawable;
    }

    private final dr0 getColors() {
        return km4.y0.r(this).a().a(this.D0);
    }

    private final ShapeDrawable getIconBackground() {
        return (ShapeDrawable) this.c.getValue();
    }

    private final int getIconBackgroundColor() {
        return getColors().a.i;
    }

    private final int getIconColor() {
        boolean z = this.D0;
        s59 s59Var = km4.y0;
        return (z && this.C0) ? s59Var.r(this).getIcon().c : z ? s59Var.r(this).getIcon().f : getColors().c.f;
    }

    private final int getSubtitleColor() {
        return getColors().b.e;
    }

    private final int getTitleColor() {
        return getColors().b.d;
    }

    private final void setIcon(Drawable drawable) {
        AppCompatImageView appCompatImageView = this.y0;
        appCompatImageView.setImageDrawable(drawable);
        appCompatImageView.setImageTintList(ColorStateList.valueOf(getIconColor()));
    }

    private final void setSubtitle(CharSequence charSequence) {
        this.x0.setText(charSequence);
    }

    private final void setTitle(CharSequence charSequence) {
        this.w0.setText(charSequence);
    }

    public final void b() {
        this.w0.setTextColor(getTitleColor());
        this.x0.setTextColor(getSubtitleColor());
        this.y0.setImageTintList(ColorStateList.valueOf(getIconColor()));
        getIconBackground().getPaint().setColor(getIconBackgroundColor());
        this.z0.setTextColor$message_list_release(getColors().c.a);
    }

    public final void c(pz0 pz0Var) {
        this.D0 = pz0Var.f;
        this.C0 = pz0Var.c;
        setTitle(pz0Var.a);
        setSubtitle(pz0Var.b);
        setIcon(pz0Var.d);
    }

    @Override // defpackage.i0c
    public final void f(yr8 yr8Var, boolean z) {
        this.a.f(yr8Var, z);
    }

    @Override // defpackage.i04
    public final void g(CharSequence charSequence, boolean z) {
        k77[] k77VarArr = h04.H0;
        this.z0.c(charSequence, false);
    }

    public int getAliasWidthWithPaddings() {
        return this.b.h0();
    }

    @Override // defpackage.i0c
    public final void k(dr0 dr0Var, boolean z) {
        this.a.k(dr0Var, z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iB;
        zxc zxcVar = this.o;
        boolean zL = ek8.L(zxcVar.b);
        int i5 = this.A0;
        if (zL) {
            zxcVar.c(i5, i5);
            iB = rf0.b(4, dh4.c().getDisplayMetrics().density, zxcVar.a(), i5);
        } else {
            iB = i5;
        }
        txc txcVar = this.b;
        if (ek8.L((t97) txcVar.c) && ek8.L(zxcVar.b)) {
            txcVar.T((getMeasuredWidth() - i5) - txcVar.L(), ((zxcVar.a() / 2) - (txcVar.K() / 2)) + i5);
        }
        AppCompatImageView appCompatImageView = this.y0;
        int i6 = this.B0;
        int i7 = i5 + i6;
        n1g.C(appCompatImageView, i5, iB, i7, i6 + iB);
        int i8 = i7 + i5;
        TextView textView = this.w0;
        n1g.D(textView, i8, iB, 0, 12);
        int measuredHeight = textView.getMeasuredHeight() + iB;
        TextView textView2 = this.x0;
        n1g.D(textView2, i8, measuredHeight, 0, 12);
        int measuredHeight2 = textView2.getMeasuredHeight() + measuredHeight;
        nzb nzbVar = this.a;
        if (ek8.L((t97) nzbVar.c)) {
            float f = 10;
            nzbVar.T(a24.X(f * dh4.c().getDisplayMetrics().density), me4.c(f, dh4.c().getDisplayMetrics().density, measuredHeight2));
        }
        int measuredWidth = getMeasuredWidth();
        h04 h04Var = this.z0;
        n1g.D(h04Var, (measuredWidth - h04Var.getMeasuredWidth()) - i5, me4.p(4, dh4.c().getDisplayMetrics().density, getMeasuredHeight() - h04Var.getMeasuredHeight()), 0, 12);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int iH0;
        float f = 10;
        int iL = rf0.l(f, dh4.c().getDisplayMetrics().density, 2, View.MeasureSpec.getSize(i));
        int iX = a24.X(8 * dh4.c().getDisplayMetrics().density) * 2;
        txc txcVar = this.b;
        boolean zL = ek8.L((t97) txcVar.c);
        zxc zxcVar = this.o;
        if (zL && ek8.L(zxcVar.b)) {
            txcVar.U(View.MeasureSpec.makeMeasureSpec(iL, Integer.MIN_VALUE), i2);
        }
        if (ek8.L(zxcVar.b)) {
            zxcVar.d(View.MeasureSpec.makeMeasureSpec(iL, Integer.MIN_VALUE), i2);
            iH0 = txcVar.h0() + zxcVar.b();
            iX = rf0.b(4, dh4.c().getDisplayMetrics().density, zxcVar.a(), iX);
        } else {
            iH0 = 0;
        }
        h04 h04Var = this.z0;
        h04Var.measure(i, i2);
        this.y0.measure(View.MeasureSpec.makeMeasureSpec(iL, 1073741824), i2);
        int i3 = this.B0;
        int i4 = this.A0;
        int i5 = iL - (i3 + i4);
        TextView textView = this.w0;
        textView.measure(View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE), i2);
        TextView textView2 = this.x0;
        textView2.measure(View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE), i2);
        int iMin = (i4 * 2) + Math.min(iL, h04Var.getMeasuredWidth() + Math.max(textView.getMeasuredWidth(), Math.max(textView2.getMeasuredWidth(), iH0)) + i3);
        int measuredHeight = h04Var.getMeasuredHeight() + textView.getMeasuredHeight() + textView2.getMeasuredHeight() + iX;
        nzb nzbVar = this.a;
        if (ek8.L((t97) nzbVar.c)) {
            nzbVar.U(View.MeasureSpec.makeMeasureSpec(iL, Integer.MIN_VALUE), i2);
            iMin = Math.max(iMin, nzbVar.L());
            measuredHeight = rf0.b(f, dh4.c().getDisplayMetrics().density, nzbVar.K(), measuredHeight);
        }
        setMeasuredDimension(iMin, measuredHeight);
    }

    @Override // defpackage.i0c
    public final void q(boolean z) {
        this.a.q(z);
    }

    @Override // defpackage.vxc
    public void setAlias(Layout layout) {
        this.b.setAlias(layout);
    }

    @Override // defpackage.vxc
    public void setAliasColor(int i) {
        this.b.setAliasColor(i);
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
        this.z0.setTextColor$message_list_release(i);
    }

    @Override // defpackage.i04
    public void setDateViewStatus(dcf dcfVar) {
        this.z0.setStatus$message_list_release(dcfVar);
    }

    @Override // defpackage.i0c
    public void setIsIncoming(boolean z) {
        this.a.o = z;
    }

    @Override // defpackage.i0c
    public void setOnClickListener(u16 u16Var) {
        this.a.X = u16Var;
    }

    @Override // defpackage.yxc
    public void setSenderName(Layout layout) {
        this.o.e(layout);
    }

    @Override // defpackage.yxc
    public void setSenderNameColor(int i) {
        this.o.f(i);
    }

    @Override // defpackage.i0c
    public void setStackFromEnd(boolean z) {
        this.a.Z = z;
    }
}
