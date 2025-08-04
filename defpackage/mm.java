package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import android.widget.CompoundButton;
import android.widget.TextView;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class mm {
    public Parcelable a;
    public Object b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final Object f;

    public /* synthetic */ mm(TextView textView) {
        this.a = null;
        this.b = null;
        this.c = false;
        this.d = false;
        this.f = textView;
    }

    public void a() {
        CompoundButton compoundButton = (CompoundButton) this.f;
        Drawable drawableA = m93.a(compoundButton);
        if (drawableA != null) {
            if (this.c || this.d) {
                Drawable drawableMutate = drawableA.mutate();
                if (this.c) {
                    um4.h(drawableMutate, (ColorStateList) this.a);
                }
                if (this.d) {
                    um4.i(drawableMutate, (PorterDuff.Mode) this.b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    public void b() {
        CheckedTextView checkedTextView = (CheckedTextView) this.f;
        Drawable checkMarkDrawable = checkedTextView.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.c || this.d) {
                Drawable drawableMutate = checkMarkDrawable.mutate();
                if (this.c) {
                    um4.h(drawableMutate, (ColorStateList) this.a);
                }
                if (this.d) {
                    um4.i(drawableMutate, (PorterDuff.Mode) this.b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(checkedTextView.getDrawableState());
                }
                checkedTextView.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    public Bundle c(String str) {
        if (!this.d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component".toString());
        }
        Bundle bundle = (Bundle) this.a;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        Bundle bundle3 = (Bundle) this.a;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = (Bundle) this.a;
        if (bundle4 == null || bundle4.isEmpty()) {
            this.a = null;
        }
        return bundle2;
    }

    public ykc d() {
        String str;
        ykc ykcVar;
        Iterator it = ((ijc) this.f).iterator();
        do {
            ejc ejcVar = (ejc) it;
            if (!ejcVar.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) ejcVar.next();
            str = (String) entry.getKey();
            ykcVar = (ykc) entry.getValue();
        } while (!hhd.f(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return ykcVar;
    }

    public void e(AttributeSet attributeSet, int i) {
        int resourceId;
        int resourceId2;
        Object obj = this.f;
        CompoundButton compoundButton = (CompoundButton) obj;
        ydc ydcVarD = ydc.D(compoundButton.getContext(), attributeSet, nwb.CompoundButton, i, 0);
        TypedArray typedArray = (TypedArray) ydcVarD.c;
        CompoundButton compoundButton2 = (CompoundButton) obj;
        Context context = compoundButton2.getContext();
        int[] iArr = nwb.CompoundButton;
        WeakHashMap weakHashMap = eaf.a;
        z9f.d(compoundButton2, context, iArr, attributeSet, (TypedArray) ydcVarD.c, i, 0);
        try {
            if (typedArray.hasValue(nwb.CompoundButton_buttonCompat) && (resourceId2 = typedArray.getResourceId(nwb.CompoundButton_buttonCompat, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(am7.n(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
            } else if (typedArray.hasValue(nwb.CompoundButton_android_button) && (resourceId = typedArray.getResourceId(nwb.CompoundButton_android_button, 0)) != 0) {
                compoundButton.setButtonDrawable(am7.n(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(nwb.CompoundButton_buttonTint)) {
                l93.c(compoundButton, ydcVarD.w(nwb.CompoundButton_buttonTint));
            }
            if (typedArray.hasValue(nwb.CompoundButton_buttonTintMode)) {
                l93.d(compoundButton, bn4.c(typedArray.getInt(nwb.CompoundButton_buttonTintMode, -1), null));
            }
        } finally {
            ydcVarD.E();
        }
    }

    public void f(String str, ykc ykcVar) {
        if (((ykc) ((ijc) this.f).b(str, ykcVar)) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered".toString());
        }
    }

    public void g() {
        if (!this.e) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState".toString());
        }
        gm gmVar = (gm) this.b;
        if (gmVar == null) {
            gmVar = new gm(this);
        }
        this.b = gmVar;
        try {
            xa7.class.getDeclaredConstructor(null);
            gm gmVar2 = (gm) this.b;
            if (gmVar2 != null) {
                ((LinkedHashSet) gmVar2.b).add(xa7.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + xa7.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public mm() {
        this.f = new ijc();
        this.e = true;
    }
}
