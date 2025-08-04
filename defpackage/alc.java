package defpackage;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.AndroidViewModel;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class alc implements zaf {
    public final Application a;
    public final yaf b;
    public final Bundle c;
    public final pc7 d;
    public final mm e;

    public alc(Application application, zkc zkcVar, Bundle bundle) {
        yaf yafVar;
        this.e = zkcVar.y();
        this.d = zkcVar.R();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            if (yaf.c == null) {
                yaf.c = new yaf(application);
            }
            yafVar = yaf.c;
        } else {
            yafVar = new yaf(null);
        }
        this.b = yafVar;
    }

    @Override // defpackage.zaf
    public final uaf a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return d(cls, canonicalName);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // defpackage.zaf
    public final uaf b(Class cls, pb9 pb9Var) {
        dr9 dr9Var = dr9.X;
        LinkedHashMap linkedHashMap = pb9Var.a;
        String str = (String) linkedHashMap.get(dr9Var);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (linkedHashMap.get(gp0.h) == null || linkedHashMap.get(gp0.i) == null) {
            if (this.d != null) {
                return d(cls, str);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) linkedHashMap.get(yaf.d);
        boolean zIsAssignableFrom = AndroidViewModel.class.isAssignableFrom(cls);
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? blc.a(cls, blc.b) : blc.a(cls, blc.a);
        return constructorA == null ? this.b.b(cls, pb9Var) : (!zIsAssignableFrom || application == null) ? blc.b(cls, constructorA, gp0.g(pb9Var)) : blc.b(cls, constructorA, application, gp0.g(pb9Var));
    }

    public final uaf d(Class cls, String str) {
        pc7 pc7Var = this.d;
        if (pc7Var == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean zIsAssignableFrom = AndroidViewModel.class.isAssignableFrom(cls);
        Application application = this.a;
        Constructor constructorA = (!zIsAssignableFrom || application == null) ? blc.a(cls, blc.b) : blc.a(cls, blc.a);
        if (constructorA == null) {
            if (application != null) {
                return this.b.a(cls);
            }
            if (abf.a == null) {
                abf.a = new abf();
            }
            return abf.a.a(cls);
        }
        mm mmVar = this.e;
        Bundle bundleC = mmVar.c(str);
        Class[] clsArr = tkc.f;
        tkc tkcVarO = kjd.o(bundleC, this.c);
        ukc ukcVar = new ukc(str, tkcVarO);
        ukcVar.a(mmVar, pc7Var);
        ob7 ob7Var = pc7Var.d;
        if (ob7Var == ob7.b || ob7Var.a(ob7.o)) {
            mmVar.g();
        } else {
            pc7Var.a(new z84(pc7Var, 3, mmVar));
        }
        uaf uafVarB = (!zIsAssignableFrom || application == null) ? blc.b(cls, constructorA, tkcVarO) : blc.b(cls, constructorA, application, tkcVarO);
        uafVarB.a("androidx.lifecycle.savedstate.vm.tag", ukcVar);
        return uafVarB;
    }
}
