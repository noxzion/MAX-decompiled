package defpackage;

import android.os.Bundle;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class t48 {
    public final w38 a;
    public final cya b;
    public final a88 c;
    public final List d;
    public final CharSequence e;
    public final int f;
    public final int g;
    public final Bundle h;

    public t48() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = Collections.emptyList();
        this.e = null;
        this.f = 0;
        this.g = 0;
        this.h = Bundle.EMPTY;
    }

    public t48(w38 w38Var, cya cyaVar, a88 a88Var, List list, CharSequence charSequence, int i, int i2, Bundle bundle) {
        this.a = w38Var;
        this.b = cyaVar;
        this.c = a88Var;
        list.getClass();
        this.d = list;
        this.e = charSequence;
        this.f = i;
        this.g = i2;
        this.h = bundle == null ? Bundle.EMPTY : bundle;
    }

    public t48(t48 t48Var) {
        this.a = t48Var.a;
        this.b = t48Var.b;
        this.c = t48Var.c;
        this.d = t48Var.d;
        this.e = t48Var.e;
        this.f = t48Var.f;
        this.g = t48Var.g;
        this.h = t48Var.h;
    }
}
