package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;
import android.widget.ImageView;
import defpackage.am7;
import defpackage.b9;
import defpackage.bn4;
import defpackage.eke;
import defpackage.jn;
import defpackage.od3;
import defpackage.vhe;
import defpackage.ylb;

/* loaded from: classes.dex */
public class AppCompatImageButton extends ImageButton {
    public final b9 a;
    public final jn b;
    public boolean c;

    public AppCompatImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, ylb.imageButtonStyle);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        b9 b9Var = this.a;
        if (b9Var != null) {
            b9Var.i();
        }
        jn jnVar = this.b;
        if (jnVar != null) {
            jnVar.h();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        b9 b9Var = this.a;
        if (b9Var != null) {
            return b9Var.B();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        b9 b9Var = this.a;
        if (b9Var != null) {
            return b9Var.C();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        od3 od3Var;
        jn jnVar = this.b;
        if (jnVar == null || (od3Var = (od3) jnVar.o) == null) {
            return null;
        }
        return (ColorStateList) od3Var.d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        od3 od3Var;
        jn jnVar = this.b;
        if (jnVar == null || (od3Var = (od3) jnVar.o) == null) {
            return null;
        }
        return (PorterDuff.Mode) od3Var.e;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return ((((ImageView) this.b.c).getBackground() instanceof RippleDrawable) ^ true) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        b9 b9Var = this.a;
        if (b9Var != null) {
            b9Var.I();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        b9 b9Var = this.a;
        if (b9Var != null) {
            b9Var.J(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        jn jnVar = this.b;
        if (jnVar != null) {
            jnVar.h();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        jn jnVar = this.b;
        if (jnVar != null && drawable != null && !this.c) {
            jnVar.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (jnVar != null) {
            jnVar.h();
            if (this.c) {
                return;
            }
            ImageView imageView = (ImageView) jnVar.c;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(jnVar.b);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        jn jnVar = this.b;
        ImageView imageView = (ImageView) jnVar.c;
        if (i != 0) {
            Drawable drawableN = am7.n(imageView.getContext(), i);
            if (drawableN != null) {
                bn4.a(drawableN);
            }
            imageView.setImageDrawable(drawableN);
        } else {
            imageView.setImageDrawable(null);
        }
        jnVar.h();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        jn jnVar = this.b;
        if (jnVar != null) {
            jnVar.h();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        b9 b9Var = this.a;
        if (b9Var != null) {
            b9Var.P(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        b9 b9Var = this.a;
        if (b9Var != null) {
            b9Var.Q(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        jn jnVar = this.b;
        if (jnVar != null) {
            if (((od3) jnVar.o) == null) {
                jnVar.o = new od3(2);
            }
            od3 od3Var = (od3) jnVar.o;
            od3Var.d = colorStateList;
            od3Var.c = true;
            jnVar.h();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        jn jnVar = this.b;
        if (jnVar != null) {
            if (((od3) jnVar.o) == null) {
                jnVar.o = new od3(2);
            }
            od3 od3Var = (od3) jnVar.o;
            od3Var.e = mode;
            od3Var.b = true;
            jnVar.h();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        eke.a(context);
        this.c = false;
        vhe.a(getContext(), this);
        b9 b9Var = new b9(this);
        this.a = b9Var;
        b9Var.F(attributeSet, i);
        jn jnVar = new jn(this);
        this.b = jnVar;
        jnVar.E(attributeSet, i);
    }
}
