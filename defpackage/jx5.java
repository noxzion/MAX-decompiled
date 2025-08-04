package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.a;
import androidx.fragment.app.c;
import androidx.fragment.app.e;
import androidx.fragment.app.strictmode.FragmentTagUsageViolation;

/* loaded from: classes.dex */
public final class jx5 implements LayoutInflater.Factory2 {
    public final c a;

    public jx5(c cVar) {
        this.a = cVar;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        e eVarG;
        boolean zEquals = FragmentContainerView.class.getName().equals(str);
        c cVar = this.a;
        if (zEquals) {
            return new FragmentContainerView(context, attributeSet, cVar);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, kwb.Fragment);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(kwb.Fragment_android_name);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(kwb.Fragment_android_id, -1);
        String string = typedArrayObtainStyledAttributes.getString(kwb.Fragment_android_tag);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue != null) {
            try {
                zIsAssignableFrom = a.class.isAssignableFrom(nx5.b(context.getClassLoader(), attributeValue));
            } catch (ClassNotFoundException unused) {
                zIsAssignableFrom = false;
            }
            if (zIsAssignableFrom) {
                int id = view != null ? view.getId() : 0;
                if (id == -1 && resourceId == -1 && string == null) {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                }
                a aVarD = resourceId != -1 ? cVar.D(resourceId) : null;
                if (aVarD == null && string != null) {
                    aVarD = cVar.E(string);
                }
                if (aVarD == null && id != -1) {
                    aVarD = cVar.D(id);
                }
                if (aVarD == null) {
                    nx5 nx5VarJ = cVar.J();
                    context.getClassLoader();
                    aVarD = nx5VarJ.a(attributeValue);
                    aVarD.D0 = true;
                    aVarD.N0 = resourceId != 0 ? resourceId : id;
                    aVarD.O0 = id;
                    aVarD.P0 = string;
                    aVarD.E0 = true;
                    aVarD.J0 = cVar;
                    hx5 hx5Var = cVar.w;
                    aVarD.K0 = hx5Var;
                    Context context2 = hx5Var.B0;
                    aVarD.G0(attributeSet, aVarD.b);
                    eVarG = cVar.a(aVarD);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        aVarD.toString();
                        Integer.toHexString(resourceId);
                    }
                } else {
                    if (aVarD.E0) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                    }
                    aVarD.E0 = true;
                    aVarD.J0 = cVar;
                    hx5 hx5Var2 = cVar.w;
                    aVarD.K0 = hx5Var2;
                    Context context3 = hx5Var2.B0;
                    aVarD.G0(attributeSet, aVarD.b);
                    eVarG = cVar.g(aVarD);
                    if (Log.isLoggable("FragmentManager", 2)) {
                        aVarD.toString();
                        Integer.toHexString(resourceId);
                    }
                }
                ViewGroup viewGroup = (ViewGroup) view;
                by5 by5Var = cy5.a;
                cy5.b(new FragmentTagUsageViolation(aVarD, "Attempting to use <fragment> tag to add fragment " + aVarD + " to container " + viewGroup));
                cy5.a(aVarD).getClass();
                aVarD.X0 = viewGroup;
                eVarG.k();
                eVarG.j();
                View view2 = aVarD.Y0;
                if (view2 == null) {
                    throw new IllegalStateException(wn6.i("Fragment ", attributeValue, " did not create a view."));
                }
                if (resourceId != 0) {
                    view2.setId(resourceId);
                }
                if (aVarD.Y0.getTag() == null) {
                    aVarD.Y0.setTag(string);
                }
                aVarD.Y0.addOnAttachStateChangeListener(new q40(this, eVarG));
                return aVarD.Y0;
            }
        }
        return null;
    }
}
