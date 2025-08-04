package androidx.fragment.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import defpackage.c3d;
import defpackage.gy5;
import defpackage.hc9;
import defpackage.hd0;
import defpackage.im;
import defpackage.jr;
import defpackage.k77;
import defpackage.m7c;
import defpackage.nx5;
import defpackage.sy6;
import defpackage.vgc;
import defpackage.vx5;
import defpackage.wr3;
import defpackage.x54;
import defpackage.xr3;
import java.util.ArrayList;
import java.util.ListIterator;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;
import ru.ok.messages.location.FrgLocationMap;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B9\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/fragment/app/FragmentWrapperWidget;", "Lone/me/sdk/arch/Widget;", "<init>", "()V", "", "fragmentId", "Ljava/lang/Class;", "Landroidx/fragment/app/a;", "fragmentClass", "", "fragmentTag", "Landroid/os/Bundle;", "args", "(ILjava/lang/Class;Ljava/lang/String;Landroid/os/Bundle;)V", "arch_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class FragmentWrapperWidget extends Widget {
    public static final /* synthetic */ k77[] X = {new hc9(FragmentWrapperWidget.class, "fragmentId", "getFragmentId()I"), c3d.g(m7c.a, FragmentWrapperWidget.class, "fragmentClass", "getFragmentClass()Ljava/lang/String;"), new hc9(FragmentWrapperWidget.class, "fragmentTag", "getFragmentTag()Ljava/lang/String;"), new hc9(FragmentWrapperWidget.class, "fragmentArgs", "getFragmentArgs()Landroid/os/Bundle;")};
    public final jr a;
    public final jr b;
    public final jr c;
    public final jr o;

    public FragmentWrapperWidget() {
        super(null, 0, 3, null);
        this.a = new jr(Integer.class, "widget:fragment:id");
        this.b = new jr(String.class, ":widget:fragment:class");
        this.c = new jr(String.class, "widget:fragment:tag");
        this.o = new jr(Bundle.class, "widget:fragment:args");
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig */
    public final sy6 getB() {
        sy6 sy6Var = sy6.c;
        return sy6.d;
    }

    public final vx5 l0() {
        Activity activity = getActivity();
        im imVar = activity instanceof im ? (im) activity : null;
        if (imVar != null) {
            return imVar.P();
        }
        return null;
    }

    public final a m0() {
        vx5 vx5VarL0 = l0();
        if (vx5VarL0 == null) {
            return null;
        }
        k77 k77Var = X[0];
        return vx5VarL0.D(((Number) this.a.a(this)).intValue());
    }

    @Override // defpackage.rr3
    public final void onAttach(View view) {
        a aVarM0 = m0();
        if (aVarM0 != null) {
            aVarM0.v0(getContext());
        }
    }

    @Override // defpackage.rr3
    public final void onChangeEnded(wr3 wr3Var, xr3 xr3Var) {
        vx5 vx5VarL0;
        a aVarM0;
        if (xr3Var.b || (vx5VarL0 = l0()) == null || (aVarM0 = m0()) == null) {
            return;
        }
        hd0 hd0Var = new hd0(vx5VarL0);
        hd0Var.h(aVarM0);
        hd0Var.d(true);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Object objPrevious;
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        k77[] k77VarArr = X;
        k77 k77Var = k77VarArr[0];
        frameLayout.setId(((Number) this.a.a(this)).intValue());
        vx5 vx5VarL0 = l0();
        if (vx5VarL0 == null) {
            return frameLayout;
        }
        a aVarD = vx5VarL0.D(frameLayout.getId());
        k77 k77Var2 = k77VarArr[1];
        String str = (String) this.b.a(this);
        if (aVarD == null) {
            nx5 nx5VarJ = vx5VarL0.J();
            frameLayout.getContext().getClassLoader();
            aVarD = nx5VarJ.a(str);
            int i = aVarD.N0;
            aVarD.N0 = i;
            aVarD.O0 = i;
            aVarD.P0 = aVarD.P0;
            aVarD.J0 = vx5VarL0;
            aVarD.K0 = vx5VarL0.w;
            k77 k77Var3 = k77VarArr[3];
            aVarD.Y0((Bundle) this.o.a(this));
            frameLayout.getContext();
            aVarD.G0(null, bundle);
            hd0 hd0Var = new hd0(vx5VarL0);
            hd0Var.o = true;
            k77 k77Var4 = k77VarArr[2];
            String str2 = (String) this.c.a(this);
            aVarD.X0 = frameLayout;
            aVarD.F0 = true;
            hd0Var.f(frameLayout.getId(), aVarD, str2, 1);
            if (hd0Var.g) {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
            hd0Var.q.B(hd0Var, true);
        }
        FrgLocationMap frgLocationMap = aVarD instanceof FrgLocationMap ? (FrgLocationMap) aVarD : null;
        if (frgLocationMap != null) {
            ArrayList arrayListE = getRouter().e();
            ListIterator listIterator = arrayListE.listIterator(arrayListE.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
                if (((vgc) objPrevious).a instanceof gy5) {
                    break;
                }
            }
            vgc vgcVar = (vgc) objPrevious;
            Object obj = vgcVar != null ? vgcVar.a : null;
            frgLocationMap.F1 = obj instanceof gy5 ? (gy5) obj : null;
        }
        View view = aVarD.Y0;
        if (view != null && view.getParent() == null) {
            aVarD.X0 = frameLayout;
            e eVarG = vx5VarL0.g(aVarD);
            eVarG.b();
            eVarG.k();
        }
        return frameLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroy() {
        a aVarM0 = m0();
        if (aVarM0 != null) {
            aVarM0.z0();
        }
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        a aVarM0 = m0();
        if (aVarM0 != null) {
            aVarM0.A0();
        }
    }

    @Override // defpackage.rr3
    public final void onDetach(View view) {
        a aVarM0 = m0();
        if (aVarM0 != null) {
            aVarM0.C0();
        }
    }

    public /* synthetic */ FragmentWrapperWidget(int i, Class cls, String str, Bundle bundle, int i2, x54 x54Var) {
        this(i, cls, (i2 & 4) != 0 ? null : str, (i2 & 8) != 0 ? null : bundle);
    }

    public FragmentWrapperWidget(int i, Class<? extends a> cls, String str, Bundle bundle) {
        this();
        k77[] k77VarArr = X;
        k77 k77Var = k77VarArr[0];
        this.a.b(this, Integer.valueOf(i));
        String name = cls.getName();
        k77 k77Var2 = k77VarArr[1];
        this.b.b(this, name);
        k77 k77Var3 = k77VarArr[2];
        this.c.b(this, str);
        k77 k77Var4 = k77VarArr[3];
        this.o.b(this, bundle);
    }
}
