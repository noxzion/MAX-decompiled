package com.facebook.drawee.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.net.Uri;
import android.util.AttributeSet;
import defpackage.a76;
import defpackage.ez3;
import defpackage.fye;
import defpackage.n0;
import defpackage.n06;
import defpackage.o3e;
import defpackage.tr6;
import defpackage.uvb;
import defpackage.ywa;

@Deprecated
/* loaded from: classes.dex */
public class SimpleDraweeView extends a76 {
    public static o3e A0;
    public n0 z0;

    public SimpleDraweeView(Context context) {
        super(context);
        l(context, null);
    }

    public n0 getControllerBuilder() {
        return this.z0;
    }

    public final void l(Context context, AttributeSet attributeSet) {
        int resourceId;
        try {
            n06.s();
            if (isInEditMode()) {
                getTopLevelDrawable().setVisible(true, false);
                getTopLevelDrawable().invalidateSelf();
            } else {
                ez3.n(A0, "SimpleDraweeView was not initialized!");
                this.z0 = (n0) A0.get();
            }
            if (attributeSet != null) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, uvb.SimpleDraweeView);
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(uvb.SimpleDraweeView_actualImageUri)) {
                        m(Uri.parse(typedArrayObtainStyledAttributes.getString(uvb.SimpleDraweeView_actualImageUri)));
                    } else if (typedArrayObtainStyledAttributes.hasValue(uvb.SimpleDraweeView_actualImageResource) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(uvb.SimpleDraweeView_actualImageResource, -1)) != -1) {
                        if (isInEditMode()) {
                            setImageResource(resourceId);
                        } else {
                            setActualImageResource(resourceId);
                        }
                    }
                    typedArrayObtainStyledAttributes.recycle();
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
            }
            n06.s();
        } catch (Throwable th2) {
            n06.s();
            throw th2;
        }
    }

    public final void m(Uri uri) {
        n0 n0Var = this.z0;
        n0Var.d = null;
        ywa ywaVar = (ywa) n0Var;
        ywaVar.c(uri);
        ywaVar.l = getController();
        setController(ywaVar.a());
    }

    public void setActualImageResource(int i) {
        m(fye.c(i));
    }

    public void setImageRequest(tr6 tr6Var) {
        n0 n0Var = this.z0;
        n0Var.e = tr6Var;
        n0Var.l = getController();
        setController(n0Var.a());
    }

    @Override // defpackage.on4, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
    }

    @Override // defpackage.on4, android.widget.ImageView
    public void setImageURI(Uri uri) {
        m(uri);
    }

    public void setImageURI(String str) {
        m(str != null ? Uri.parse(str) : null);
    }

    public SimpleDraweeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        l(context, attributeSet);
    }

    public SimpleDraweeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        l(context, attributeSet);
    }
}
