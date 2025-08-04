package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class gda extends LinearLayout implements mhe {
    public static final /* synthetic */ k77[] z0 = {new hc9(gda.class, "isIndicatorVisible", "isIndicatorVisible()Z"), c3d.g(m7c.a, gda.class, "tabItem", "getTabItem()Lone/me/common/tablayout/model/OneMeBaseTabItemModel;")};
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 o;
    public final fda w0;
    public final fda x0;
    public e9e y0;

    public gda(Context context) {
        super(context, null);
        this.a = ez3.O(3, new t2a(context, 8));
        this.b = ez3.O(3, new t2a(context, 9));
        this.c = ez3.O(3, new t2a(context, 10));
        this.o = ez3.O(3, new zu4(context, 26, this));
        this.w0 = new fda(this);
        this.x0 = new fda((sz9) sz9.g.getValue(), this);
        this.y0 = iu7.Z(getTabItem().c, km4.y0.r(this));
        setOrientation(0);
        setGravity(17);
        setLayoutParams(new ViewGroup.LayoutParams(-2, -1));
        setClipToPadding(false);
    }

    public static final void a(gda gdaVar) {
        gdaVar.setText(gdaVar.getTabItem().b);
        gdaVar.y0 = iu7.Z(gdaVar.getTabItem().c, km4.y0.r(gdaVar));
        Drawable drawable = gdaVar.getTabItem().e;
        t97 t97Var = gdaVar.b;
        if (drawable != null) {
            ImageView imageView = (ImageView) t97Var.getValue();
            imageView.setImageDrawable(drawable);
            ek8.d(gdaVar, imageView, Integer.valueOf(gdaVar.b(imageView.getId())));
        }
        k77 k77Var = z0[0];
        boolean zBooleanValue = ((Boolean) gdaVar.w0.b).booleanValue();
        t97 t97Var2 = gdaVar.o;
        t97 t97Var3 = gdaVar.c;
        if (zBooleanValue) {
            fja fjaVar = gdaVar.getTabItem().d;
            if (fjaVar instanceof pz9) {
                t3a t3aVar = (t3a) t97Var3.getValue();
                ek8.d(gdaVar, t3aVar, Integer.valueOf(gdaVar.b(t3aVar.getId())));
            } else {
                if (hhd.f(fjaVar, qz9.e)) {
                    f4a f4aVar = (f4a) t97Var2.getValue();
                    f4aVar.setVisibility(gdaVar.y0.d ? 0 : 8);
                    ek8.d(gdaVar, f4aVar, Integer.valueOf(gdaVar.b(f4aVar.getId())));
                } else {
                    if (!hhd.f(fjaVar, rz9.e)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (t97Var2.a()) {
                        ((f4a) t97Var2.getValue()).setVisibility(8);
                    }
                    if (t97Var3.a()) {
                        ((t3a) t97Var3.getValue()).setVisibility(8);
                    }
                }
            }
        }
        gdaVar.c();
        boolean zA = t97Var.a();
        t97 t97Var4 = gdaVar.a;
        if (zA) {
            ImageView imageView2 = (ImageView) t97Var.getValue();
            if (imageView2.getVisibility() == 0) {
                ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMarginEnd(a24.X(((ek8.L(t97Var4) || ek8.L(t97Var2) || ek8.L(t97Var3)) ? 4 : 0) * dh4.c().getDisplayMetrics().density));
                imageView2.setLayoutParams(marginLayoutParams);
            }
        }
        if (t97Var4.a()) {
            TextView textView = (TextView) t97Var4.getValue();
            if (textView.getVisibility() == 0) {
                ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
                if (layoutParams2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.setMarginEnd(a24.X(((ek8.L(t97Var2) || ek8.L(t97Var3)) ? 4 : 0) * dh4.c().getDisplayMetrics().density));
                textView.setLayoutParams(marginLayoutParams2);
            }
        }
        gdaVar.requestLayout();
        gdaVar.invalidate();
    }

    public static /* synthetic */ void getTabItem$annotations() {
    }

    private final void setText(CharSequence charSequence) {
        TextView textView = (TextView) this.a.getValue();
        textView.setText(charSequence);
        ek8.d(this, textView, Integer.valueOf(b(textView.getId())));
    }

    public final int b(int i) {
        if (i == qhc.y0) {
            return 0;
        }
        if (i == qhc.A0) {
            return myc.J(pfa.o(this)) / 2;
        }
        if (i == qhc.z0) {
            return myc.J(pfa.o(this)) - 1;
        }
        return -1;
    }

    public final void c() {
        t97 t97Var = this.a;
        if (t97Var.a()) {
            ((TextView) t97Var.getValue()).setTextColor(this.y0.b);
        }
        t97 t97Var2 = this.b;
        if (t97Var2.a()) {
            ((ImageView) t97Var2.getValue()).setImageTintList(ColorStateList.valueOf(this.y0.a));
        }
        k77 k77Var = z0[0];
        if (((Boolean) this.w0.b).booleanValue()) {
            fja fjaVar = getTabItem().d;
            boolean zF = hhd.f(fjaVar, qz9.e);
            t97 t97Var3 = this.o;
            if (zF) {
                if (t97Var3.a()) {
                    ((f4a) t97Var3.getValue()).setVisibility(this.y0.d ? 0 : 8);
                    return;
                }
                return;
            }
            boolean z = fjaVar instanceof pz9;
            t97 t97Var4 = this.c;
            if (!z) {
                if (!hhd.f(fjaVar, rz9.e)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (t97Var4.a()) {
                    ((t3a) t97Var4.getValue()).setVisibility(8);
                }
                if (t97Var3.a()) {
                    ((f4a) t97Var3.getValue()).setVisibility(8);
                    return;
                }
                return;
            }
            boolean z2 = this.y0.d && ((pz9) fjaVar).e != 0;
            if (t97Var4.a()) {
                t3a t3aVar = (t3a) t97Var4.getValue();
                t3aVar.setVisibility(z2 ? 0 : 8);
                int iT = hr1.t(getTabItem().c);
                o3a o3aVar = o3a.a;
                if (iT != 0) {
                    if (iT == 1) {
                        o3aVar = o3a.c;
                    } else if (iT != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                t3aVar.setAppearance(o3aVar);
                t3aVar.g(((pz9) fjaVar).e, true);
            }
        }
    }

    public final sz9 getTabItem() {
        k77 k77Var = z0[1];
        return (sz9) this.x0.b;
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.y0 = iu7.Z(getTabItem().c, pdaVar);
        c();
        km4.d(km4.y0.n(getContext()), this);
    }

    public final void setIndicatorVisible(boolean z) {
        this.w0.o1(this, z0[0], Boolean.valueOf(z));
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        if (z != isSelected()) {
            setTabItem(sz9.a(getTabItem(), null, z ? 1 : 2, null, 59));
        }
        super.setSelected(z);
    }

    public final void setTabItem(sz9 sz9Var) {
        this.x0.o1(this, z0[1], sz9Var);
    }
}
