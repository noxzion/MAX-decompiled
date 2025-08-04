package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class k18 {
    public boolean a;
    public int b;
    public final Object c;
    public final Object d;
    public final Serializable e;
    public final Cloneable f;
    public final Cloneable g;
    public Object h;

    /* JADX WARN: Type inference failed for: r0v1, types: [float[], java.lang.Cloneable] */
    /* JADX WARN: Type inference failed for: r1v2, types: [float[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r1v3, types: [float[], java.lang.Cloneable] */
    public k18() {
        this.c = new int[2];
        this.d = new float[2];
        this.e = new float[2];
        this.f = new float[2];
        this.g = new float[2];
        this.h = null;
        b();
    }

    public void a() {
        yr yrVar = ((wd8) this.h).X;
        l18 l18Var = (l18) this.d;
        u18 u18Var = l18Var.e;
        u18Var.getClass();
        if (yrVar.get(((v18) u18Var).a.getBinder()) != l18Var) {
            int i = wd8.A0;
            return;
        }
        int i2 = this.b & 1;
        Bundle bundle = (Bundle) this.f;
        if (i2 != 0) {
            int i3 = wd8.A0;
        }
        try {
            u18 u18Var2 = l18Var.e;
            String str = (String) this.e;
            Bundle bundle2 = (Bundle) this.g;
            v18 v18Var = (v18) u18Var2;
            v18Var.getClass();
            Bundle bundle3 = new Bundle();
            bundle3.putString("data_media_item_id", str);
            bundle3.putBundle("data_options", bundle);
            bundle3.putBundle("data_notify_children_changed_options", bundle2);
            v18Var.a(3, bundle3);
        } catch (RemoteException unused) {
        }
    }

    public void b() {
        this.a = false;
        this.b = 0;
        for (int i = 0; i < 2; i++) {
            ((int[]) this.c)[i] = -1;
        }
    }

    public void c() {
        if (this.a) {
            throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + this.c);
        }
        this.a = true;
        a();
    }

    public void d() {
        uc4 uc4Var;
        if (this.a) {
            this.a = false;
            j1c j1cVar = (j1c) this.h;
            if (j1cVar == null || (uc4Var = (uc4) j1cVar.c) == null || uc4Var.d) {
                return;
            }
            uc4Var.j.set(uc4Var.k);
        }
    }

    public k18(wd8 wd8Var, Object obj, l18 l18Var, String str, Bundle bundle) {
        this.h = wd8Var;
        this.d = l18Var;
        this.e = str;
        this.f = bundle;
        this.g = null;
        this.c = obj;
    }
}
